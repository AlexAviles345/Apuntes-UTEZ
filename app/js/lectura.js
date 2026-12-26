// Página para leer una guía o un trabajo, con el menú de la materia y las descargas.
import { h, icono, plural } from './dom.js';
import { pedir, urlDe } from './datos.js';
import { dibujo } from './dibujos.js';
import { crearDocumento, irAlNodo } from './documento.js';
import { descargarArchivo, descargarCarpeta, imprimir } from './descargas.js';
import { explorador } from './explorador.js';
import { prepararDocumento } from './markdown.js';
import { cuatrimestre, enlace, fechas, migas, minutos } from './paginas.js';
import { tamano } from './texto.js';

/** Menú con todas las guías y ejemplos de la materia. */
function menuDeMateria(materia, activo) {
  const fila = (id, texto) => h('li', {}, h('a', { href: enlace(id), 'aria-current': id === activo ? 'page' : undefined }, texto));
  return h('div', { class: 'menu-materia' },
    h('p', { class: 'menu-materia__titulo' }, h('a', { href: enlace(materia.id) }, materia.nombre), h('small', {}, cuatrimestre(materia.cuatrimestre))),
    materia.secciones.map((s) => {
      const abierta = [...s.guias, ...s.trabajos].some((x) => x.id === activo);
      return h('details', { open: abierta || materia.secciones.length === 1 },
        h('summary', {}, h('span', {}, s.nombre), s.titulo && h('small', {}, s.titulo)),
        s.guias.length > 0 && h('ul', {}, s.guias.map((g) => fila(g.id, g.etiqueta ?? g.titulo))),
        s.trabajos.length > 0 && h('ul', { class: 'menu-materia__ejemplos' }, s.trabajos.map((t) => fila(t.id, t.titulo))));
    }));
}

/** Quita el espacio que sobra en los botones de anterior y siguiente cuando su título ocupa varios renglones. */
function ajustarVecinos(nodo) {
  const textos = [...nodo.querySelectorAll('.vecinos__texto')].sort((a, b) => b.textContent.length - a.textContent.length);
  textos.forEach((t) => { t.style.width = ''; });
  // Primero el más largo. La segunda vuelta aprovecha el espacio que dejó libre el otro.
  for (const t of [...textos, ...textos]) {
    t.style.width = '';
    const [letrero, titulo] = t.childNodes;
    const rango = document.createRange();
    rango.selectNode(titulo);
    const renglones = [...rango.getClientRects()].map((r) => r.width);
    t.style.width = `${Math.max(letrero.textContent.length * 9, ...renglones) + .1}px`;
  }
}

