// Convierte los documentos del repositorio a HTML. No usa el navegador: también corre en Node.
import MarkdownIt from '../lib/markdown-it.mjs';
import { contadorDeAnclas, decodificar, resolverRuta } from './texto.js';

const escapar = (t) => t.replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;').replace(/"/g, '&quot;');

/** Fórmulas entre $…$, $`…`$ y $$…$$, con las reglas de GitHub. */
function formulas(md) {
  md.inline.ruler.before('escape', 'formula', (estado, silencio) => {
    const { src, pos } = estado;
    if (src[pos] !== '$') return false;
    if (pos > 0 && /[\p{L}\p{N}\\$]/u.test(src[pos - 1])) return false;
    const doble = src[pos + 1] === '$';
    const tilde = !doble && src[pos + 1] === '`';
    const abre = doble ? 2 : tilde ? 2 : 1;
    if (!doble && !tilde && /\s/.test(src[pos + 1] ?? ' ')) return false;
    let fin = pos + abre;
    const cierre = doble ? '$$' : tilde ? '`$' : '$';
    for (;;) {
      fin = src.indexOf(cierre, fin);
      if (fin < 0) return false;
      if (src[fin - 1] === '\\') { fin += 1; continue; }
      break;
    }
    const texto = src.slice(pos + abre, fin);
    if (!texto.trim() || /\n\s*\n/.test(texto)) return false;
    if (!doble && !tilde && (/\s$/.test(texto) || /[\p{L}\p{N}]/u.test(src[fin + 1] ?? ''))) return false;
    if (!silencio) {
      const t = estado.push('formula', '', 0);
      t.content = texto;
      t.meta = { bloque: doble };
    }
    estado.pos = fin + cierre.length;
    return true;
  });
  md.block.ruler.before('fence', 'formula_bloque', (estado, inicio, final, silencio) => {
    const linea = (n) => estado.src.slice(estado.bMarks[n] + estado.tShift[n], estado.eMarks[n]);
    const primera = linea(inicio).trim();
    if (!primera.startsWith('$$')) return false;
    let n = inicio;
    let texto = primera.slice(2);
    if (texto.trim().endsWith('$$') && texto.trim().length > 2) {
      texto = texto.trim().slice(0, -2);
    } else {
      for (n = inicio + 1; ; n++) {
        if (n >= final) return false;
        const l = linea(n);
        if (l.trim().endsWith('$$')) { texto += `\n${l.trim().slice(0, -2)}`; break; }
        texto += `\n${l}`;
      }
    }
    if (silencio) return true;
    const t = estado.push('formula', '', 0);
    t.block = true;
    t.content = texto;
    t.meta = { bloque: true };
    t.map = [inicio, n + 1];
    estado.line = n + 1;
    return true;
  }, { alt: ['paragraph', 'blockquote', 'list'] });
  md.renderer.rules.formula = (tokens, i) => {
    const { content, meta } = tokens[i];
    return meta.bloque
      ? `<div class="formula formula--bloque">${escapar(content.trim())}</div>\n`
      : `<span class="formula">${escapar(content.trim())}</span>`;
  };
}

const AVISOS = { NOTE: 'Nota', TIP: 'Consejo', IMPORTANT: 'Importante', WARNING: 'Cuidado', CAUTION: 'Precaución' };

/** Avisos de GitHub (> [!NOTE]), casillas de tareas y anclas de los encabezados. */
function detalles(md) {
  md.core.ruler.push('detalles', (estado) => {
    const anclas = contadorDeAnclas();
    const T = estado.tokens;
    T.forEach((t, i) => {
      if (t.type === 'heading_open') {
        const texto = T[i + 1].children.filter((c) => /^(text|code_inline)$/.test(c.type)).map((c) => c.content).join('');
        t.attrSet('id', anclas(texto));
      } else if (t.type === 'blockquote_open' && T[i + 2]?.type === 'inline') {
        const hijos = T[i + 2].children;
        const m = /^\[!([A-Z]+)\]\s*$/.exec(hijos[0]?.content ?? '');
        if (m && AVISOS[m[1]]) {
          t.attrSet('class', `aviso aviso--${m[1].toLowerCase()}`);
          t.attrSet('data-nombre', AVISOS[m[1]]);
          hijos.splice(0, hijos[1]?.type === 'softbreak' ? 2 : 1);
        }
      } else if (t.type === 'list_item_open' && T[i + 2]?.type === 'inline') {
        const primero = T[i + 2].children[0];
        const m = /^\[([ xX])\]\s+/.exec(primero?.content ?? '');
        if (m) {
          primero.content = primero.content.slice(m[0].length);
          t.attrSet('class', m[1] === ' ' ? 'tarea' : 'tarea tarea--hecha');
        }
      }
    });
  });
  md.renderer.rules.fence = (tokens, i) => {
    const { info, content } = tokens[i];
    const lenguaje = info.trim().split(/\s+/)[0].toLowerCase();
    if (lenguaje === 'math') return `<div class="formula formula--bloque">${escapar(content.trim())}</div>\n`;
    if (lenguaje === 'mermaid') return `<div class="diagrama">${escapar(content.trim())}</div>\n`;
    return `<pre class="codigo" data-lenguaje="${escapar(lenguaje)}"><code>${escapar(content)}</code></pre>\n`;
  };
  md.renderer.rules.table_open = () => '<div class="tabla" tabindex="0"><table>\n';
  md.renderer.rules.table_close = () => '</table></div>\n';
}

export const md = new MarkdownIt({ html: true, linkify: true });
md.linkify.set({ fuzzyLink: false, fuzzyEmail: false });
md.use(formulas).use(detalles);

/** Quita lo que el sitio ya muestra por su cuenta: título, tabla de contenidos y enlaces de regreso. */
export function prepararDocumento(texto) {
  let t = texto.replace(/^\uFEFF/, '').replace(/\r\n/g, '\n');
  t = t.replace(/^\s*# .+\n+/, '');
  t = t.replace(/^## (?:[^\w\n]*\s)?(?:Tabla de Contenidos|Índice)[ \t]*\n[\s\S]*?(?=^(?:## |---[ \t]*$))/im, '');
  t = t.replace(/\n(?:\[[^\]\n]+\]\([^)\n]*README\.md[^)\n]*\)(?:\s*·\s*)?)+\s*$/i, '\n');
  return t.replace(/^\s*---[ \t]*\n/, '').replace(/\n---\s*$/, '\n');
}

export const convertir = (texto) => md.render(texto);

/** Decide a dónde lleva un enlace escrito en un documento. */
export function resolverEnlace(documento, href, mapa) {
  if (/^(https?:|mailto:)/i.test(href)) return { tipo: 'externo', url: href };
  if (/^[a-z][a-z0-9+.-]*:/i.test(href)) return { tipo: 'roto' };
  const [camino, fragmento] = href.split('#');
  const ir = fragmento ? decodificar(fragmento) : '';
  if (!camino) return { tipo: 'ancla', ir };
  const ruta = resolverRuta(documento, decodificar(camino.split('?')[0]));
  if (ruta === null) return { tipo: 'roto' };
  if (ruta === '' || ruta === 'README.md') return { tipo: 'pagina', id: '', ir };
  const id = mapa.porRuta.get(ruta) ?? mapa.porCarpeta.get(ruta.replace(/\/README\.md$/i, ''));
  // "#L10" señala una línea en GitHub. En una página no hay líneas, así que se abre desde el inicio.
  if (id !== undefined) return { tipo: 'pagina', id, ir: /^L\d+(-L\d+)?$/.test(ir) ? '' : ir };
  return { tipo: 'archivo', ruta, ir };
}
