// Página de resultados del buscador.
import { h, plural } from './dom.js';
import { buscar, fragmento } from './buscador.js';
import { cuatrimestre, enlace, minutos } from './paginas.js';

const TIPO = { guia: 'Guía', trabajo: 'Ejemplo' };
const resaltar = (texto, palabras, largo) => fragmento(texto, palabras, largo).map(([t, si]) => (si ? h('mark', {}, t) : t));

export async function vistaBusqueda(sitio, consulta) {
  const campo = h('input', { id: 'buscar-pagina', name: 'q', type: 'search', value: consulta, placeholder: 'Tema o pregunta', autocomplete: 'off', enterkeyhint: 'search' });
  const estado = h('p', { class: 'resultados__estado', role: 'status' });
  const lista = h('ol', { class: 'resultados' });
  let filtro = 'todo';
  let ultimos = { palabras: [], resultados: [] };
  let cuantos = 20;
  const filtros = [['todo', 'Todo'], ['guia', 'Guías'], ['trabajo', 'Ejemplos']];
  const botones = filtros.map(([v, t]) => h('button', { type: 'button', 'aria-pressed': String(v === filtro), onclick: () => { filtro = v; cuantos = 20; pintar(); } }, t));
  const interruptor = h('div', { class: 'interruptor', role: 'group', 'aria-label': 'Mostrar', hidden: true }, botones);
  const mas = h('button', { class: 'boton', type: 'button', hidden: true, onclick: () => { cuantos += 20; pintar(); } }, 'Mostrar más');

  function pintar() {
    const { palabras, resultados } = ultimos;
    botones.forEach((b, i) => b.setAttribute('aria-pressed', String(filtros[i][0] === filtro)));
    const elegidos = resultados.filter((r) => filtro === 'todo' || r.lugar.tipo === filtro);
    interruptor.hidden = !resultados.length;
    mas.hidden = elegidos.length <= cuantos;
    if (!campo.value.trim()) estado.textContent = 'Escribe una palabra, por ejemplo “router”, “HTML” o “media”.';
    else if (!elegidos.length) estado.textContent = `No hay resultados para “${campo.value.trim()}”. Prueba con una sola palabra o con otra parecida.`;
    else estado.textContent = plural(elegidos.length, 'resultado', 'resultados');
    lista.replaceChildren(...elegidos.slice(0, cuantos).map((r) => h('li', { 'data-tema': r.lugar.materia.tema },
      h('p', { class: 'resultados__lugar' }, `${TIPO[r.lugar.tipo]} · ${cuatrimestre(r.lugar.materia.cuatrimestre)} · ${r.lugar.materia.nombre} · ${r.lugar.seccion.nombre}`),
      h('h2', {}, h('a', { href: enlace(r.id) }, resaltar(r.titulo, palabras, 0)), h('small', {}, minutos(r.lugar.pagina.minutos))),
      h('p', {}, r.mejor.titulo && [h('a', { class: 'resultados__parte', href: enlace(r.id, r.mejor.ancla) }, r.mejor.titulo), ': '], resaltar(r.mejor.texto, palabras)),
      r.otras.length > 0 && h('p', { class: 'resultados__otras' }, 'También: ', r.otras.map((o, i) => [i ? ', ' : '', h('a', { href: enlace(r.id, o.ancla) }, o.titulo)])))));
  }

  let turno = 0;
  async function actualizar() {
    const mio = ++turno;
    const espera = setTimeout(() => { estado.textContent = 'Buscando…'; }, 200);
    try {
      const r = await buscar(campo.value, sitio.mapa);
      if (mio !== turno) return;
      ultimos = r;
      cuantos = 20;
      pintar();
    } catch {
      estado.textContent = 'No se pudo abrir el buscador. Revisa tu conexión e inténtalo de nuevo.';
    } finally { clearTimeout(espera); }
  }
  let reloj;
  const alEscribir = () => {
    clearTimeout(reloj);
    reloj = setTimeout(() => {
      history.replaceState(null, '', `#/buscar/${encodeURIComponent(campo.value.trim())}`);
      actualizar();
    }, 200);
  };
  campo.addEventListener('input', alEscribir);

  const nodo = h('div', { class: 'pagina-busqueda' },
    h('h1', {}, 'Buscar'),
    h('form', { class: 'buscador', role: 'search', onsubmit: (e) => { e.preventDefault(); campo.blur(); actualizar(); } },
      h('label', { class: 'oculto', for: 'buscar-pagina' }, 'Escribe un tema o una pregunta'), campo,
      h('button', { class: 'boton boton--fuerte', type: 'submit' }, 'Buscar')),
    h('div', { class: 'encabezado-lista' }, estado, interruptor), lista, mas);
  if (consulta) await actualizar(); else pintar();
  return { titulo: consulta ? `Buscar: ${consulta}` : 'Buscar', clase: 'busqueda', nodo, alMostrar() { if (!consulta) campo.focus(); } };
}
