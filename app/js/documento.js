// Convierte un documento del repositorio en una página: enlaces, imágenes, fórmulas, diagramas y código.
import DOMPurify from '../lib/purify.mjs';
import { convertir, resolverEnlace } from './markdown.js';
import { pedir, urlDe, lugarDe } from './datos.js';
import { avisar, cargarEstilo, cargarScript, h, icono } from './dom.js';
import { enlace } from './paginas.js';
import { decodificar, resolverRuta } from './texto.js';

const sinEmoji = (t) => t.replace(/[\p{Extended_Pictographic}\uFE0F\u200D]/gu, '').replace(/\s+/g, ' ').trim();

/* ---------- Código ---------- */

const NOMBRES = {
  java: 'Java', sql: 'SQL', html: 'HTML', css: 'CSS', js: 'JavaScript', javascript: 'JavaScript', jsx: 'React', ts: 'TypeScript', typescript: 'TypeScript', json: 'JSON', xml: 'XML',
  py: 'Python', python: 'Python', kotlin: 'Kotlin', kt: 'Kotlin', dart: 'Dart', cpp: 'C++', c: 'C', ino: 'Arduino', arduino: 'Arduino', php: 'PHP', swift: 'Swift',
  bash: 'Terminal', sh: 'Terminal', shell: 'Terminal', powershell: 'PowerShell', ps1: 'PowerShell', cmd: 'Símbolo del sistema', bat: 'Símbolo del sistema',
  yaml: 'YAML', yml: 'YAML', dockerfile: 'Dockerfile', nginx: 'Nginx', properties: 'Configuración', ini: 'Configuración', env: 'Configuración', http: 'HTTP', jsp: 'JSP', groovy: 'Groovy', gradle: 'Gradle', kts: 'Gradle',
};
const EQUIVALENTES = {
  jsp: 'xml', fxml: 'xml', html: 'xml', svg: 'xml', plist: 'xml', jsx: 'javascript', js: 'javascript', mjs: 'javascript', kts: 'kotlin', kt: 'kotlin', ino: 'arduino', pde: 'arduino', gradle: 'groovy', env: 'ini', dotenv: 'ini', conf: 'nginx', cmd: 'dos', bat: 'dos', ps1: 'powershell',
  sh: 'bash', shell: 'bash', console: 'bash', py: 'python', yml: 'yaml', md: 'markdown', h: 'cpp', cc: 'cpp', toml: 'ini', jenkinsfile: 'groovy',
};
const EXTRAS = new Set(['arduino', 'dart', 'dockerfile', 'dos', 'groovy', 'http', 'nginx', 'powershell', 'properties']);

let hljs;
async function colorear(code, lenguaje) {
  const nombre = EQUIVALENTES[lenguaje] ?? lenguaje;
  if (!nombre || code.textContent.length > 200000) return;
  try {
    hljs ??= (await import('../lib/highlight/highlight.mjs')).default;
    if (EXTRAS.has(nombre) && !hljs.getLanguage(nombre)) hljs.registerLanguage(nombre, (await import(`../lib/highlight/lenguajes/${nombre}.mjs`)).default);
    if (!hljs.getLanguage(nombre)) return;
    // highlight.js escapa el texto del código, por eso su resultado es seguro.
    code.innerHTML = hljs.highlight(code.textContent, { language: nombre, ignoreIllegals: true }).value;
  } catch (e) {
    console.warn('El código se muestra sin colores:', e.message);
  }
}

/** Bloque de código con su nombre y un botón para copiarlo. */
export function bloqueDeCodigo(texto, lenguaje = '', titulo = NOMBRES[lenguaje] ?? '') {
  const code = h('code', {}, texto);
  const boton = h('button', {
    class: 'boton boton--liso', type: 'button',
    onclick: async () => {
      try { await navigator.clipboard.writeText(texto); avisar('Copiado'); } catch { avisar('Tu navegador no permitió copiar.'); }
    },
  }, icono('copiar'), 'Copiar');
  const nodo = h('div', { class: 'bloque' }, h('div', { class: 'bloque__barra' }, h('span', {}, titulo), boton), h('pre', { class: 'codigo', tabindex: '0' }, code));
  return { nodo, code, listo: colorear(code, lenguaje) };
}

