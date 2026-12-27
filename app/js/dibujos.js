// Un dibujo a mano para cada tema. Todos miden 240 x 160 y usan el color del tema.
// Clases: "r" rellena con el color del tema, "f" es una línea fina, "t" es texto.
const L = (d, clase = '') => `<path pathLength="1" class="${clase}" d="${d}"/>`;
const O = (x, y, r, clase = '') => L(`M${x - r} ${y}a${r} ${r} 0 1 1 ${2 * r} 0a${r} ${r} 0 1 1 ${-2 * r} 0`, clase);
const T = (x, y, texto, tam = 15) => `<text x="${x}" y="${y}" font-size="${tam}">${texto}</text>`;

const DIBUJOS = {
  programacion: L('M24 14h62a12 12 0 0 1 0 26H24a12 12 0 0 1 0-26Z', 'r') + T(33, 32, 'inicio') + L('M55 41v22m-6-7 6 8 6-8')
    + L('M55 66l43 29-43 29-43-29Z') + T(34, 100, 'x &lt; 3') + L('M99 95h42m-8-6 9 6-9 6') + T(108, 87, 'sí', 14)
    + L('M146 76h76v38h-76Z', 'r') + T(155, 100, 'x = x + 1', 14) + L('M184 75c2-34-30-48-88-46m9-8-10 8 9 7') + L('M55 125v22m-6-7 6 8 6-8') + T(64, 144, 'no', 14),
  web: L('M22 16h196a8 8 0 0 1 8 8v112a8 8 0 0 1-8 8H22a8 8 0 0 1-8-8V24a8 8 0 0 1 8-8Z') + L('M15 42h210') + O(29, 29, 3.5, 'r') + O(42, 29, 3.5, 'r') + O(55, 29, 3.5, 'r')
    + L('M70 24h140v11H70Z', 'f') + L('M30 57h86v44H30Z', 'r') + L('M31 99l24-24 17 15 14-10 29 20', 'f') + L('M134 62h76M134 76h62M134 90h70', 'f') + L('M30 118h50v14H30Z') + T(96, 131, '&lt;/&gt;', 20)
    + L('M168 104l6 40 10-12 15 14 6-7-15-13 14-6Z', 'r'),
  moviles: L('M80 8h68a12 12 0 0 1 12 12v120a12 12 0 0 1-12 12H80a12 12 0 0 1-12-12V20a12 12 0 0 1 12-12Z') + L('M104 18h20') + L('M69 32h90M69 130h90', 'f') + O(114, 141, 4)
    + L('M70 98c20-16 28 10 46-4s26-22 42-12M92 32c-6 22 14 36 6 58s6 28 2 40', 'f') + L('M120 88c-14-16-19-24-19-32a19 19 0 0 1 38 0c0 8-5 16-19 32Z', 'r') + O(120, 56, 6)
    + L('M176 26h44a8 8 0 0 1 8 8v20a8 8 0 0 1-8 8h-26l-12 11 2-11h-8a8 8 0 0 1-8-8V34a8 8 0 0 1 8-8Z', 'r') + T(180, 50, '¡hola!', 15) + L('M50 60c-10 10-10 28 0 38M38 50c-17 17-17 41 0 58', 'f'),
  datos: L('M14 40c0-24 74-24 74 0s-74 24-74 0Z', 'r') + L('M14 40v78c0 24 74 24 74 0V40') + L('M14 66c0 24 74 24 74 0M14 92c0 24 74 24 74 0', 'f') + L('M96 80h28m-8-7 9 7-9 7')
    + L('M134 30h92v100h-92Z') + L('M134 30h92v24h-92Z', 'r') + T(141, 47, 'id  nombre', 14) + L('M164 31v98M135 79h90M135 104h90', 'f') + T(144, 72, '1', 14) + T(174, 72, 'Ana', 14) + T(144, 97, '2', 14) + T(174, 97, 'Beto', 14) + T(144, 122, '3', 14) + T(174, 122, 'Luz', 14),
  redes: L('M84 58c-20 0-24-26-4-29 2-22 34-26 42-8 16-9 34 3 29 18 16 4 12 21-3 19Z', 'r') + T(88, 45, 'internet', 14) + L('M118 59v20') + L('M84 80h68v20H84Z') + O(96, 90, 2.5) + O(107, 90, 2.5) + L('M124 90h20', 'f')
    + L('M92 101l-46 20M118 101v18M144 101l46 20') + L('M22 122h46v24H22ZM38 146v8M32 154h26') + L('M95 122h46v24H95ZM118 146v8M106 154h24', 'r') + L('M172 122h46v24h-46ZM195 146v8M182 154h26'),
  sistemas: L('M20 14h124a7 7 0 0 1 7 7v82a7 7 0 0 1-7 7H20a7 7 0 0 1-7-7V21a7 7 0 0 1 7-7Z') + L('M24 25h116v74H24Z', 'r') + T(33, 47, '$ ls', 16) + T(33, 68, 'fotos  tareas', 14) + T(33, 89, '$ _', 16) + L('M70 111l-5 27M94 111l5 27M48 139h68')
    + L('M176 14h48a5 5 0 0 1 5 5v114a5 5 0 0 1-5 5h-48a5 5 0 0 1-5-5V19a5 5 0 0 1 5-5Z') + L('M182 28h36M182 40h36', 'f') + L('M182 54h36v14h-36Z', 'r') + O(200, 92, 9) + L('M200 86v7') + L('M184 116h32M184 125h32', 'f'),
  electronica: L('M44 74V28h40l5-10 9 20 9-20 9 20 9-20 5 10h34') + T(94, 58, '220 Ω', 15) + L('M164 28v26') + L('M144 54h40l-20 30Z', 'r') + L('M144 86h40') + L('M164 86v46H44V88') + L('M24 74h40') + L('M34 88h20') + T(12, 66, '+', 20) + L('M194 58l18-14m-9 0 10-1 0 10M200 74l18-14m-9 0 10-1 0 10') + T(190, 112, '¡luz!', 16),
  matematicas: L('M26 10v134h202M20 18l6-9 6 9M220 138l9 6-9 6') + L('M34 142c44-2 50-112 88-112s46 110 94 112') + L('M88 142V72c10-22 20-42 34-42s24 20 34 42v70Z', 'r') + L('M122 34v108', 'f') + T(116, 24, 'μ', 17) + T(180, 60, 'y = f(x)', 15) + L('M176 66c-12 2-18 8-23 16m0-9-1 10 9-2', 'f') + O(52, 108, 2.5) + O(62, 120, 2.5) + O(186, 112, 2.5),
  calidad: L('M46 20h108a7 7 0 0 1 7 7v118a7 7 0 0 1-7 7H46a7 7 0 0 1-7-7V27a7 7 0 0 1 7-7Z') + L('M78 12h44v16H78Z', 'r') + L('M54 44h18v18H54ZM54 76h18v18H54ZM54 108h18v18H54Z') + L('M56 52l7 7 16-20M56 84l7 7 16-20') + L('M88 54h58M88 86h46M88 118h54', 'f')
    + L('M186 30h34v66l-17 24-17-24Z', 'r') + L('M186 44h34M186 96h34', 'f') + L('M198 112l5 8 5-8') + L('M176 140c12-9 20 8 30 0s12-4 18-2'),
  seguridad: L('M36 70V48a26 26 0 0 1 52 0v22') + L('M24 70h76a7 7 0 0 1 7 7v62a7 7 0 0 1-7 7H24a7 7 0 0 1-7-7V77a7 7 0 0 1 7-7Z', 'r') + O(62, 101, 8) + L('M62 109v17')
    + T(124, 20, 'contraseña', 14) + L('M124 28h100v26H124Z') + O(137, 41, 3, 'r') + O(150, 41, 3, 'r') + O(163, 41, 3, 'r') + O(176, 41, 3, 'r') + O(189, 41, 3, 'r') + L('M203 34v14', 'f')
    + O(142, 90, 15, 'r') + O(142, 90, 5) + L('M157 90h66v13M208 90v10') + T(124, 142, 'hola', 15) + L('M160 137h19m-7-5 8 5-8 5') + T(187, 142, '4d18…', 15),
  otras: L('M50 14h120v132H50Z') + L('M66 40h88M66 62h88M66 84h60', 'f') + L('M186 40h20v76l-10 18-10-18Z', 'r'),
};

/** Crea el dibujo de un tema. Es decorativo, por eso los lectores de pantalla lo omiten. */
export function dibujo(tema, clase = '') {
  const s = document.createElementNS('http://www.w3.org/2000/svg', 'svg');
  s.setAttribute('viewBox', '0 0 240 160');
  s.setAttribute('class', `dibujo ${clase}`);
  s.setAttribute('aria-hidden', 'true');
  // Los trazos están escritos en este archivo, no vienen de los documentos.
  const partes = DIBUJOS[tema] ?? DIBUJOS.otras;
  const textos = partes.match(/<text.*?<\/text>/g) ?? [];
  // El efecto de trazo a mano va solo en las líneas, para que las palabras se lean bien.
  s.innerHTML = `<g filter="url(#a-mano)">${partes.replace(/<text.*?<\/text>/g, '')}</g>${textos.join('')}`;
  return s;
}
