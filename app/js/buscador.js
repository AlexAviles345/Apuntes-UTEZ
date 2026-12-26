// Buscador de todos los documentos. Descarga su índice la primera vez que se usa.
import { pedir } from './datos.js';
import { normalizar } from './texto.js';

const VACIAS = new Set(('a al algo como con cual cuando de del donde e el ella en entre era es esta este esto hacer hace hago '
  + 'hay la las lo los mas me mi muy no o para pero por porque que quien quiero se ser si sin sirve sobre son su sus tan te tengo tiene tu '
  + 'un una uno usar uso y ya cuales significa puedo').split(' '));

// Secciones que repiten palabras del tema sin explicarlo.
const POCO_UTILES = /pregunta|repas|examen|revisión|objetivo|profundizar|fuentes/i;

let documentos;
async function preparar(mapa) {
  if (!documentos) {
    documentos = pedir('datos/buscador.json', 'json').then((d) => d.map(([id, secciones]) => {
      const lugar = mapa.porId.get(id);
      const titulo = lugar.tipo === 'trabajo' && lugar.pagina === lugar.trabajo.paginas[0] ? lugar.trabajo.titulo : lugar.pagina.titulo;
      return {
        id, lugar, titulo,
        nTitulo: ` ${normalizar(titulo)}`,
        nMateria: ` ${normalizar(lugar.materia.nombre)}`,
        secciones: secciones.map(([t, ancla, texto]) => ({ titulo: t, ancla, texto, nTitulo: ` ${normalizar(t)}`, nTexto: ` ${normalizar(texto)}` })),
      };
    })).catch((e) => { documentos = undefined; throw e; });
  }
  return documentos;
}

/** "¿Qué son las subredes?" -> ["subred"]. Quita palabras vacías y plurales. */
export function palabrasDe(consulta) {
  const todas = normalizar(consulta).split(/[^a-z0-9+#.ñ]+/).map((p) => p.replace(/^\.+|\.+$/g, '')).filter(Boolean);
  const utiles = todas.filter((p) => !VACIAS.has(p));
  return [...new Set((utiles.length ? utiles : todas).map((p) => (p.length > 4 ? p.replace(/(?:es|s)$/, '') : p)))];
}

const escapar = (t) => t.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');

export async function buscar(consulta, mapa) {
  const palabras = palabrasDe(consulta);
  if (!palabras.length) return { palabras, resultados: [] };
  const D = await preparar(mapa);
  // Cada palabra debe empezar igual que una palabra del texto: "red" encuentra "redes", no "pared".
  const reglas = palabras.map((p) => new RegExp(`(?<![a-z0-9])${escapar(p)}${p.length < 4 ? '(?![a-z0-9])' : ''}`, 'g'));
  const contiene = (r, t) => { r.lastIndex = 0; return r.test(t); };
  const veces = (r, t) => Math.min(6, t.match(r)?.length ?? 0);

  const evaluar = (minimas) => {
    const salida = [];
    for (const d of D) {
      const enTitulo = reglas.map((r) => contiene(r, d.nTitulo));
      const enMateria = reglas.map((r) => contiene(r, d.nMateria));
      let mejor = null;
      const otras = [];
      const cubiertas = new Set();
      for (const s of d.secciones) {
        let puntos = 0;
        let halladas = 0;
        let titulares = 0;
        reglas.forEach((r, i) => {
          const t = contiene(r, s.nTitulo);
          const n = veces(r, s.nTexto);
          if (t) titulares++;
          if (t || n) { cubiertas.add(i); halladas++; }
          if (t || n || enTitulo[i]) puntos += (t ? 14 : 0) + n * 1.5;
        });
        if (!halladas) continue;
        // Una sección cuyo título tiene todas las palabras suele ser la explicación que se busca.
        if (titulares === reglas.length) puntos += 32;
        if (POCO_UTILES.test(s.titulo)) puntos *= 0.4;
        puntos *= halladas / reglas.length;
        const r = { s, puntos };
        if (!mejor || puntos > mejor.puntos) { if (mejor) otras.push(mejor); mejor = r; } else otras.push(r);
      }
      enTitulo.forEach((v, i) => v && cubiertas.add(i));
      if (cubiertas.size < minimas) continue;
      const puntos = (enTitulo.filter(Boolean).length * 30 + enMateria.filter(Boolean).length * 6 + (mejor?.puntos ?? 0)
        + Math.min(10, otras.reduce((a, o) => a + o.puntos, 0) * 0.1)) * (d.lugar.tipo === 'guia' ? 1.5 : 1) * (d.id === d.lugar.materia.orden[0] ? 1.2 : 1) * (cubiertas.size / reglas.length);
      if (puntos > 0) salida.push({ ...d, puntos, mejor: mejor?.s ?? d.secciones[0], otras: otras.sort((a, b) => b.puntos - a.puntos).filter((o) => o.s.titulo && o.puntos >= 10).slice(0, 3).map((o) => o.s) });
    }
    return salida.sort((a, b) => b.puntos - a.puntos);
  };
  let resultados = evaluar(reglas.length);
  if (!resultados.length && reglas.length > 1) resultados = evaluar(1);
  return { palabras, resultados };
}

/** Recorta el texto alrededor de la primera coincidencia y separa las partes que se resaltan. Con largo 0 no recorta. */
export function fragmento(texto, palabras, largo = 190) {
  const n = normalizar(texto);
  const parejo = n.length === texto.length;
  const regla = new RegExp(`(?<![a-z0-9])(?:${palabras.map(escapar).join('|')})[a-z0-9]*`, 'g');
  const primero = parejo ? n.search(regla) : 0;
  let desde = largo ? Math.max(0, primero - 60) : 0;
  largo ||= texto.length;
  if (desde) desde = texto.indexOf(' ', desde) + 1;
  const corte = texto.slice(desde, desde + largo);
  const partes = [];
  let fin = 0;
  if (parejo) {
    for (const m of n.slice(desde, desde + largo).matchAll(regla)) {
      partes.push([corte.slice(fin, m.index), false], [corte.slice(m.index, m.index + m[0].length), true]);
      fin = m.index + m[0].length;
    }
  }
  partes.push([corte.slice(fin), false]);
  if (desde) partes.unshift(['… ', false]);
  if (desde + largo < texto.length) partes.push(['…', false]);
  return partes.filter(([t]) => t);
}