/* ---------- Imágenes ---------- */

export function ampliar(contenido, titulo, ruta) {
  const caja = document.querySelector('.visor-imagen');
  caja.replaceChildren(
    h('div', { class: 'visor-imagen__barra' },
      h('p', {}, titulo),
      ruta && h('button', { class: 'boton', type: 'button', onclick: async () => (await import('./descargas.js')).descargarArchivo(ruta) }, icono('descargar'), 'Descargar'),
      h('button', { class: 'boton boton--liso', type: 'button', 'aria-label': 'Cerrar', onclick: () => caja.close() }, icono('cerrar'))),
    h('div', { class: 'visor-imagen__lienzo' }, contenido));
  caja.showModal();
}

/* ---------- Diagramas ---------- */

const COLORES_OSCUROS = {
  darkMode: true, background: '#19202b', primaryColor: '#273246', primaryTextColor: '#e6eaf1', primaryBorderColor: '#70819c', secondaryColor: '#2f3b50', tertiaryColor: '#1f2835',
  lineColor: '#a9b7cb', textColor: '#e6eaf1', mainBkg: '#273246', nodeBorder: '#70819c', clusterBkg: '#141a23', clusterBorder: '#4a5a72', edgeLabelBackground: '#19202b', noteBkgColor: '#4a4015', noteTextColor: '#fff6cf', noteBorderColor: '#8a7a2c',
};
let cuentaDeDiagramas = 0;
const medir = (svg, medidas) => { for (const [k, v] of Object.entries(medidas)) svg.style.setProperty(k, v); };
async function dibujar(cajas, oscuro = document.documentElement.dataset.modo === 'oscuro') {
  if (!cajas.length) return;
  await cargarScript('lib/mermaid.min.js');
  mermaid.initialize({ startOnLoad: false, securityLevel: 'strict', ...(oscuro ? { theme: 'base', darkMode: true, themeVariables: COLORES_OSCUROS } : { theme: 'neutral' }), fontFamily: '"Atkinson Hyperlegible Next", sans-serif' });
  await document.fonts.ready;
  for (const caja of cajas) {
    caja.fuente ??= caja.textContent;
    try {
      const { svg } = await mermaid.render(`diagrama-${++cuentaDeDiagramas}`, caja.fuente);
      caja.innerHTML = svg;
      const dibujo = caja.querySelector('svg');
      const ancho = dibujo.viewBox.baseVal.width || 600;
      // En pantallas chicas el diagrama se desliza de lado en lugar de volverse ilegible.
      // Los colores van en el mismo atributo "style", por eso se cambia solo el tamaño.
      medir(dibujo, { width: '100%', 'max-width': `${Math.ceil(ancho)}px`, 'min-width': `${Math.ceil(ancho * 0.72)}px`, height: 'auto' });
      caja.classList.add('diagrama--listo');
      let titulo = caja;
      while (titulo && !/^H[1-4]$/.test(titulo.nodeName)) titulo = titulo.previousElementSibling;
      const nombre = titulo ? `Diagrama de “${sinEmoji(titulo.textContent)}”` : 'Diagrama';
      dibujo.setAttribute('aria-label', nombre);
      caja.tabIndex = 0;
      caja.title = 'Ampliar diagrama';
      caja.onkeydown = (e) => { if (e.key === 'Enter') caja.click(); };
      caja.onclick = () => {
        const copia = dibujo.cloneNode(true);
        medir(copia, { width: `${Math.ceil(ancho * 1.25)}px`, 'max-width': 'none', 'min-width': '0', height: 'auto' });
        ampliar(copia, nombre);
      };
    } catch (e) {
      console.warn('Diagrama sin dibujar:', e.message);
      caja.replaceChildren(h('pre', { class: 'codigo' }, h('code', {}, caja.fuente)));
      document.getElementById(`ddiagrama-${cuentaDeDiagramas}`)?.remove();
    }
  }
}

