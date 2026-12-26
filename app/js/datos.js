// Carga el índice y permite encontrar cualquier página por su dirección o por su ruta.
import { codificarRuta } from './texto.js';

export const CONTENIDO = 'contenido/';
export const urlDe = (ruta) => CONTENIDO + codificarRuta(ruta);

const memoria = new Map();
/** Pide un archivo una sola vez. */
export function pedir(url, formato = 'text') {
  const clave = `${formato} ${url}`;
  if (!memoria.has(clave)) {
    memoria.set(clave, fetch(url).then((r) => {
      if (!r.ok) throw new Error(`${r.status} al abrir ${url}`);
      return r[formato]();
    }).catch((e) => { memoria.delete(clave); throw e; }));
  }
  return memoria.get(clave);
}

/** Relaciona direcciones y rutas del repositorio con lo que muestran. */
export function crearMapa(indice) {
  const porId = new Map();
  const porRuta = new Map();
  const porCarpeta = new Map();
  for (const materia of indice.materias) {
    porId.set(materia.id, { tipo: 'materia', materia });
    porCarpeta.set(materia.carpeta, materia.id);
    const orden = [];
    for (const seccion of materia.secciones) {
      porId.set(seccion.id, { tipo: 'seccion', materia, seccion });
      if (!porCarpeta.has(seccion.carpeta)) porCarpeta.set(seccion.carpeta, seccion.id);
      for (const grupo of ['Trabajos', 'Practicas', 'Examenes', 'Apuntes', 'examenes', 'practicas', 'imagenes']) {
        porCarpeta.set(`${seccion.carpeta}/${grupo}`, seccion.id);
      }
      for (const pagina of seccion.guias) {
        porId.set(pagina.id, { tipo: 'guia', materia, seccion, pagina });
        porRuta.set(pagina.ruta, pagina.id);
        orden.push(pagina.id);
      }
      for (const trabajo of seccion.trabajos) {
        porId.set(trabajo.id, { tipo: 'trabajo', materia, seccion, trabajo, pagina: trabajo.paginas[0] });
        porCarpeta.set(trabajo.carpeta, trabajo.id);
        trabajo.paginas.forEach((pagina, i) => {
          if (i) porId.set(pagina.id, { tipo: 'trabajo', materia, seccion, trabajo, pagina });
          porRuta.set(pagina.ruta, pagina.id);
        });
      }
    }
    materia.orden = orden;
  }
  return { porId, porRuta, porCarpeta };
}

/** El trabajo o la sección a la que pertenece un archivo. */
export function lugarDe(ruta, mapa) {
  const partes = ruta.split('/');
  while (partes.length) {
    partes.pop();
    const id = mapa.porCarpeta.get(partes.join('/'));
    if (id) return mapa.porId.get(id);
  }
  return null;
}
