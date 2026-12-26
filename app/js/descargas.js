// Todo lo que la persona se puede llevar: documento, archivo suelto, carpeta en ZIP o PDF.
import { avisar, h, icono, plural } from './dom.js';
import { pedir, urlDe } from './datos.js';
import { PROGRAMAS, tipoDeArchivo } from './explorador.js';
import { tamano } from './texto.js';
import { crearZip } from './zip.js';

function guardar(blob, nombre) {
  const url = URL.createObjectURL(blob);
  const a = document.createElement('a');
  a.href = url;
  a.download = nombre;
  a.click();
  setTimeout(() => URL.revokeObjectURL(url), 30000);
}

const nombreSeguro = (t) => t.replace(/[\\/:*?"<>|]+/g, ' ').replace(/\s+/g, ' ').trim().slice(0, 90);

/**
 * Muestra qué se va a descargar y espera la respuesta. Cerrar la ventana de cualquier forma cuenta como "Cancelar".
 * @param {{ pregunta: string, dibujo: string, nombre: string, datos: string, incluye?: [string, string][], nota: string }} que
 * @returns {Promise<boolean>}
 */
function confirmar({ pregunta, dibujo, nombre, datos, incluye = [], nota }) {
  const caja = document.querySelector('.confirmar');
  caja.dataset.tema = document.querySelector('main [data-tema]')?.dataset.tema ?? '';
  caja.replaceChildren(h('form', { method: 'dialog' },
    h('h2', { id: 'confirmar-pregunta' }, pregunta),
    h('div', { class: 'confirmar__que' }, icono(dibujo), h('p', {}, h('strong', {}, nombre), h('span', {}, datos))),
    incluye.length > 0 && h('div', { class: 'confirmar__incluye', tabindex: '0', role: 'group', 'aria-label': 'Incluye' }, h('p', {}, 'Incluye:'), h('ul', {}, incluye.map(([d, texto]) => h('li', {}, icono(d), texto)))),
    h('p', { class: 'confirmar__nota' }, nota),
    h('div', { class: 'confirmar__botones' },
      h('button', { class: 'boton', value: '', autofocus: true }, 'Cancelar'),
      h('button', { class: 'boton boton--fuerte', value: 'si' }, icono('descargar'), 'Sí, descargar'))));
  caja.returnValue = '';
  caja.showModal();
  return new Promise((r) => { caja.addEventListener('close', () => r(caja.returnValue === 'si'), { once: true }); });
}

/** Con qué se abre un archivo ya descargado. */
function comoSeAbre(nombre) {
  const extension = nombre.split('.').pop().toLowerCase();
  if (PROGRAMAS[extension]) return `Se abre con ${PROGRAMAS[extension]}.`;
  const { dibujo } = tipoDeArchivo(nombre);
  if (dibujo === 'imagen') return 'Se abre con cualquier programa para ver imágenes.';
  if (extension === 'csv') return 'Se abre con Excel o Google Sheets.';
  if (extension === 'ipynb') return 'Se abre con Jupyter, Google Colab o Visual Studio Code.';
  return 'Se abre con el Bloc de notas o cualquier editor de texto.';
}

export async function descargarArchivo(ruta, { nombre = ruta.split('/').pop(), bytes } = {}) {
  try {
    // Sin el peso a la mano, se toma del archivo, que ya se está viendo en la página.
    let blob = bytes === undefined ? await pedir(urlDe(ruta), 'blob') : null;
    const tipo = tipoDeArchivo(nombre);
    if (!await confirmar({ pregunta: '¿Descargar este archivo?', dibujo: tipo.dibujo, nombre, datos: `${tipo.texto}, ${tamano(bytes ?? blob.size)}`, nota: comoSeAbre(nombre) })) return;
    blob ??= await pedir(urlDe(ruta), 'blob');
    guardar(blob, nombre);
    avisar(`Descargado: ${nombre}`);
  } catch {
    avisar('No se pudo descargar. Revisa tu conexión e inténtalo de nuevo.');
  }
}

/** ["Main.java", "Suma.java", "foto.png"] -> [["codigo", "Código Java: 2"], ["imagen", "Imagen: 1"]] */
function resumirTipos(lista) {
  const cuentas = new Map();
  for (const f of lista) {
    const { dibujo, texto } = tipoDeArchivo(f.split('/').pop());
    const c = cuentas.get(texto) ?? { dibujo, texto, n: 0 };
    c.n++;
    cuentas.set(texto, c);
  }
  return [...cuentas.values()].sort((a, b) => b.n - a.n).map((c) => [c.dibujo, `${c.texto}: ${c.n}`]);
}

/** Junta en un ZIP todos los archivos de una carpeta del repositorio. */
export async function descargarCarpeta(materia, carpeta, titulo) {
  let conPeso;
  try {
    conPeso = (await pedir(`datos/archivos/${materia.id}.json`, 'json'))
      .map(([f, bytes]) => [`${materia.carpeta}/${f}`, bytes]).filter(([f]) => f.startsWith(`${carpeta}/`));
  } catch {
    avisar('No se pudo preparar la descarga. Revisa tu conexión e inténtalo de nuevo.');
    return;
  }
  const lista = conPeso.map(([f]) => f);
  const unidad = materia.secciones.find((s) => s.carpeta === carpeta && !s.trabajos.some((t) => t.carpeta === carpeta));
  const acepta = await confirmar({
    pregunta: unidad ? '¿Descargar esta unidad completa?' : '¿Descargar este ejemplo completo?',
    dibujo: 'carpeta', nombre: titulo,
    datos: `${plural(lista.length, 'archivo', 'archivos')}, ${tamano(conPeso.reduce((a, [, b]) => a + b, 0))}`,
    incluye: unidad ? [...unidad.guias.map((g) => ['texto', g.titulo]), ...unidad.trabajos.map((t) => ['carpeta', t.titulo])] : resumirTipos(lista),
    nota: 'Se guarda como un archivo ZIP, que es una carpeta comprimida. Para usar lo que trae, elige "Extraer" al abrirlo.',
  });
  if (!acepta) return;
  const aviso = avisar('Preparando la descarga…', { fijo: true });
  try {
    const base = carpeta.length + 1;
    const raiz = nombreSeguro(titulo);
    const archivos = new Array(lista.length);
    let siguiente = 0;
    let listos = 0;
    const trabajador = async () => {
      while (siguiente < lista.length) {
        const i = siguiente++;
        const r = await fetch(urlDe(lista[i]));
        if (!r.ok) throw new Error(lista[i]);
        archivos[i] = { nombre: `${raiz}/${lista[i].slice(base)}`, datos: new Uint8Array(await r.arrayBuffer()) };
        listos++;
        aviso.avance(listos / lista.length, `Preparando ${listos} de ${lista.length} archivos…`);
      }
    };
    await Promise.all(Array.from({ length: 8 }, trabajador));
    guardar(await crearZip(archivos), `${raiz}.zip`);
    aviso.terminar(`Descargado: ${raiz}.zip`);
  } catch {
    aviso.terminar('No se pudo completar la descarga. Revisa tu conexión e inténtalo de nuevo.');
  }
}

/** Abre la ventana de impresión, donde se puede elegir "Guardar como PDF". */
export async function imprimir(preparar) {
  avisar('En la ventana que se abre, elige "Guardar como PDF".');
  await preparar();
  const cerrados = [...document.querySelectorAll('.documento details:not([open])')];
  cerrados.forEach((d) => { d.open = true; });
  addEventListener('afterprint', () => cerrados.forEach((d) => { d.open = false; }), { once: true });
  setTimeout(() => print(), 150);
}
