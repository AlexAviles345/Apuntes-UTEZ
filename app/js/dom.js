// Ayudas pequeñas para crear elementos sin escribir HTML a mano.

/** h('a', { href: '#/' }, 'Inicio') crea un enlace. Los textos se agregan como texto, nunca como HTML. */
export function h(etiqueta, atributos = {}, ...hijos) {
  const e = document.createElement(etiqueta);
  for (const [k, v] of Object.entries(atributos ?? {})) {
    if (v === undefined || v === null || v === false) continue;
    if (k.startsWith('on')) e.addEventListener(k.slice(2), v);
    else if (k === 'class') e.className = v;
    else e.setAttribute(k, v === true ? '' : v);
  }
  e.append(...hijos.flat(3).filter((x) => x !== null && x !== undefined && x !== false));
  return e;
}

const TRAZOS = {
  descargar: 'M12 4v11m-5-4.5 5 5 5-5M5 20h14',
  copiar: 'M9 9h10v11H9zM15 9V4H5v11h4',
  menu: 'M4 7h16M4 12h16M4 17h10',
  cerrar: 'm6 6 12 12M18 6 6 18',
  flecha: 'm9 5 7 7-7 7',
  aviso: 'M12 3a9 9 0 1 0 0 18 9 9 0 0 0 0-18zM12 7.5V13M12 16.4v.1',
  calendario: 'M4 6h16v14H4zM4 10.5h16M8.5 3.5v4M15.5 3.5v4',
  volver: 'M20 12H5m6-6.5-6.5 6.5 6.5 6.5',
  carpeta: 'M3 6.5h6.5l2 2.5H21v10.5H3z',
  carpetaAbierta: 'M3 19.5v-13h6.5l2 2.5H19v3M3 19.5l3.2-7.5H22l-3 7.5z',
  codigo: 'M6 3h8l5 5v13H6zM14 3v5h5M10 12l-2 2.5 2 2.5m5-5 2 2.5-2 2.5',
  imagen: 'M6 3h8l5 5v13H6zM14 3v5h5M8.2 18l3-4.5 2.2 2.6 1.2-1.4 2.2 3.3z',
  texto: 'M6 3h8l5 5v13H6zM14 3v5h5M9 12.5h7M9 16.5h5',
  tabla: 'M6 3h8l5 5v13H6zM14 3v5h5M9 12h7v6H9zM9 15h7M12.5 12v6',
  ajustes: 'M6 3h8l5 5v13H6zM14 3v5h5M9 13h7M9 17h7M11 11.5v3M14 15.5v3',
  programa: 'M6 3h8l5 5v13H6zM14 3v5h5M12.5 11.5v6M10 15l2.5 2.5L15 15',
  enlace: 'M10 14a4 4 0 0 0 6 .4l3-3a4 4 0 0 0-5.6-5.6L12 7.2M14 10a4 4 0 0 0-6-.4l-3 3a4 4 0 0 0 5.6 5.6L12 16.8',
};
export function icono(nombre) {
  const NS = 'http://www.w3.org/2000/svg';
  const s = document.createElementNS(NS, 'svg');
  s.setAttribute('viewBox', '0 0 24 24');
  s.setAttribute('aria-hidden', 'true');
  const p = document.createElementNS(NS, 'path');
  p.setAttribute('d', TRAZOS[nombre]);
  s.append(p);
  return s;
}

export const plural = (n, uno, varios) => `${n.toLocaleString('es-MX')} ${n === 1 ? uno : varios}`;

/** Muestra un aviso breve abajo de la pantalla. Devuelve una función para cambiarlo o quitarlo. */
export function avisar(texto, { fijo = false } = {}) {
  const caja = document.querySelector('.mensajes');
  const barra = h('span', { class: 'mensaje__avance', hidden: !fijo });
  const letras = h('span', {}, texto);
  const m = h('div', { class: 'mensaje' }, letras, barra);
  caja.replaceChildren(m);
  let reloj = fijo ? 0 : setTimeout(() => m.remove(), 4000);
  return {
    avance(parte, nuevo) { barra.style.setProperty('--parte', parte); if (nuevo) letras.textContent = nuevo; },
    terminar(nuevo) { barra.hidden = true; letras.textContent = nuevo; clearTimeout(reloj); reloj = setTimeout(() => m.remove(), 5000); },
  };
}

const cargados = new Map();
/** Carga una librería solo cuando hace falta. */
export function cargarScript(src) {
  if (!cargados.has(src)) {
    cargados.set(src, new Promise((listo, falla) => {
      const s = h('script', { src });
      s.onload = listo;
      s.onerror = () => { cargados.delete(src); falla(new Error(`No se pudo cargar ${src}`)); };
      document.head.append(s);
    }));
  }
  return cargados.get(src);
}
export function cargarEstilo(href) {
  if (!document.querySelector(`link[href="${href}"]`)) document.head.append(h('link', { rel: 'stylesheet', href }));
}
