// Convierte todos los documentos y avisa si un enlace, una imagen o una fórmula falla.
// Uso: node app/herramientas/revisar.mjs
import fs from 'node:fs';
import path from 'node:path';
import { createRequire } from 'node:module';
import { crearIndice, APP, RAIZ } from './indice.mjs';
import { crearMapa } from '../js/datos.js';
import { md, prepararDocumento, resolverEnlace } from '../js/markdown.js';

const katex = createRequire(import.meta.url)(path.join(APP, 'lib/katex/katex.min.js'));
const { indice, archivos } = crearIndice();
const mapa = crearMapa(indice);
const existe = new Set(archivos);
const carpetas = new Set(archivos.flatMap((f) => f.split('/').slice(0, -1).map((_, i, p) => p.slice(0, i + 1).join('/'))));
const problemas = [];
const cuenta = { documentos: 0, enlaces: 0, imagenes: 0, formulas: 0, diagramas: 0, codigos: 0 };

// Anclas de cada documento, para comprobar los enlaces con #.
const anclas = new Map();
const tokensDe = (ruta) => md.parse(prepararDocumento(fs.readFileSync(path.join(RAIZ, ruta), 'utf8')), {});
for (const ruta of mapa.porRuta.keys()) {
  const tokens = tokensDe(ruta);
  anclas.set(ruta, { tokens, ids: new Set(tokens.filter((t) => t.type === 'heading_open').map((t) => t.attrGet('id'))) });
}

for (const [ruta, { tokens, ids }] of anclas) {
  cuenta.documentos++;
  const falla = (que, detalle) => problemas.push(`${ruta}\n    ${que}: ${detalle}`);
  const revisarEnlace = (href, imagen) => {
    cuenta[imagen ? 'imagenes' : 'enlaces']++;
    const d = resolverEnlace(ruta, href, mapa);
    if (d.tipo === 'roto') falla('enlace que no se puede abrir', href);
    else if (d.tipo === 'archivo' && !existe.has(d.ruta) && !carpetas.has(d.ruta)) falla(imagen ? 'imagen que no existe' : 'archivo que no existe', href);
    else if (d.tipo === 'ancla' && d.ir && !ids.has(d.ir)) falla('sección que no existe', href);
    else if (d.tipo === 'pagina' && d.ir) {
      const destino = mapa.porId.get(d.id)?.pagina?.ruta;
      if (destino && !anclas.get(destino)?.ids.has(d.ir)) falla('sección que no existe', href);
    }
  };
  const formula = (t, bloque) => {
    cuenta.formulas++;
    try { katex.renderToString(t.trim(), { displayMode: bloque, throwOnError: true, strict: 'ignore' }); } catch (e) { falla('fórmula con error', `${e.message.slice(0, 90)} | ${t.slice(0, 60)}`); }
  };
  const recorrer = (lista) => {
    for (const t of lista) {
      if (t.type === 'link_open') revisarEnlace(t.attrGet('href'), false);
      if (t.type === 'image') revisarEnlace(t.attrGet('src'), true);
      if (t.type === 'formula') formula(t.content, t.meta.bloque);
      if (t.type === 'fence') {
        const l = t.info.trim().toLowerCase();
        if (l === 'math') formula(t.content, true); else if (l === 'mermaid') cuenta.diagramas++; else cuenta.codigos++;
      }
      if (t.type === 'text' && /\$[^$\n]*\\(frac|sum|text|cdot|bar|hat|sqrt)/.test(t.content)) falla('fórmula sin convertir', t.content.slice(0, 90));
      if (/^html_/.test(t.type)) for (const m of t.content.matchAll(/<(?:img|a)\s[^>]*(?:src|href)="([^"]+)"/g)) revisarEnlace(m[1], /<img/.test(m[0]));
      if (t.children) recorrer(t.children);
    }
  };
  recorrer(tokens);
}

console.log(cuenta);
console.log(problemas.length ? `\n${problemas.length} problemas:\n\n${problemas.join('\n')}` : '\nSin problemas.');
process.exitCode = problemas.length ? 1 : 0;