export async function vistaLectura(sitio, lugar) {
  const { materia, seccion, trabajo, pagina } = lugar;
  const texto = pagina ? await pedir(urlDe(pagina.ruta)) : '';
  const id = pagina?.id ?? trabajo.id;
  const titulo = trabajo && pagina === trabajo.paginas[0] ? trabajo.titulo : pagina?.titulo ?? trabajo.titulo;
  const doc = await crearDocumento({ texto: prepararDocumento(texto), ruta: pagina?.ruta ?? `${trabajo.carpeta}/README.md`, sitio, id, materia, plegarRevision: Boolean(trabajo) });

  /* Descargas */
  const opcion = (nombre, ayuda, hacer) => h('li', {}, h('button', { type: 'button', onclick: hacer }, h('strong', {}, nombre), h('span', {}, ayuda)));
  const descargas = h('details', { class: 'menu' },
    h('summary', { class: 'boton' }, icono('descargar'), 'Descargar'),
    h('ul', { class: 'menu__lista' },
      pagina && opcion('Guardar como PDF', 'Para leer o imprimir esta página', () => imprimir(async () => {
        await doc.enClaro();
      })),
      trabajo && opcion('Todos los archivos (ZIP)', `${plural(trabajo.archivos, 'archivo', 'archivos')}, ${tamano(trabajo.peso)}`, () => descargarCarpeta(materia, trabajo.carpeta, trabajo.titulo)),
      pagina && opcion('Solo el texto (.md)', 'Se abre con el Bloc de notas', () => descargarArchivo(pagina.ruta, { nombre: `${titulo.replace(/[\\/:*?"<>|]+/g, ' ')}.md` }))));

  /* Índice de la página */
  const principales = doc.titulos.filter((t) => t.nivel === 2);
  const visibles = principales.length >= 3 ? principales : doc.titulos;
  const indice = visibles.length > 2 && h('ul', {}, visibles.map((t) => h('li', { class: t.nivel === 3 ? 'sub' : undefined }, h('a', { href: enlace(id, t.id), 'data-ir': t.id }, t.texto))));

  /* Páginas y archivos del trabajo */
  let paginas = null;
  let archivos = null;
  if (trabajo) {
    if (trabajo.paginas.length > 1) {
      paginas = h('nav', { class: 'paginas', 'aria-label': 'Páginas de este ejemplo' }, h('p', {}, 'Este ejemplo tiene varias páginas:'),
        h('ol', {}, trabajo.paginas.map((p, i) => h('li', {}, h('a', { href: enlace(p.id), 'aria-current': p.id === id ? 'page' : undefined }, i ? p.titulo : 'Presentación')))));
    }
    const lista = (await pedir(`datos/archivos/${materia.id}.json`, 'json')).map(([f, b]) => [`${materia.carpeta}/${f}`, b]).filter(([f]) => f.startsWith(`${trabajo.carpeta}/`));
    if (lista.length > 1) {
      archivos = h('section', { class: 'archivos', id: 'archivos' },
        h('h2', {}, 'Archivos del ejemplo'),
        h('p', {}, lista.some(([f]) => f.slice(trabajo.carpeta.length + 1).includes('/')) ? 'Toca una carpeta para abrirla o un archivo para verlo aquí mismo.' : 'Toca un archivo para verlo aquí mismo.'),
        explorador(lista, trabajo.carpeta),
        h('button', { class: 'boton', type: 'button', onclick: () => descargarCarpeta(materia, trabajo.carpeta, trabajo.titulo) }, icono('descargar'), 'Descargar todo', h('small', {}, tamano(trabajo.peso))));
    }
  }

  /* Anterior y siguiente: guías con guías, ejemplos con ejemplos */
  const orden = trabajo ? materia.secciones.flatMap((s) => s.trabajos.map((t) => t.id)) : materia.orden;
  const lugarEnOrden = orden.indexOf(trabajo?.id ?? id);
  const vecino = (n, letrero) => {
    const v = sitio.mapa.porId.get(orden[lugarEnOrden + n]);
    if (!v) return null;
    return h('a', { href: enlace(orden[lugarEnOrden + n]), class: n > 0 ? 'vecinos__siguiente' : 'vecinos__anterior', rel: n > 0 ? 'next' : 'prev' },
      h('span', { class: 'vecinos__flecha' }, icono('flecha')),
      h('span', { class: 'vecinos__texto' }, h('small', {}, letrero), v.trabajo?.titulo ?? (v.pagina.etiqueta && v.pagina.etiqueta !== 'Teoría' ? `${v.pagina.etiqueta}: ${v.pagina.titulo}` : v.pagina.titulo)));
  };
  const ejemplosDeUnidad = !trabajo && seccion.trabajos.length > 0 && h('section', { class: 'practicar' },
    h('h2', {}, 'Ejemplos de este tema'),
    h('ul', { class: 'ejemplos' }, seccion.trabajos.slice(0, 6).map((t) => h('li', {}, h('a', { href: enlace(t.id) }, h('span', { class: 'ejemplos__nombre' }, t.titulo), t.resumen && h('span', { class: 'ejemplos__resumen' }, t.resumen))))),
    seccion.trabajos.length > 6 && h('p', {}, h('a', { href: enlace(seccion.id) }, `Ver los ${seccion.trabajos.length} ejemplos`)));

  const abrirCajon = () => {
    const cajon = document.querySelector('.cajon');
    cajon.dataset.tema = materia.tema;
    cajon.replaceChildren(h('button', { class: 'boton boton--liso cajon__cerrar', type: 'button', onclick: () => cajon.close() }, icono('cerrar'), 'Cerrar'), menuDeMateria(materia, trabajo?.id ?? id));
    cajon.showModal();
    cajon.querySelector('[aria-current]')?.scrollIntoView({ block: 'center' });
  };

  const tipo = trabajo ? 'Ejemplo resuelto' : pagina.etiqueta ?? 'Guía';
  const nodo = h('div', { class: 'lector', 'data-tema': materia.tema },
    h('aside', { class: 'lector__menu', 'aria-label': `Contenido de ${materia.nombre}` }, menuDeMateria(materia, trabajo?.id ?? id)),
    h('article', { class: 'lector__hoja hoja' },
      migas([materia.nombre, enlace(materia.id)], [seccion.nombre, enlace(seccion.id)]),
      h('header', { class: 'cabeza' }, dibujo(materia.tema, 'cabeza__dibujo'),
        h('h1', {}, titulo),
        h('p', { class: 'cabeza__datos' }, h('span', { class: 'ciclo' }, cuatrimestre(materia.cuatrimestre)), [tipo, pagina && minutos(pagina.minutos)].filter(Boolean).join(' · ')),
        fechas(materia.visto, pagina?.fecha ?? trabajo?.fecha),
        h('div', { class: 'acciones' }, h('button', { class: 'boton lector__abrir', type: 'button', onclick: abrirCajon }, icono('menu'), 'Contenido'), descargas)),
      paginas,
      indice && h('details', { class: 'indice-movil' }, h('summary', {}, 'En esta página'), indice.cloneNode(true)),
      doc.nodo, archivos, ejemplosDeUnidad,
      h('nav', { class: 'vecinos', 'aria-label': 'Seguir leyendo' }, vecino(-1, 'Anterior'), vecino(1, 'Siguiente'))),
    h('aside', { class: 'lector__indice', 'aria-label': 'En esta página' }, indice && [h('p', {}, 'En esta página'), indice]));

  /* Marca en el índice la sección que se está leyendo */
  let vigia;
  function vigilar() {
    if (!indice) return;
    vigia = () => {
      if (!nodo.isConnected) { removeEventListener('scroll', vigia); return; }
      const actual = visibles.findLast((t) => t.nodo.getBoundingClientRect().top < 140) ?? visibles[0];
      for (const a of indice.querySelectorAll('a')) a.toggleAttribute('data-actual', a.dataset.ir === actual.id);
    };
    addEventListener('scroll', vigia, { passive: true });
    vigia();
  }

  return {
    titulo: `${titulo} · ${materia.nombre}`, clase: 'lectura', nodo,
    alMostrar() {
      const alCambiarTamano = () => { if (nodo.isConnected) ajustarVecinos(nodo); else removeEventListener('resize', alCambiarTamano); };
      addEventListener('resize', alCambiarTamano);
      document.fonts.ready.then(alCambiarTamano);
      doc.alMostrar(); vigilar(); nodo.querySelector('.lector__menu [aria-current]')?.scrollIntoView({ block: 'nearest' });
    },
    alCambiarModo: doc.alCambiarModo,
    irA(ir, deInmediato) {
      const destino = ir === 'archivos' ? archivos : doc.nodo.querySelector(`#${CSS.escape(ir)}`) ?? doc.nodo.querySelector(`#${CSS.escape(ir.toLowerCase())}`);
      const movil = nodo.querySelector('.indice-movil');
      if (movil) movil.open = false;
      if (destino) irAlNodo(destino, nodo, deInmediato);
    },
  };
}