/* ---------- Documento ---------- */

/** Une en un <details> el encabezado indicado y todo lo que sigue hasta el siguiente título del mismo nivel. */
function plegar(titulo, texto) {
  const caja = h('details', { class: 'revision' }, h('summary', {}, texto));
  titulo.before(caja);
  let n = titulo.nextSibling;
  while (n && n.nodeName !== 'H2' && n.nodeName !== 'H1') { const s = n.nextSibling; caja.append(n); n = s; }
  caja.id = titulo.id;
  titulo.remove();
}

/**
 * Prepara un texto en Markdown para mostrarse.
 * @param {{ texto: string, ruta: string, sitio: object, id: string, materia: object }} datos
 */
export async function crearDocumento({ texto, ruta, sitio, id, materia, plegarRevision = false }) {
  const nodo = h('div', { class: 'documento' });
  const [fragmento, lista] = [
    DOMPurify.sanitize(convertir(texto), { RETURN_DOM_FRAGMENT: true, SANITIZE_DOM: false, FORBID_TAGS: ['style', 'form', 'input', 'button', 'textarea', 'select'], FORBID_ATTR: ['style'], ADD_ATTR: ['target'] }),
    await pedir(`datos/archivos/${materia.id}.json`, 'json').catch(() => []),
  ];
  nodo.append(fragmento);
  const archivos = new Set(lista.map(([f]) => `${materia.carpeta}/${f}`));
  const esCarpeta = (r) => { for (const f of archivos) if (f.startsWith(`${r}/`)) return true; return false; };

  for (const a of nodo.querySelectorAll('a[href]')) {
    const d = resolverEnlace(ruta, a.getAttribute('href'), sitio.mapa);
    if (d.tipo === 'externo') { a.target = '_blank'; a.rel = 'noopener'; a.classList.add('externo'); }
    else if (d.tipo === 'ancla') a.href = enlace(id, d.ir);
    else if (d.tipo === 'pagina') a.href = enlace(d.id, d.ir);
    else if (d.tipo === 'archivo' && archivos.has(d.ruta)) a.href = enlace(`archivo/${d.ruta.split('/').map(encodeURIComponent).join('/')}`, d.ir);
    else if (d.tipo === 'archivo' && esCarpeta(d.ruta) && lugarDe(`${d.ruta}/x`, sitio.mapa)?.trabajo) a.href = enlace(lugarDe(`${d.ruta}/x`, sitio.mapa).trabajo.id, 'archivos');
    else a.replaceWith(...a.childNodes); // El destino no está publicado: queda solo el texto.
  }

  for (const img of nodo.querySelectorAll('img')) {
    const src = img.getAttribute('src') ?? '';
    img.loading = 'lazy';
    img.decoding = 'async';
    if (/^https?:/i.test(src)) continue;
    const suya = resolverRuta(ruta, decodificar(src));
    if (!suya || !archivos.has(suya)) { img.replaceWith(h('em', {}, img.alt)); continue; }
    img.src = urlDe(suya);
    if (img.closest('a')) continue;
    const boton = h('button', { class: 'imagen', type: 'button', 'aria-label': `Ampliar imagen: ${img.alt || 'sin descripción'}`, style: img.getAttribute('width')?.endsWith('%') ? `width:${parseFloat(img.getAttribute('width'))}%` : undefined });
    img.removeAttribute('width');
    img.replaceWith(boton);
    boton.append(img);
    boton.onclick = () => ampliar(h('img', { src: img.src, alt: img.alt }), img.alt, suya);
  }

  const colores = [];
  for (const pre of nodo.querySelectorAll('pre.codigo')) {
    const b = bloqueDeCodigo(pre.textContent.replace(/\n$/, ''), pre.dataset.lenguaje);
    pre.replaceWith(b.nodo);
    colores.push(b.listo);
  }

  if (plegarRevision) {
    for (const t of nodo.querySelectorAll('h2')) {
      if (/^Revisión del (trabajo|examen)$/i.test(t.textContent.trim())) plegar(t, 'Revisión: qué está bien y qué se puede mejorar');
    }
  }

  const formulas = [...nodo.querySelectorAll('.formula')];
  const conFormulas = formulas.length ? (cargarEstilo('lib/katex/katex.min.css'), cargarScript('lib/katex/katex.min.js').then(() => {
    for (const f of formulas) katex.render(f.textContent, f, { displayMode: f.classList.contains('formula--bloque'), throwOnError: false, strict: 'ignore' });
  })) : null;
  const diagramas = [...nodo.querySelectorAll('.diagrama')];

  const titulos = [...nodo.querySelectorAll(':scope > h2, :scope > h3, :scope > details.revision')].map((t) => ({
    id: t.id, nivel: t.nodeName === 'H3' ? 3 : 2, nodo: t, texto: t.nodeName === 'DETAILS' ? 'Revisión' : sinEmoji(t.textContent),
  })).filter((t) => t.id && t.texto);

  let dibujando = Promise.resolve();
  return {
    nodo, titulos,
    /** Dibuja lo que necesita estar en pantalla para medirse. */
    alMostrar() { dibujando = dibujar(diagramas); },
    /** Vuelve a dibujar: primero lo que se ve (es lo que devuelve) y el resto cuando se cumpla "despues". */
    alCambiarModo(despues) {
      const seVe = (d) => { const r = d.getBoundingClientRect(); return r.bottom > 0 && r.top < innerHeight; };
      const aLaVista = diagramas.filter(seVe);
      const primero = dibujando.then(() => dibujar(aLaVista));
      dibujando = primero.then(() => despues).then(() => dibujar(diagramas.filter((d) => !aLaVista.includes(d))));
      return primero;
    },
    /** Deja los diagramas con colores claros para imprimir. */
    async enClaro() {
      if (document.documentElement.dataset.modo === 'oscuro') await (dibujando = dibujando.then(() => dibujar(diagramas, false)));
      await this.listo;
    },
    get listo() { return Promise.allSettled([conFormulas, dibujando, ...colores]); },
  };
}

