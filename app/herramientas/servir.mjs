// Abre la app en esta computadora para probarla.
// Uso: node app/herramientas/servir.mjs [puerto]
import fs from 'node:fs';
import http from 'node:http';
import path from 'node:path';
import { APP, RAIZ, escribirDatos } from './indice.mjs';

const TIPOS = {
  html: 'text/html', css: 'text/css', js: 'text/javascript', mjs: 'text/javascript', json: 'application/json', md: 'text/markdown',
  svg: 'image/svg+xml', webp: 'image/webp', png: 'image/png', jpg: 'image/jpeg', jpeg: 'image/jpeg', gif: 'image/gif', avif: 'image/avif', ico: 'image/x-icon',
  woff2: 'font/woff2', pdf: 'application/pdf', txt: 'text/plain', csv: 'text/csv',
};
const puerto = Number(process.argv[2]) || 4173;

console.log('Preparando los apuntes…');
const { archivos, indice } = escribirDatos(path.join(APP, 'datos'));
// Solo se sirven los archivos que están en Git, para no mostrar archivos privados por accidente.
const permitidos = new Set(archivos);

const servidor = http.createServer((pedido, respuesta) => {
  let ruta;
  try { ruta = decodeURIComponent(new URL(pedido.url, 'http://localhost').pathname).slice(1); } catch { ruta = null; }
  let archivo = null;
  if (ruta?.startsWith('contenido/')) {
    if (permitidos.has(ruta.slice(10))) archivo = path.join(RAIZ, ruta.slice(10));
  } else if (ruta !== null) {
    const candidato = path.join(APP, ruta || 'index.html');
    if (candidato.startsWith(APP + path.sep)) archivo = candidato;
  }
  if (!archivo || !fs.statSync(archivo, { throwIfNoEntry: false })?.isFile()) {
    respuesta.writeHead(404, { 'content-type': 'text/plain; charset=utf-8' }).end('No existe');
    return;
  }
  const tipo = TIPOS[path.extname(archivo).slice(1).toLowerCase()] ?? 'application/octet-stream';
  const texto = /^(text|application\/json|image\/svg)/.test(tipo);
  respuesta.writeHead(200, { 'content-type': texto ? `${tipo}; charset=utf-8` : tipo, 'content-length': fs.statSync(archivo).size, 'cache-control': 'no-store' });
  fs.createReadStream(archivo).pipe(respuesta);
});
servidor.on('error', (e) => {
  console.error(e.code === 'EADDRINUSE' ? `El puerto ${puerto} está ocupado. Prueba con otro: node app/herramientas/servir.mjs ${puerto + 1}` : e.message);
  process.exit(1);
});
servidor.listen(puerto, '127.0.0.1', () => {
  console.log(`Listo: ${indice.materias.length} materias en http://localhost:${puerto}`);
  console.log('Para cerrar, presiona Ctrl + C.');
});
