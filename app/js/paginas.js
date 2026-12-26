// Página de inicio y página de cada materia.
import { dibujo } from './dibujos.js';
import { h, icono, plural } from './dom.js';
import { tamano } from './texto.js';

const ORDINALES = ['', '1er', '2do', '3er', '4to', '5to', '6to', '7mo', '8vo', '9no', '10mo', '11vo'];
export const cuatrimestre = (n) => `${ORDINALES[n] ?? n} cuatrimestre`;
export const enlace = (id, ir) => `#/${id}${ir ? `?ir=${encodeURIComponent(ir)}` : ''}`;
export const minutos = (n) => `${n} min de lectura`;
const mes = (fecha) => new Date(`${fecha}-15T12:00`).toLocaleDateString('es-MX', { month: 'long', year: 'numeric' });
/** Última vez que se vio el tema y que cambió la página ("2024-08"), con un aviso de que puede haber cosas viejas. */
export function fechas(visto, cambio) {
  if (!visto && !cambio) return null;
  const aviso = `${cambio ? `Esta página se actualizó por última vez en ${mes(cambio)}. ` : ''}La información podría estar desactualizada.`;
  const globo = h('span', { class: 'cabeza__aviso', id: 'aviso-fecha', role: 'tooltip' }, aviso);
  const boton = h('button', {
    type: 'button', 'aria-label': 'Aviso sobre la fecha', 'aria-describedby': 'aviso-fecha',
    onpointerenter: () => colocar(), onfocus: () => colocar(),
    onkeydown: (e) => { if (e.key === 'Escape') e.currentTarget.blur(); },
  }, icono('aviso'));
  const caja = h('div', { class: 'cabeza__fechas' }, icono('calendario'),
    h('p', {}, visto && h('span', {}, vistoEn(visto), !cambio && [' ', boton, globo]), ' ', cambio && h('span', {}, `Actualizado: ${mes(cambio)} `, boton, globo)));

  // Centra el globo en el icono, sin salirse del encabezado; si abajo no cabe, va arriba.
  function colocar() {
    if (!caja.isConnected) return;
    const [b, c, limite] = [boton, caja, caja.parentElement].map((e) => e.getBoundingClientRect());
    const centro = b.left + b.width / 2;
    const ancho = globo.offsetWidth;
    const izquierda = Math.max(c.left, Math.min(centro - ancho / 2, limite.right - ancho));
    globo.style.left = `${izquierda - c.left}px`;
    globo.style.setProperty('--punta', `${centro - izquierda}px`);
    const alto = globo.offsetHeight;
    const arriba = b.bottom + alto + 16 > innerHeight && b.top > alto + 90;
    globo.style.top = `${(arriba ? b.top - alto - 3 : b.bottom + 3) - c.top}px`;
    globo.classList.toggle('cabeza__aviso--arriba', arriba);
  }
  new ResizeObserver(colocar).observe(caja);
  return caja;
}

const vistoEn = (fecha) => fecha && `Visto por última vez: ${mes(fecha)}`;
const contar = (m) => ({
  guias: m.secciones.reduce((s, x) => s + x.guias.length, 0),
  trabajos: m.secciones.reduce((s, x) => s + x.trabajos.length, 0),
});
function resumenDeCuenta(m) {
  const c = contar(m);
  return [c.guias && plural(c.guias, 'guía', 'guías'), c.trabajos && plural(c.trabajos, 'ejemplo', 'ejemplos')].filter(Boolean).join(' y ');
}

/* ---------- Inicio ---------- */

function filaDeMateria(m, conTema) {
  return h('li', {}, h('a', { class: 'materia', href: enlace(m.id), 'data-tema': conTema ? m.tema : undefined },
    h('span', { class: 'materia__nombre' }, m.nombre),
    h('span', { class: 'materia__resumen' }, m.resumen),
    h('span', { class: 'materia__cuenta' }, conTema ? resumenDeCuenta(m) : `${cuatrimestre(m.cuatrimestre)} · ${resumenDeCuenta(m)}`)));
}

