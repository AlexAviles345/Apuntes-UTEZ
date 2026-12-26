// Funciones de texto que usan tanto el sitio como el generador (Node).

/** Quita acentos y pasa a minúsculas: "Árboles" -> "arboles". */
export const normalizar = (t) =>
  t.normalize('NFD').replace(/[\u0300-\u036f]/g, '').toLowerCase();

/** Identificador corto para direcciones: "Base de datos" -> "base-de-datos". */
export const identificador = (t) =>
  normalizar(t).replace(/[^a-z0-9]+/g, '-').replace(/^-+|-+$/g, '');

/** Ancla de un encabezado, con las mismas reglas que GitHub. */
export const ancla = (t) =>
  t.trim().toLowerCase().replace(/[^\p{L}\p{M}\p{N}\p{Pc}\- ]/gu, '').replace(/ /g, '-');

/** Genera anclas sin repetir dentro de un documento: "notas", "notas-1"… */
export function contadorDeAnclas() {
  const vistas = new Map();
  return (texto) => {
    const base = ancla(texto);
    const n = vistas.get(base) ?? 0;
    vistas.set(base, n + 1);
    return n ? `${base}-${n}` : base;
  };
}

/** Une una ruta relativa a la carpeta de un documento. Devuelve null si se sale del repositorio. */
export function resolverRuta(documento, relativa) {
  const partes = relativa.startsWith('/') ? [] : documento.split('/').slice(0, -1);
  for (const p of relativa.split('/')) {
    if (p === '' || p === '.') continue;
    if (p === '..') { if (!partes.length) return null; partes.pop(); } else partes.push(p);
  }
  return partes.join('/');
}

/** Convierte una ruta del repositorio en una dirección válida. */
export const codificarRuta = (ruta) => ruta.split('/').map(encodeURIComponent).join('/');

export const decodificar = (t) => { try { return decodeURIComponent(t); } catch { return t; } };

/** Deja solo el texto de un fragmento en Markdown. */
export const textoPlano = (md) => md
  .replace(/!\[[^\]]*\]\([^)]*\)/g, ' ')
  .replace(/\[([^\]]*)\]\([^)]*\)/g, '$1')
  .replace(/<\/?[a-zA-Z][^>]*>/g, ' ')
  .replace(/^\s*>+\s?(\[![A-Z]+\])?/gm, '')
  .replace(/^\s*\|?[\s:|-]+\|[\s:|-]*$/gm, ' ')
  .replace(/^\s*(?:[-*+]|\d+\.)\s+(?:\[[ xX]\]\s+)?/gm, '')
  .replace(/^[ \t]*\|(.*)\|[ \t]*$/gm, (_, fila) => `${fila.split('|').map((c) => c.trim()).filter(Boolean).join(' · ')}.`)
  .replace(/\|/g, ' ')
  .replace(/[`*]|(?<!\w)_|_(?!\w)|~~/g, '')
  .replace(/\\([\\`*_{}[\]()#+\-.!|$<>])/g, '$1')
  .replace(/\s+/g, ' ')
  .trim();

/** Tamaño legible: 1536 -> "1.5 KB". */
export function tamano(bytes) {
  if (bytes < 1024) return `${bytes} B`;
  if (bytes < 1048576) return `${(bytes / 1024).toFixed(bytes < 10240 ? 1 : 0)} KB`;
  return `${(bytes / 1048576).toFixed(1)} MB`;
}
