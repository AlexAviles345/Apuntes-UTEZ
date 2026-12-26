// Muestra un archivo de un trabajo sin tener que descargarlo.
import { h, icono } from './dom.js';
import { lugarDe, pedir, urlDe } from './datos.js';
import { ampliar, bloqueDeCodigo, crearDocumento } from './documento.js';
import { descargarArchivo } from './descargas.js';
import { PROGRAMAS, rutaPartida, tipoDeArchivo } from './explorador.js';
import { cuatrimestre, enlace, fechas, migas, vistaNoExiste } from './paginas.js';
import { tamano } from './texto.js';

const IMAGEN = /\.(webp|png|jpe?g|gif|svg|avif|ico)$/i;
const TEXTO_SIN_EXTENSION = /^(Dockerfile|Jenkinsfile|mvnw|\.[\w.-]+|Podfile)$/;
const LENGUAJE_POR_NOMBRE = { Dockerfile: 'dockerfile', Jenkinsfile: 'groovy', mvnw: 'bash' };
const DE_TEXTO = new Set(('java kt kts xml fxml html css js jsx mjs ts json sql py ipynb txt md csv ino cpp c h cc dart yaml yml properties conf sh cmd bat toml gradle jsp psc form example '
  + 'gitignore gitattributes dockerignore swift plist pbxproj xcconfig xcscheme xcworkspacedata xcsettings storyboard xib entitlements cmake lock metadata pro rc manifest svg').split(' '));

/** Lee un CSV con comillas. Solo se muestran las primeras filas. */
function tablaDeCsv(texto, maximo) {
  const separador = (texto.slice(0, 2000).match(/;/g)?.length ?? 0) > (texto.slice(0, 2000).match(/,/g)?.length ?? 0) ? ';' : ',';
  const filas = [];
  let fila = [];
  let celda = '';
  let entreComillas = false;
  for (let i = 0; i < texto.length && filas.length <= maximo; i++) {
    const c = texto[i];
    if (entreComillas) {
      if (c === '"' && texto[i + 1] === '"') { celda += '"'; i++; } else if (c === '"') entreComillas = false; else celda += c;
    } else if (c === '"') entreComillas = true;
    else if (c === separador) { fila.push(celda); celda = ''; }
    else if (c === '\n') { fila.push(celda.replace(/\r$/, '')); filas.push(fila); fila = []; celda = ''; }
    else celda += c;
  }
  if (celda || fila.length) { fila.push(celda); if (filas.length <= maximo) filas.push(fila); }
  const [titulos = [], ...resto] = filas;
  return h('div', { class: 'tabla', tabindex: '0' }, h('table', {},
    h('thead', {}, h('tr', {}, titulos.map((t) => h('th', {}, t)))),
    h('tbody', {}, resto.map((f) => h('tr', {}, f.map((c) => h('td', {}, c)))))));
}

/** Cuaderno de Python: texto, código y resultados. */
async function cuaderno(texto, datos) {
  const { cells } = JSON.parse(texto);
  const unir = (t) => (Array.isArray(t) ? t.join('') : t ?? '');
  const partes = [];
  const documentos = [];
  for (const c of cells) {
    if (c.cell_type === 'markdown') {
      const doc = await crearDocumento({ ...datos, texto: unir(c.source) });
      documentos.push(doc);
      partes.push(doc.nodo);
    } else if (c.cell_type === 'code' && unir(c.source).trim()) {
      partes.push(bloqueDeCodigo(unir(c.source), 'python').nodo);
      for (const o of c.outputs ?? []) {
        const png = o.data?.['image/png'];
        const plano = o.output_type === 'error' ? `${o.ename}: ${o.evalue}` : unir(o.text ?? o.data?.['text/plain']);
        if (png) {
          const src = `data:image/png;base64,${unir(png).replace(/\s/g, '')}`;
          partes.push(h('button', { class: 'imagen', type: 'button', 'aria-label': 'Ampliar gráfica', onclick: () => ampliar(h('img', { src, alt: '' }), 'Resultado') }, h('img', { src, alt: 'Gráfica que produce el código' })));
        } else if (plano.trim()) {
          partes.push(h('div', { class: 'resultado' }, h('p', {}, 'Resultado'), h('pre', { tabindex: '0' }, plano.slice(0, 8000))));
        }
      }
    }
  }
  return { nodo: h('div', { class: 'documento' }, partes), alMostrar: () => documentos.forEach((d) => d.alMostrar()) };
}

