// Lee el repositorio y arma los datos del sitio: menú, buscador y lista de archivos.
// No necesita instalar nada. Lo usan servir.mjs y construir.mjs.
import { execFileSync } from 'node:child_process';
import fs from 'node:fs';
import path from 'node:path';
import { fileURLToPath } from 'node:url';
import { contadorDeAnclas, identificador, textoPlano } from '../js/texto.js';

export const APP = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..');
export const RAIZ = path.resolve(APP, '..');

const natural = new Intl.Collator('es', { numeric: true, sensitivity: 'base' }).compare;
const TIPOS = {
  trabajos: 'trabajo', practicas: 'practica', examenes: 'examen', apuntes: 'apunte',
};
const CODIGO_GENERADO = /\/(ios|android|macos|windows|linux|web|node_modules)\//;
const README_DE_PLANTILLA = /A new Flutter project|This template provides a minimal setup/;

const leer = (ruta) => fs.readFileSync(path.join(RAIZ, ruta), 'utf8').replace(/^\uFEFF/, '').replace(/\r\n/g, '\n');

/** Archivos que están en Git, sin la app ni la configuración del repositorio. */
export function archivosDelRepositorio() {
  const salida = execFileSync('git', ['-c', 'core.longpaths=true', 'ls-files', '-z'], { cwd: RAIZ, maxBuffer: 64e6 });
  return salida.toString('utf8').split('\0').filter((f) => /^\d\d-/.test(f));
}

const sinEmoji = (t) => t.replace(/[\p{Extended_Pictographic}\uFE0F\u200D]/gu, '').replace(/\s+/g, ' ').trim();
const nombreDeCarpeta = (c) => c.replace(/^\d+\.\s*/, '').replace(/^proyecto - /i, '').replace(/[-_]/g, ' ').replace(/\s+/g, ' ').trim();
const mayuscula = (t) => t.charAt(0).toUpperCase() + t.slice(1);