/** Lleva la pantalla a un punto y lo corrige mientras terminan de cargar las imágenes de arriba. */
export function irAlNodo(destino, contenedor, deInmediato) {
  for (let d = destino.closest('details'); d; d = d.parentElement?.closest('details')) d.open = true;
  if (destino.nodeName === 'DETAILS') destino.open = true;
  destino.scrollIntoView({ behavior: deInmediato ? 'instant' : 'auto' });
  let sigue = true;
  const soltar = () => { sigue = false; };
  for (const e of ['wheel', 'touchstart', 'keydown', 'pointerdown']) addEventListener(e, soltar, { once: true, passive: true });
  setTimeout(soltar, 6000);
  const ajustar = () => { if (sigue && destino.isConnected) destino.scrollIntoView({ behavior: deInmediato ? 'instant' : 'auto' }); };
  for (const img of contenedor.querySelectorAll('img')) {
    if (!(img.compareDocumentPosition(destino) & Node.DOCUMENT_POSITION_FOLLOWING)) break;
    if (!img.complete || img.loading === 'lazy') { img.loading = 'eager'; img.addEventListener('load', ajustar, { once: true }); }
  }
  new ResizeObserver((_, o) => { if (!sigue) o.disconnect(); else ajustar(); }).observe(contenedor);
}