function carpeta({ tema, nombre, resumen, materias, conTema }) {
  return h('section', { class: 'carpeta', 'data-tema': tema },
    h('h3', { class: 'carpeta__ceja' }, nombre),
    h('div', { class: 'carpeta__hoja' },
      resumen && h('div', { class: 'carpeta__resumen' }, h('p', {}, resumen), tema && dibujo(tema)),
      h('ul', { class: 'materias' }, materias.map((m) => filaDeMateria(m, conTema)))));
}

// Cada visita abre la libreta en un tema distinto.
let abierto = Math.floor(Math.random() * 100);

/** En el celular los separadores van en una tira que se desliza: deja a la vista el que está abierto. */
function centrar(tira) {
  const c = tira.querySelector('[aria-pressed="true"]');
  if (c) tira.scrollLeft = c.offsetLeft - tira.offsetLeft - (tira.clientWidth - c.offsetWidth) / 2;
}

/** Libreta con separadores: al elegir uno cambian el dibujo, el color de la portada y las materias. */
function libreta(indice, portada) {
  const temas = indice.temas;
  const hoja = h('div', { class: 'libreta__hoja' });
  const tira = h('div', { class: 'libreta__cejas' });
  const cejas = temas.map((t, i) => h('button', { type: 'button', class: 'libreta__ceja', 'data-tema': t.id, onclick: () => abrir(i) }, t.nombre));
  let reloj;
  cejas.forEach((c, i) => {
    // Una espera corta evita que cambie de hoja cuando el cursor solo va de paso.
    c.addEventListener('pointerenter', (e) => { if (e.pointerType === 'mouse') reloj = setTimeout(() => abrir(i), 110); });
    c.addEventListener('pointerleave', () => clearTimeout(reloj));
  });
  function abrir(i) {
    if (abierto === i && hoja.firstChild) return;
    abierto = i;
    const t = temas[i];
    portada.dataset.tema = t.id;
    const barra = document.querySelector('.barra');
    const primera = !barra.dataset.tema;
    // Al cargar, la barra y la portada toman el color a la vez, sin transición.
    if (primera) barra.style.transition = 'none';
    barra.dataset.tema = t.id;
    if (primera) requestAnimationFrame(() => requestAnimationFrame(() => { barra.style.transition = ''; }));
    cejas.forEach((c, n) => c.setAttribute('aria-pressed', String(n === i)));
    hoja.replaceChildren(dibujo(t.id, 'dibujo--nuevo'), h('p', { class: 'libreta__resumen' }, t.resumen),
      h('ul', {}, indice.materias.filter((m) => m.tema === t.id).map((m) => h('li', {}, h('a', { href: enlace(m.id) }, m.nombre)))));
    centrar(tira);
  }
  tira.append(...cejas);
  abrir(abierto % temas.length);
  return h('div', { class: 'libreta', role: 'group', 'aria-label': 'Hojear los temas' }, hoja, tira);
}

/** La barra comparte el color de la portada hasta que esta queda arriba, fuera de la vista. */
function unirBarra(portada) {
  const barra = document.querySelector('.barra');
  const vigia = new IntersectionObserver(([e]) => {
    if (portada.isConnected) barra.classList.toggle('barra--encima', !e.isIntersecting); else vigia.disconnect();
  }, { rootMargin: `-${barra.offsetHeight}px 0px 0px` });
  vigia.observe(portada);
}

/** Tres búsquedas al azar, cada una de un tema distinto. */
function ideas(temas) {
  const alAzar = (lista) => lista.splice(Math.floor(Math.random() * lista.length), 1)[0];
  const quedan = temas.filter((t) => t.ideas?.length);
  const tres = Array.from({ length: Math.min(3, quedan.length) }, () => alAzar([...alAzar(quedan).ideas]));
  return h('p', { class: 'portada__ideas' }, 'Por ejemplo: ',
    tres.map((q, i) => [i ? ', ' : '', h('a', { href: `#/buscar/${encodeURIComponent(q)}` }, q)]));
}

