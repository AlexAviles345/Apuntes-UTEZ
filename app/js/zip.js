// Crea archivos ZIP en el navegador, sin librerías.

const TABLA = new Uint32Array(256).map((_, n) => {
  let c = n;
  for (let k = 0; k < 8; k++) c = c & 1 ? 0xedb88320 ^ (c >>> 1) : c >>> 1;
  return c;
});
function crc32(datos) {
  let c = 0xffffffff;
  for (let i = 0; i < datos.length; i++) c = TABLA[(c ^ datos[i]) & 0xff] ^ (c >>> 8);
  return (c ^ 0xffffffff) >>> 0;
}

const YA_COMPRIMIDO = /\.(webp|png|jpe?g|gif|zip|jar|docx|xlsx|odt|pbix|aia|pkt|woff2?)$/i;

async function comprimir(datos) {
  const flujo = new Blob([datos]).stream().pipeThrough(new CompressionStream('deflate-raw'));
  return new Uint8Array(await new Response(flujo).arrayBuffer());
}

/** Recibe [{ nombre, datos }] y devuelve un Blob con el ZIP. */
export async function crearZip(archivos) {
  const partes = [];
  const central = [];
  let posicion = 0;
  const hoy = new Date();
  const hora = (hoy.getHours() << 11) | (hoy.getMinutes() << 5) | (hoy.getSeconds() >> 1);
  const fecha = ((hoy.getFullYear() - 1980) << 9) | ((hoy.getMonth() + 1) << 5) | hoy.getDate();
  const puedeComprimir = typeof CompressionStream !== 'undefined';

  for (const { nombre, datos } of archivos) {
    const letras = new TextEncoder().encode(nombre);
    let cuerpo = datos;
    let metodo = 0;
    if (puedeComprimir && datos.length > 200 && !YA_COMPRIMIDO.test(nombre)) {
      const menor = await comprimir(datos);
      if (menor.length < datos.length) { cuerpo = menor; metodo = 8; }
    }
    const comun = new DataView(new ArrayBuffer(26));
    comun.setUint16(0, 20, true);          // versión necesaria
    comun.setUint16(2, 0x0800, true);      // nombres en UTF-8
    comun.setUint16(4, metodo, true);
    comun.setUint16(6, hora, true);
    comun.setUint16(8, fecha, true);
    comun.setUint32(10, crc32(datos), true);
    comun.setUint32(14, cuerpo.length, true);
    comun.setUint32(18, datos.length, true);
    comun.setUint16(22, letras.length, true);
    const firma = (n) => { const d = new DataView(new ArrayBuffer(4)); d.setUint32(0, n, true); return d.buffer; };
    partes.push(firma(0x04034b50), comun.buffer, letras, cuerpo);

    const resto = new DataView(new ArrayBuffer(14));
    resto.setUint32(10, posicion, true);
    const version = new DataView(new ArrayBuffer(2));
    version.setUint16(0, 20, true);
    central.push(firma(0x02014b50), version.buffer, comun.buffer, resto.buffer, letras);
    posicion += 30 + letras.length + cuerpo.length;
  }
  const largo = central.reduce((s, p) => s + p.byteLength, 0);
  const fin = new DataView(new ArrayBuffer(22));
  fin.setUint32(0, 0x06054b50, true);
  fin.setUint16(8, archivos.length, true);
  fin.setUint16(10, archivos.length, true);
  fin.setUint32(12, largo, true);
  fin.setUint32(16, posicion, true);
  return new Blob([...partes, ...central, fin.buffer], { type: 'application/zip' });
}