/** Separa el título del documento, su primer párrafo y sus secciones. */
function analizar(md) {
  const sinCodigo = md.replace(/^([ \t>]*)(```+|~~~+)[^\n]*\n[\s\S]*?^[ \t>]*\2[ \t]*$/gm, '');
  const lineas = sinCodigo.split('\n');
  const anclas = contadorDeAnclas();
  const secciones = [];
  let titulo = '';
  let actual = { titulo: '', ancla: '', texto: [] };
  for (const l of lineas) {
    const m = /^(#{1,6})\s+(.+?)\s*#*\s*$/.exec(l);
    if (!m) { actual.texto.push(l); continue; }
    const texto = textoPlano(m[2]);
    const id = anclas(texto);
    if (m[1].length === 1 && !titulo) { titulo = texto; continue; }
    if (m[1].length > 3) { actual.texto.push(texto); continue; }
    secciones.push(actual);
    actual = { titulo: texto, ancla: id, texto: [] };
  }
  secciones.push(actual);
  const parrafo = secciones[0].texto.join('\n').split(/\n\s*\n/).map((p) => p.trim())
    .find((p) => p && !/^(!\[|\||>|<|[-*] |\*\*|---|\d+\. )/.test(p)) ?? '';
  return {
    titulo: sinEmoji(titulo),
    resumen: textoPlano(parrafo).slice(0, 260),
    palabras: textoPlano(sinCodigo).split(' ').length,
    secciones: secciones
      .filter((s) => !/^(tabla de contenidos|índice|indice|contenido)$/i.test(sinEmoji(s.titulo)))
      .map((s) => ({ titulo: sinEmoji(s.titulo), ancla: s.ancla, texto: textoPlano(s.texto.join('\n')).replace(/ · (?:Estado|No cumple|Cumple(?: parcialmente)?)\./g, '.') }))
      .filter((s) => s.titulo || s.texto),
  };
}

const ETIQUETAS = [
  [/teor/i, 'Teoría', 0], [/general/i, 'Guía general', 1], [/explicacion/i, 'Explicación del código', 2],
  [/pr[aá]ctic/i, 'Práctica', 3], [/formulario/i, 'Formulario', 5], [/complementaria/i, 'Guía complementaria', 4],
];

/** "Unidad 2 — Pilas y colas" -> "Pilas y colas". */
function tituloCorto(t) {
  return mayuscula(t
    .replace(/^(Teoría|Práctica|Guía de Estudio( Teórico)?|Guía Complementaria)\s*(—|:|-)\s*/i, '')
    .replace(/^Unidad(es)? \d+( y \d+)?\s*(—|:|-)\s*/i, '')
    .replace(/\s*\(Unidad (\d+( y \d+)?|[IVX]+)\)$/i, '').replace(/\s*—\s*(Índice|Unidad \d+)$/i, '').replace(/_/g, ' ').trim());
}

function nombreDeSeccion(carpeta) {
  const u = /^Unidad[ -](\d+)(?:-y-(\d+))?$/i.exec(carpeta);
  if (u) return u[2] ? `Unidades ${u[1]} y ${u[2]}` : `Unidad ${u[1]}`;
  return mayuscula(nombreDeCarpeta(carpeta));
}

// Primero la teoría general, luego las unidades y al final los proyectos.
const lugar = (carpeta) => (/^unidad/i.test(carpeta) ? 1 : /^proyecto/i.test(carpeta) ? 2 : 0);

/** Mes del último cambio de cada archivo, según Git: "2026-12". Con el historial incompleto no hay fechas, para no mostrar una falsa. */
function fechasDeCambio() {
  const git = (...args) => execFileSync('git', ['-c', 'core.longpaths=true', '-c', 'core.quotepath=false', ...args], { cwd: RAIZ, maxBuffer: 64e6, encoding: 'utf8' });
  const fechas = new Map();
  if (git('rev-parse', '--is-shallow-repository').trim() === 'true') {
    console.warn('El historial de Git está incompleto: las páginas no dirán cuándo se actualizaron.');
    return fechas;
  }
  let mes = '';
  for (const linea of git('log', '--format=@%cs', '--name-only').split('\n')) {
    if (linea.startsWith('@')) mes = linea.slice(1, 8);
    else if (linea && !fechas.has(linea)) fechas.set(linea, mes);
  }
  return fechas;
}

export function crearIndice() {
  const temario = JSON.parse(fs.readFileSync(path.join(APP, 'temas.json'), 'utf8'));
  const archivos = archivosDelRepositorio();
  const peso = new Map(archivos.map((f) => [f, fs.statSync(path.join(RAIZ, f)).size]));
  const fechas = fechasDeCambio();
  const usados = new Set();
  const unico = (id) => { let r = id; for (let n = 2; usados.has(r); n++) r = `${id}-${n}`; usados.add(r); return r; };
  const buscador = [];
  const listas = {};

  const pagina = (ruta, id, extra = {}) => {
    const a = analizar(leer(ruta));
    const p = {
      id: id === null ? extra.idFijo : unico(id), ruta, titulo: temario.titulos[id] ?? (tituloCorto(a.titulo) || nombreDeCarpeta(path.posix.basename(ruta, '.md'))),
      minutos: Math.max(1, Math.round(a.palabras / 200)), ...(extra.etiqueta && { etiqueta: extra.etiqueta }), ...(fechas.has(ruta) && { fecha: fechas.get(ruta) }),
    };
    buscador.push([p.id, a.secciones.map((s) => [s.titulo, s.ancla, s.texto])]);
    return { p, resumen: a.resumen };
  };

  const porMateria = Map.groupBy(archivos, (f) => f.split('/').slice(0, 2).join('/'));
  const materias = [];
  for (const [carpeta, lista] of [...porMateria].sort((a, b) => natural(a[0], b[0]))) {
    const [ciclo, nombreCarpeta] = carpeta.split('/');
    const datos = temario.materias[identificador(nombreCarpeta)] ?? {};
    const dentro = lista.map((f) => f.slice(carpeta.length + 1));
    const readme = dentro.includes('README.md') ? analizar(leer(`${carpeta}/README.md`)) : null;
    const id = unico(identificador(nombreCarpeta));
    const materia = {
      id, carpeta, cuatrimestre: parseInt(ciclo, 10), visto: temario.vistoEn[parseInt(ciclo, 10)],
      nombre: datos.nombre ?? readme?.titulo ?? mayuscula(nombreDeCarpeta(nombreCarpeta)),
      resumen: datos.resumen ?? readme?.resumen ?? '',
      tema: temario.temas.some((t) => t.id === datos.tema) ? datos.tema : 'otras',
      secciones: [],
    };

    const guiaDe = (ruta, base) => {
      const nombre = path.posix.basename(ruta, '.md');
      const e = ETIQUETAS.find(([r]) => r.test(nombre));
      const { p } = pagina(`${carpeta}/${ruta}`, `${base}/${identificador(e && /^guia/i.test(nombre) ? `${e[1]} ${/complementaria/i.test(nombre) ? nombre.split(" - ").pop() : ""}` : nombre)}`, { etiqueta: e && /^guia/i.test(nombre) ? e[1] : undefined });
      return { p, orden: e ? e[2] : 6 };
    };
    const ordenar = (gs) => gs.sort((a, b) => a.orden - b.orden || natural(a.p.ruta, b.p.ruta)).map((g) => g.p);

    const trabajoDe = (ruta, tipo, base) => {
      const propios = dentro.filter((f) => f.startsWith(`${ruta}/`));
      const nombre = ruta.split('/').pop();
      const idTrabajo = unico(`${base}/${identificador(nombreDeCarpeta(nombre))}`);
      const mds = propios.filter((f) => f.endsWith('.md') && !CODIGO_GENERADO.test(`/${f.slice(ruta.length)}`))
        .filter((f) => !/README\.md$/i.test(f) || !README_DE_PLANTILLA.test(leer(`${carpeta}/${f}`)))
        .sort((a, b) => a.split('/').length - b.split('/').length || /README\.md$/i.test(b) - /README\.md$/i.test(a) || natural(a, b));
      let resumen = '';
      const paginas = mds.map((f, i) => {
        const r = pagina(`${carpeta}/${f}`, i === 0 ? null : `${idTrabajo}/${identificador(path.posix.basename(f, '.md'))}`, { idFijo: idTrabajo });
        if (i === 0) resumen = r.resumen;
        return r.p;
      });
      const esReadme = mds[0] && /README\.md$/i.test(mds[0]);
      const titulo = temario.titulos[idTrabajo] ?? (esReadme ? paginas[0].titulo : mayuscula(nombreDeCarpeta(nombre)));
      return {
        id: idTrabajo, tipo, titulo, resumen, carpeta: `${carpeta}/${ruta}`, paginas,
        archivos: propios.length, peso: propios.reduce((s, f) => s + peso.get(`${carpeta}/${f}`), 0),
        // Sin página escrita, vale el archivo que cambió al último.
        ...(!paginas.length && { fecha: propios.map((f) => fechas.get(`${carpeta}/${f}`)).filter(Boolean).sort().at(-1) }),
      };
    };

    // Guías sueltas en la carpeta de la materia, como los formularios.
    const sueltas = dentro.filter((f) => !f.includes('/') && f.endsWith('.md') && f !== 'README.md');
    const secciones = [...new Set(dentro.filter((f) => f.includes('/')).map((f) => f.split('/')[0]))]
      .sort((a, b) => lugar(a) - lugar(b) || natural(a, b));
    for (const s of secciones) {
      const base = `${id}/${identificador(s)}`;
      const suyos = dentro.filter((f) => f.startsWith(`${s}/`));
      const seccion = { id: unico(base), nombre: temario.titulos[base] ?? nombreDeSeccion(s), titulo: '', carpeta: `${carpeta}/${s}`, peso: suyos.reduce((a, f) => a + peso.get(`${carpeta}/${f}`), 0), guias: [], trabajos: [], archivos: [] };
      if (/^proyecto/i.test(s)) {
        seccion.trabajos.push(trabajoDe(s, 'proyecto', base));
      } else {
        seccion.guias = ordenar(suyos.filter((f) => f.split('/').length === 2 && f.endsWith('.md') && !/README\.md$/i.test(f)).map((f) => guiaDe(f, base)));
        for (const grupo of [...new Set(suyos.map((f) => f.split('/')).filter((p) => p.length > 2).map((p) => p[1]))]) {
          const tipo = TIPOS[identificador(grupo)];
          if (!tipo) continue;
          const hijos = [...new Set(suyos.map((f) => f.split('/')).filter((p) => p[1] === grupo && p.length > 3).map((p) => p[2]))].sort(natural);
          for (const h of hijos) seccion.trabajos.push(trabajoDe(`${s}/${grupo}/${h}`, tipo, base));
          for (const f of suyos.filter((x) => x.startsWith(`${s}/${grupo}/`) && x.split('/').length === 3 && !x.endsWith('.md'))) {
            seccion.archivos.push([`${carpeta}/${f}`, peso.get(`${carpeta}/${f}`)]);
          }
        }
        const orden = ['apunte', 'practica', 'trabajo', 'examen'];
        seccion.trabajos.sort((a, b) => orden.indexOf(a.tipo) - orden.indexOf(b.tipo));
        const teoria = seccion.guias.find((g) => g.etiqueta === 'Teoría');
        if (teoria) seccion.titulo = teoria.titulo;
      }
      materia.secciones.push(seccion);
    }
    if (sueltas.length) {
      materia.secciones.push({ id: unico(`${id}/consulta`), nombre: 'Para consultar', titulo: '', carpeta, guias: ordenar(sueltas.map((f) => guiaDe(f, `${id}/consulta`))), trabajos: [], archivos: [] });
    }
    listas[id] = dentro.map((f) => [f, peso.get(`${carpeta}/${f}`)]);
    materias.push(materia);
  }

  const usadosEnTemas = new Set(materias.map((m) => m.tema));
  const indice = {
    repositorio: temario.repositorio,
    temas: temario.temas.filter((t) => usadosEnTemas.has(t.id)),
    inicios: temario.inicios,
    materias,
  };
  for (const i of indice.inicios) {
    if (!buscador.some(([p]) => p === i.pagina)) throw new Error(`temas.json: no existe la página "${i.pagina}"`);
  }
  return { indice, buscador, listas, archivos };
}

/** Escribe los datos en una carpeta y devuelve lo que se generó. */
export function escribirDatos(destino) {
  const r = crearIndice();
  fs.rmSync(destino, { recursive: true, force: true });
  fs.mkdirSync(path.join(destino, 'archivos'), { recursive: true });
  const json = (nombre, valor) => fs.writeFileSync(path.join(destino, nombre), JSON.stringify(valor));
  json('indice.json', r.indice);
  json('buscador.json', r.buscador);
  for (const [id, lista] of Object.entries(r.listas)) json(`archivos/${id}.json`, lista);
  return r;
}