export function vistaInicio({ indice, mapa }) {
  const carpetas = h('div', { class: 'carpetas' });
  const opciones = [['tema', 'Por tema'], ['cuatrimestre', 'Por cuatrimestre']];
  const botones = opciones.map(([valor, texto]) => h('button', { type: 'button', onclick: () => ordenar(valor) }, texto));
  function ordenar(orden) {
    botones.forEach((b, i) => b.setAttribute('aria-pressed', String(opciones[i][0] === orden)));
    try { sessionStorage.setItem('orden', orden); } catch { /* No se guarda la preferencia. */ }
    const ciclos = [...new Set(indice.materias.map((m) => m.cuatrimestre))];
    carpetas.replaceChildren(...(orden === 'tema'
      ? indice.temas.map((t) => carpeta({ tema: t.id, nombre: t.nombre, resumen: t.resumen, materias: indice.materias.filter((m) => m.tema === t.id) }))
      : ciclos.map((c) => carpeta({ nombre: cuatrimestre(c), resumen: vistoEn(indice.materias.find((m) => m.cuatrimestre === c).visto), materias: indice.materias.filter((m) => m.cuatrimestre === c), conTema: true }))));
  }
  let orden = 'tema';
  try { orden = sessionStorage.getItem('orden') ?? orden; } catch { /* Se usa el orden normal. */ }
  ordenar(orden);

  const totales = indice.materias.map(contar).reduce((a, c) => ({ guias: a.guias + c.guias, trabajos: a.trabajos + c.trabajos }));
  const portada = h('section', { class: 'portada' });
  portada.append(h('div', { class: 'portada__texto' },
    h('h1', {}, '¿Qué quieres aprender?'),
    h('p', {}, `${totales.guias} guías y ${totales.trabajos} ejemplos resueltos de computación, explicados paso a paso. Todo es gratis y te lo puedes descargar.`),
    h('form', { class: 'buscador', role: 'search', 'data-buscar': true },
      h('label', { class: 'oculto', for: 'buscar-inicio' }, 'Escribe un tema o una pregunta'),
      h('input', { id: 'buscar-inicio', name: 'q', type: 'search', placeholder: 'Tema o pregunta', autocomplete: 'off', enterkeyhint: 'search', required: true }),
      h('button', { class: 'boton boton--fuerte', type: 'submit' }, 'Buscar')),
    ideas(indice.temas)),
  libreta(indice, portada));

  const nodo = h('div', { class: 'inicio' },
    portada,
    h('section', { class: 'inicios', 'aria-labelledby': 'titulo-inicios' },
      h('h2', { id: 'titulo-inicios' }, '¿No sabes por dónde empezar?'),
      h('ul', {}, indice.inicios.map((i) => h('li', { 'data-tema': mapa.porId.get(i.pagina).materia.tema },
        h('a', { href: enlace(i.pagina) }, dibujo(mapa.porId.get(i.pagina).materia.tema), h('strong', {}, i.frase), h('span', {}, i.ayuda)))))),
    h('section', { 'aria-labelledby': 'titulo-temas' },
      h('div', { class: 'encabezado-lista' },
        h('h2', { id: 'titulo-temas' }, 'Todos los temas'),
        h('div', { class: 'interruptor', role: 'group', 'aria-label': 'Ordenar las materias' }, botones)),
      carpetas));
  return { titulo: '', clase: 'inicio', nodo, alMostrar() { centrar(portada.querySelector('.libreta__cejas')); unirBarra(portada); } };
}

/* ---------- Materia ---------- */

const NOMBRE_DE_TIPO = { practica: 'Práctica', examen: 'Examen resuelto', apunte: 'Apunte', proyecto: 'Proyecto' };

export function migas(...pasos) {
  return h('nav', { class: 'migas', 'aria-label': 'Dónde estás' }, h('ol', {},
    h('li', {}, h('a', { href: '#/' }, 'Inicio')),
    pasos.map(([texto, href]) => h('li', {}, href ? h('a', { href }, texto) : texto))));
}

