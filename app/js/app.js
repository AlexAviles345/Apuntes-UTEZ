// Arranque del sitio: carga el índice y decide qué página mostrar según la dirección.
import { crearMapa, pedir } from './datos.js';
import { avisar, h } from './dom.js';
import { decodificar } from './texto.js';
import { vistaInicio, vistaMateria, vistaNoExiste } from './paginas.js';

const principal = document.getElementById('contenido');
const raiz = document.documentElement;
let sitio;
let actual = null;
let turno = 0;

/* ---------- Direcciones ---------- */

/** #/materia/unidad-1/teoria?ir=pilas -> { camino, ir } */
function leerDireccion() {
  const [camino, consulta] = location.hash.replace(/^#\/?/, '').split('?');
  return { camino: decodificar(camino), ir: new URLSearchParams(consulta).get('ir') ?? '' };
}

async function elegirVista(camino) {
  if (!camino) return vistaInicio(sitio);
  if (camino.startsWith('buscar/') || camino === 'buscar') return (await import('./busqueda.js')).vistaBusqueda(sitio, camino.slice(7));
  if (camino.startsWith('archivo/')) return (await import('./archivo.js')).vistaArchivo(sitio, camino.slice(8));
  const lugar = sitio.mapa.porId.get(camino);
  if (!lugar) return vistaNoExiste();
  if (lugar.tipo === 'materia' || lugar.tipo === 'seccion') return vistaMateria(sitio, lugar);
  return (await import('./lectura.js')).vistaLectura(sitio, lugar);
}

// Al regresar con el botón Atrás, la página vuelve al punto donde se dejó.
history.scrollRestoration = 'manual';
const posiciones = new Map();
let porEnlace = true;
addEventListener('scroll', () => { if (actual !== null) posiciones.set(location.hash, scrollY); }, { passive: true });
addEventListener('click', (e) => {
  if (e.target.closest?.('a[href]')) { porEnlace = true; setTimeout(() => { porEnlace = false; }, 400); }
}, true);

const subir = (y = 0) => scrollTo({ top: y, behavior: 'instant' });

async function mostrar() {
  const { camino, ir } = leerDireccion();
  const regresar = porEnlace ? undefined : posiciones.get(location.hash);
  porEnlace = false;
  for (const d of document.querySelectorAll('dialog[open]')) d.close();
  if (actual?.camino === camino && actual.vista.irA) {
    if (regresar === undefined && ir) actual.vista.irA(ir); else subir(regresar);
    return;
  }
  const mio = ++turno;
  const espera = setTimeout(() => principal.classList.add('esperando'), 250);
  let vista;
  try {
    vista = await elegirVista(camino);
  } catch (e) {
    console.error(e);
    vista = { titulo: 'No se pudo abrir', nodo: h('div', { class: 'hoja mensaje-pagina' }, h('h1', {}, 'No se pudo abrir esta página'), h('p', {}, 'Revisa tu conexión a internet e inténtalo de nuevo.'), h('button', { class: 'boton boton--fuerte', type: 'button', onclick: () => location.reload() }, 'Volver a intentar')) };
  }
  clearTimeout(espera);
  if (mio !== turno) return;
  actual = null;
  principal.classList.remove('esperando');
  principal.replaceChildren(vista.nodo);
  document.body.dataset.pagina = vista.clase ?? '';
  document.title = vista.titulo ? `${vista.titulo} · Apuntes UTEZ` : 'Apuntes UTEZ';
  actual = { camino, vista };
  vista.alMostrar?.();
  subir(regresar);
  if (regresar === undefined) { if (ir && vista.irA) vista.irA(ir, true); else vista.alEntrar?.(); }
  if (!principal.contains(document.activeElement)) principal.focus({ preventScroll: true });
}

/* ---------- Controles generales ---------- */

function pintarBotonDeModo() {
  const oscuro = raiz.dataset.modo === 'oscuro';
  document.querySelector('[data-modo-boton]').setAttribute('aria-label', oscuro ? 'Cambiar a modo claro' : 'Cambiar a modo oscuro');
  document.querySelector('meta[name="theme-color"]').content = oscuro ? '#19202b' : '#ffffff';
}
/** Cambia de tono. Devuelve cuándo están listos los diagramas que se ven; los demás esperan a "despues". */
function cambiarModo(despues) {
  raiz.dataset.modo = raiz.dataset.modo === 'oscuro' ? 'claro' : 'oscuro';
  try { localStorage.setItem('tema', raiz.dataset.modo); } catch { /* Sin permiso para guardar: el cambio dura esta visita. */ }
  pintarBotonDeModo();
  return actual?.vista.alCambiarModo?.(despues);
}

/* El tono nuevo se extiende como una gota desde el botón. Sin soporte del navegador, o con menos movimiento, cambia de golpe. */
let gota;
document.querySelector('[data-modo-boton]').addEventListener('click', (e) => {
  if (!document.startViewTransition || matchMedia('(prefers-reduced-motion: reduce)').matches) { cambiarModo(); return; }
  const b = e.currentTarget.getBoundingClientRect();
  const x = b.left + b.width / 2, y = b.top + b.height / 2;
  raiz.style.setProperty('--gota-x', `${x}px`);
  raiz.style.setProperty('--gota-y', `${y}px`);
  raiz.style.setProperty('--gota-radio', `${Math.ceil(Math.hypot(Math.max(x, innerWidth - x), Math.max(y, innerHeight - y)))}px`);
  raiz.classList.add('pintando');
  let terminar;
  const despues = new Promise((r) => { terminar = r; });
  const mia = gota = document.startViewTransition(() => Promise.race([cambiarModo(despues), new Promise((r) => { setTimeout(r, 250); })]));
  mia.ready.catch(() => { /* Otro toque la interrumpió: el tono ya cambió. */ });
  mia.finished.finally(() => { terminar(); if (gota === mia) raiz.classList.remove('pintando'); });
});
pintarBotonDeModo();

document.querySelector('.saltar').addEventListener('click', (e) => { e.preventDefault(); principal.focus(); });

addEventListener('submit', (e) => {
  if (!e.target.matches('[data-buscar]')) return;
  e.preventDefault();
  const q = new FormData(e.target).get('q').trim();
  porEnlace = true;
  location.hash = `#/buscar/${encodeURIComponent(q)}`;
  if (e.target.closest('.barra')) e.target.reset();
});

// Los menús se cierran al tocar afuera o con Escape.
addEventListener('click', (e) => {
  for (const m of document.querySelectorAll('details.menu[open]')) if (!m.contains(e.target) || e.target.closest('.menu__lista button, .menu__lista a')) m.open = false;
});
addEventListener('keydown', (e) => {
  if (e.key !== 'Escape') return;
  for (const m of document.querySelectorAll('details.menu[open]')) { m.open = false; m.querySelector('summary').focus(); }
});
for (const d of document.querySelectorAll('dialog')) {
  d.addEventListener('click', (e) => { if (e.target === d) d.close(); });
}

// En papel siempre se usan los colores claros.
let modoAntes;
addEventListener('beforeprint', () => { modoAntes ??= raiz.dataset.modo; raiz.dataset.modo = 'claro'; });
addEventListener('afterprint', () => {
  if (modoAntes === 'oscuro') { raiz.dataset.modo = modoAntes; actual?.vista.alCambiarModo?.(); }
  modoAntes = undefined;
});

/* ---------- Inicio ---------- */

if (location.protocol !== 'file:') {
  try {
    const indice = await pedir('datos/indice.json', 'json');
    sitio = { indice, mapa: crearMapa(indice) };
    addEventListener('hashchange', mostrar);
    await mostrar();
  } catch (e) {
    console.error(e);
    principal.replaceChildren(h('p', { class: 'cargando' }, 'No se pudieron abrir los apuntes. Revisa tu conexión y recarga la página.'));
    avisar('No hay conexión.');
  }
}
