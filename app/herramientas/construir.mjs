// Junta la app y los apuntes en app/_sitio, lista para publicarse.
// Uso: node app/herramientas/construir.mjs
import fs from 'node:fs';
import path from 'node:path';
import { APP, RAIZ, escribirDatos } from './indice.mjs';

const SITIO = path.join(APP, '_sitio');
const FUERA = /^(herramientas|datos|_sitio|README\.md|\.gitignore|temas\.json)$/;

fs.rmSync(SITIO, { recursive: true, force: true });
fs.mkdirSync(SITIO, { recursive: true });
for (const nombre of fs.readdirSync(APP)) {
  if (!FUERA.test(nombre)) fs.cpSync(path.join(APP, nombre), path.join(SITIO, nombre), { recursive: true });
}
const { archivos, indice } = escribirDatos(path.join(SITIO, 'datos'));

let bytes = 0;
const sinDescargar = [];
for (const f of archivos) {
  const origen = path.join(RAIZ, f);
  const datos = fs.readFileSync(origen);
  if (datos.length < 400 && datos.toString('latin1').startsWith('version https://git-lfs')) sinDescargar.push(f);
  const destino = path.join(SITIO, 'contenido', f);
  fs.mkdirSync(path.dirname(destino), { recursive: true });
  fs.writeFileSync(destino, datos);
  bytes += datos.length;
}
// GitHub Pages omite los archivos que empiezan con guion bajo si no existe este archivo.
fs.writeFileSync(path.join(SITIO, '.nojekyll'), '');

if (sinDescargar.length) {
  console.error(`Faltan ${sinDescargar.length} imágenes de Git LFS. Ejecuta "git lfs pull" y vuelve a intentarlo.\n${sinDescargar.slice(0, 5).join('\n')}`);
  process.exit(1);
}
console.log(`Sitio listo en app/_sitio: ${indice.materias.length} materias, ${archivos.length} archivos, ${(bytes / 1048576).toFixed(1)} MB.`);