export function vistaMateria({ indice }, { materia, seccion }) {
  const tema = indice.temas.find((t) => t.id === materia.tema);
  const primera = materia.secciones.find((s) => s.guias.length)?.guias[0] ?? materia.secciones[0].trabajos[0];
  const descargar = (carpetaDe, titulo, bytes, texto) => h('button', {
    class: 'boton', type: 'button',
    onclick: async () => (await import('./descargas.js')).descargarCarpeta(materia, carpetaDe, titulo),
  }, icono('descargar'), texto, bytes ? h('small', {}, tamano(bytes)) : null);

  const hojas = materia.secciones.map((s) => {
    const esProyecto = s.trabajos.length === 1 && s.trabajos[0].tipo === 'proyecto';
    return h('section', { class: 'unidad hoja', 'data-seccion': s.id, tabindex: '-1' },
      h('header', { class: 'unidad__titulo' },
        h('h2', {}, s.titulo ? [h('span', { class: 'unidad__numero' }, s.nombre), ' ', s.titulo] : s.nombre),
        !esProyecto && s.trabajos.length > 0 && descargar(s.carpeta, `${materia.nombre} - ${s.nombre}`, s.peso, 'Descargar unidad')),
      h('div', { class: `unidad__partes${s.guias.length && s.trabajos.length ? ' unidad__partes--dos' : ''}` },
        s.guias.length > 0 && h('div', {},
          h('h3', {}, 'Para aprender'),
          h('ul', { class: 'guias' }, s.guias.map((g) => h('li', {}, h('a', { href: enlace(g.id) },
            h('span', { class: 'guias__nombre' }, g.etiqueta && g.titulo !== g.etiqueta && s.guias.length > 1 ? `${g.etiqueta}: ${g.titulo}` : g.titulo),
            h('span', { class: 'guias__tiempo' }, minutos(g.minutos))))))),
        s.trabajos.length > 0 && h('div', {},
          h('h3', {}, esProyecto ? 'El proyecto' : 'Ejemplos resueltos'),
          h('ul', { class: 'ejemplos' }, s.trabajos.map((t) => h('li', {}, h('a', { href: enlace(t.id) },
            h('span', { class: 'ejemplos__nombre' }, t.titulo),
            NOMBRE_DE_TIPO[t.tipo] && t.tipo !== 'proyecto' && h('span', { class: 'ejemplos__tipo' }, NOMBRE_DE_TIPO[t.tipo]),
            t.resumen && h('span', { class: 'ejemplos__resumen' }, t.resumen))))))));
  });

  const nodo = h('div', { class: 'pagina-materia', 'data-tema': materia.tema },
    migas([materia.nombre]),
    h('div', { class: 'carpeta' }, h('p', { class: 'carpeta__ceja' }, h('strong', {}, tema.nombre)), h('header', { class: 'cabeza carpeta__hoja' }, dibujo(materia.tema, 'cabeza__dibujo'),
      h('h1', {}, materia.nombre),
      h('p', { class: 'cabeza__resumen' }, materia.resumen),
      h('p', { class: 'cabeza__datos' }, h('span', { class: 'ciclo' }, cuatrimestre(materia.cuatrimestre)), resumenDeCuenta(materia)),
      fechas(materia.visto, materia.secciones.flatMap((s) => [...s.guias, ...s.trabajos.flatMap((t) => t.paginas)]).map((p) => p.fecha).filter(Boolean).sort().at(-1)),
      h('p', { class: 'acciones' }, primera && h('a', { class: 'boton boton--fuerte', href: enlace(primera.id) }, `Empezar con “${primera.titulo}”`)))),
    hojas);
  return {
    titulo: materia.nombre, nodo,
    alEntrar() {
      if (seccion) nodo.querySelector(`[data-seccion="${seccion.id}"]`)?.scrollIntoView({ behavior: 'instant' });
    },
  };
}

export function vistaNoExiste() {
  return {
    titulo: 'Página no encontrada',
    nodo: h('div', { class: 'hoja mensaje-pagina' }, h('h1', {}, 'Esta página no existe'),
      h('p', {}, 'Tal vez la dirección cambió. Busca el tema o regresa al inicio.'),
      h('p', { class: 'acciones' }, h('a', { class: 'boton boton--fuerte', href: '#/' }, icono('volver'), 'Ir al inicio'), h('a', { class: 'boton', href: '#/buscar/' }, 'Buscar un tema'))),
  };
}
