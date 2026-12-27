// API de tareas en memoria, sin instalar paquetes. Se ejecuta con: node servidor.js
const http = require('node:http');
const fs = require('node:fs');
const path = require('node:path');

const PUERTO = 3000;
const TIPOS = { '.html': 'text/html; charset=utf-8', '.js': 'text/javascript; charset=utf-8' };
let tareas = [{ id: 1, titulo: 'Leer la guía' }, { id: 2, titulo: 'Hacer la práctica' }];
let siguiente = 3;

function json(res, estado, datos) {
  res.writeHead(estado, { 'Content-Type': 'application/json; charset=utf-8' });
  res.end(datos === undefined ? '' : JSON.stringify(datos));
}

async function leerCuerpo(req) {
  let texto = '';
  for await (const parte of req) texto += parte;
  return JSON.parse(texto);
}

const servidor = http.createServer(async (req, res) => {
  const { pathname } = new URL(req.url, `http://localhost:${PUERTO}`);
  const coincide = pathname.match(/^\/api\/tareas(?:\/(\d+))?$/);

  if (!coincide) {
    // Solo se entregan los archivos de esta lista
    const permitidos = ['index.html', ...fs.readdirSync(path.join(__dirname, 'metodos')).map((f) => `metodos/${f}`)];
    const archivo = pathname === '/' ? 'index.html' : pathname.slice(1);
    if (!permitidos.includes(archivo)) return json(res, 404, { error: 'No existe' });
    res.writeHead(200, { 'Content-Type': TIPOS[path.extname(archivo)] });
    return res.end(fs.readFileSync(path.join(__dirname, archivo)));
  }

  const id = Number(coincide[1]);
  const tarea = tareas.find((t) => t.id === id);

  if (req.method === 'GET' && !coincide[1]) return json(res, 200, tareas);

  if (req.method === 'POST' || req.method === 'PUT') {
    let datos;
    try {
      datos = await leerCuerpo(req);
    } catch {
      return json(res, 400, { error: 'El cuerpo no es JSON válido' });
    }
    const titulo = String(datos?.titulo ?? '').trim();
    if (!titulo) return json(res, 400, { error: 'Falta el título' });
    if (req.method === 'POST') {
      const nueva = { id: siguiente++, titulo };
      tareas.push(nueva);
      return json(res, 201, nueva);
    }
    if (!tarea) return json(res, 404, { error: 'No existe esa tarea' });
    tarea.titulo = titulo;
    return json(res, 200, tarea);
  }

  if (req.method === 'DELETE') {
    if (!tarea) return json(res, 404, { error: 'No existe esa tarea' });
    tareas = tareas.filter((t) => t.id !== id);
    return json(res, 204);
  }

  return json(res, 405, { error: 'Método no permitido' });
});

servidor.listen(PUERTO, '127.0.0.1', () => console.log(`Abre http://localhost:${PUERTO}`));
