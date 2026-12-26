// Lista de archivos de un ejemplo, con aspecto de explorador de carpetas.
import { h, icono, plural } from './dom.js';
import { enlace } from './paginas.js';
import { tamano } from './texto.js';

/** Archivos que necesitan un programa para abrirse. */
export const PROGRAMAS = {
  pkt: 'Cisco Packet Tracer', mwb: 'MySQL Workbench', pbix: 'Power BI Desktop', psc: 'PSeInt', aia: 'MIT App Inventor', xlsx: 'Excel o Google Sheets', xls: 'Excel o Google Sheets',
  docx: 'Word o Google Docs', odt: 'LibreOffice, Word o Google Docs', pdf: 'tu navegador o un lector de PDF', jar: 'Java', ttf: 'el visor de fuentes de tu computadora',
};

/* [icono, qué es, extensiones o nombres completos] */
const TIPOS = [
  ['codigo', 'Código Java', 'java'], ['codigo', 'Código Kotlin', 'kt kts'], ['codigo', 'Código Dart', 'dart'], ['codigo', 'Código Swift', 'swift'], ['codigo', 'Código Python', 'py'],
  ['codigo', 'Código JavaScript', 'js jsx mjs'], ['codigo', 'Código TypeScript', 'ts'], ['codigo', 'Código C y C++', 'c cc cpp h'], ['codigo', 'Código Arduino', 'ino'], ['codigo', 'Código SQL', 'sql'],
  ['codigo', 'Página web', 'html jsp'], ['codigo', 'Estilos', 'css'], ['codigo', 'Pantalla', 'fxml form storyboard xib'], ['codigo', 'Comandos', 'sh cmd bat mvnw'], ['codigo', 'Diagrama de PSeInt', 'psc'],
  ['imagen', 'Imagen', 'webp png jpg jpeg gif svg avif ico'],
  ['texto', 'Documento', 'md'], ['texto', 'Texto', 'txt'], ['texto', 'Cuaderno de Python', 'ipynb'], ['texto', 'Documento PDF', 'pdf'], ['texto', 'Documento de Word', 'docx'], ['texto', 'Documento de texto', 'odt'],
  ['tabla', 'Tabla de datos', 'csv'], ['tabla', 'Hoja de cálculo', 'xlsx xls'], ['tabla', 'Datos', 'json'], ['tabla', 'Archivo XML', 'xml'],
  ['programa', 'Red de Packet Tracer', 'pkt'], ['programa', 'Modelo de MySQL', 'mwb'], ['programa', 'Reporte de Power BI', 'pbix'], ['programa', 'App de App Inventor', 'aia'], ['programa', 'Programa de Java', 'jar'], ['programa', 'Tipo de letra', 'ttf'],
];
const POR_EXTENSION = new Map(TIPOS.flatMap(([dibujo, texto, lista]) => lista.split(' ').map((x) => [x, { dibujo, texto }])));
/** Qué es un archivo, en palabras sencillas. Lo que no está en la lista son ajustes del proyecto. */
export const tipoDeArchivo = (nombre) => POR_EXTENSION.get(nombre.split('.').pop().toLowerCase()) ?? { dibujo: 'ajustes', texto: 'Configuración' };

/** Escribe una ruta dejando que el renglón se corte después de cada diagonal. */
export const rutaPartida = (ruta) => ruta.split('/').flatMap((p, i, todas) => (i < todas.length - 1 ? [p, h('span', { class: 'diagonal' }, '/'), h('wbr')] : [p]));

/** Deja que un nombre largo se corte entre palabras: Product|Adapter|.kt */
const nombrePartido = (nombre) => nombre.split(/(?<=[a-z\d])(?=[A-Z])|(?=\.[^.]+$)|(?<=[-_])/).flatMap((p, i) => (i ? [h('wbr'), p] : [p]));

/** @param {[string, number][]} lista rutas completas y su peso. */
export function explorador(lista, carpeta) {
  const raiz = { carpetas: new Map(), archivos: [], total: 0 };
  for (const [ruta, bytes] of lista) {
    const partes = ruta.slice(carpeta.length + 1).split('/');
    const nombre = partes.pop();
    let nivel = raiz;
    nivel.total++;
    for (const p of partes) {
      if (!nivel.carpetas.has(p)) nivel.carpetas.set(p, { carpetas: new Map(), archivos: [], total: 0 });
      nivel = nivel.carpetas.get(p);
      nivel.total++;
    }
    nivel.archivos.push([nombre, ruta, bytes]);
  }
  const pintar = (nivel, abrir) => h('ul', {},
    [...nivel.carpetas].map(([nombre, n]) => {
      // Las carpetas que solo contienen otra carpeta se juntan en un renglón.
      while (n.carpetas.size === 1 && !n.archivos.length) { const [[otro, dentro]] = n.carpetas; nombre += `/${otro}`; n = dentro; }
      return h('li', {}, h('details', { open: abrir },
        h('summary', { class: 'explorador__fila' }, icono('flecha'), icono('carpeta'), icono('carpetaAbierta'),
          h('span', { class: 'explorador__nombre' }, rutaPartida(nombre)), h('small', {}, n.total, h('span', {}, n.total === 1 ? ' archivo' : ' archivos'))),
        pintar(n)));
    }),
    nivel.archivos.map(([nombre, ruta, bytes]) => {
      const tipo = tipoDeArchivo(nombre);
      return h('li', {}, h('a', { class: 'explorador__fila', href: enlace(`archivo/${ruta.split('/').map(encodeURIComponent).join('/')}`) }, icono(tipo.dibujo),
        h('span', { class: 'explorador__nombre' }, nombrePartido(nombre)), h('small', { class: 'explorador__tipo' }, tipo.texto), h('small', { class: 'explorador__peso' }, tamano(bytes))));
    }));
  return h('div', { class: `explorador${raiz.carpetas.size ? '' : ' explorador--plano'}` },
    h('p', { class: 'explorador__barra' }, icono('carpetaAbierta'), h('span', { class: 'explorador__nombre' }, carpeta.split('/').pop()), h('small', {}, plural(raiz.total, 'archivo', 'archivos'))),
    // Si todo está dentro de una sola carpeta, se muestra ya abierta.
    pintar(raiz, raiz.carpetas.size === 1));
}