export async function vistaArchivo(sitio, ruta) {
  const lugar = lugarDe(ruta, sitio.mapa);
  if (!lugar) return vistaNoExiste();
  const { materia, seccion, trabajo } = lugar;
  const lista = await pedir(`datos/archivos/${materia.id}.json`, 'json');
  const registro = lista.find(([f]) => `${materia.carpeta}/${f}` === ruta);
  if (!registro) return vistaNoExiste();
  const nombre = ruta.split('/').pop();
  const extension = nombre.includes('.') ? nombre.split('.').pop().toLowerCase() : '';
  const bytes = registro[1];
  const programa = PROGRAMAS[extension];
  const tipo = tipoDeArchivo(nombre);
  const dentroDe = (trabajo ?? seccion) && ruta.slice(((trabajo ?? seccion).carpeta ?? '').split('/').slice(0, -1).join('/').length + 1).split('/').slice(0, -1).join('/');
  let cuerpo;
  let alMostrar;
  let irA;

  if (IMAGEN.test(nombre)) {
    cuerpo = h('button', { class: 'imagen', type: 'button', 'aria-label': 'Ampliar imagen', onclick: () => ampliar(h('img', { src: urlDe(ruta), alt: nombre }), nombre, ruta) }, h('img', { src: urlDe(ruta), alt: nombre }));
  } else if (extension === 'csv') {
    const texto = (await (await pedir(urlDe(ruta), 'blob')).slice(0, 400000).text());
    cuerpo = h('div', { class: 'documento' }, h('p', {}, 'Se muestran hasta 200 filas. Descarga el archivo para verlo completo en Excel.'), tablaDeCsv(texto.replace(/^\uFEFF/, ''), 200));
  } else if (extension === 'ipynb') {
    const c = await cuaderno(await pedir(urlDe(ruta)), { ruta, sitio, id: `archivo/${ruta}`, materia });
    cuerpo = c.nodo;
    alMostrar = c.alMostrar;
  } else if (!programa || extension === 'psc') {
    const esTexto = DE_TEXTO.has(extension) || TEXTO_SIN_EXTENSION.test(nombre);
    if (esTexto && bytes < 1500000) {
      const texto = (await pedir(urlDe(ruta))).replace(/^\uFEFF/, '').replace(/\r\n/g, '\n').replace(/\n$/, '');
      const b = bloqueDeCodigo(texto, LENGUAJE_POR_NOMBRE[nombre] ?? extension, nombre);
      const lineas = texto.split('\n').length;
      const numeros = h('span', { class: 'codigo__numeros', 'aria-hidden': 'true' }, Array.from({ length: lineas }, (_, i) => i + 1).join('\n'));
      const marca = h('span', { class: 'codigo__marca', hidden: true });
      const pre = b.nodo.querySelector('pre');
      pre.classList.add('codigo--numerado');
      pre.prepend(numeros, marca);
      cuerpo = b.nodo;
      irA = (ir) => {
        const m = /^L(\d+)(?:-L?(\d+))?$/.exec(ir);
        if (!m) return;
        const desde = Math.min(Number(m[1]), lineas);
        const hasta = Math.min(Number(m[2] ?? m[1]), lineas);
        marca.hidden = false;
        marca.style.setProperty('--desde', desde - 1);
        marca.style.setProperty('--cuantas', Math.max(1, hasta - desde + 1));
        marca.scrollIntoView({ block: 'center' });
      };
    }
  }
  cuerpo ??= h('div', { class: 'sin-vista' },
    h('p', {}, programa ? `Este archivo se abre con ${programa}. Descárgalo para verlo en tu computadora.` : 'Este archivo no se puede mostrar aquí. Descárgalo para usarlo en tu computadora.'));

  const nodo = h('article', { class: 'archivo hoja', 'data-tema': materia.tema },
    migas([materia.nombre, enlace(materia.id)], ...(trabajo ? [[trabajo.titulo, enlace(trabajo.id)]] : seccion ? [[seccion.nombre, enlace(seccion.id)]] : [])),
    h('header', { class: 'cabeza' },
      h('h1', { class: 'archivo__nombre' }, icono(tipo.dibujo), h('span', {}, nombre)),
      dentroDe && h('p', { class: 'archivo__ruta' }, icono('carpetaAbierta'), h('span', {}, h('span', { class: 'oculto' }, 'Está en la carpeta '), rutaPartida(dentroDe))),
      h('p', { class: 'cabeza__datos' }, h('span', { class: 'ciclo' }, cuatrimestre(materia.cuatrimestre)), programa && extension === 'psc' ? `Se ejecuta con ${programa}` : tipo.texto),
      fechas(materia.visto),
      h('div', { class: 'acciones' },
        trabajo && h('a', { class: 'boton', href: enlace(trabajo.id) }, icono('volver'), 'Volver al ejemplo'),
        extension === 'pdf' && h('a', { class: 'boton', href: urlDe(ruta), target: '_blank' }, 'Abrir en otra pestaña'),
        h('button', { class: `boton${programa ? ' boton--fuerte' : ''}`, type: 'button', onclick: () => descargarArchivo(ruta, { bytes }) }, icono('descargar'), 'Descargar', h('small', {}, tamano(bytes))))),
    cuerpo);
  return { titulo: nombre, clase: 'archivo', nodo, alMostrar, irA };
}
