# Interfaces con Next.js

Cómo se construye la parte que ve la persona: páginas con Next.js, datos compartidos con Context, componentes ordenados con Atomic Design y aplicaciones grandes divididas en microfrontends.

La parte del servidor (NestJS, Prisma, Redis, OpenAPI y API Gateway) está en la [guía de microservicios](Guia%20complementaria%20-%20Microservicios%20con%20NestJS.md).

## Tabla de Contenidos

1. [Qué agrega Next.js a React](#1-qué-agrega-nextjs-a-react)
2. [Crear un proyecto](#2-crear-un-proyecto)
3. [Componentes de servidor y de cliente](#3-componentes-de-servidor-y-de-cliente)
4. [Archivos con nombre especial](#4-archivos-con-nombre-especial)
5. [Una lista y su detalle](#5-una-lista-y-su-detalle)
6. [Cuándo se arma la página](#6-cuándo-se-arma-la-página)
7. [Rutas de API y proxy](#7-rutas-de-api-y-proxy)
8. [Hooks que se usan a diario](#8-hooks-que-se-usan-a-diario)
9. [Context y Provider](#9-context-y-provider)
10. [Atomic Design](#10-atomic-design)
11. [Cómo decidir el nivel](#11-cómo-decidir-el-nivel)
12. [Microfrontends](#12-microfrontends)
13. [Cargar un módulo desde otro servidor](#13-cargar-un-módulo-desde-otro-servidor)
14. [Compartir paquetes en un monorepo](#14-compartir-paquetes-en-un-monorepo)
15. [Errores frecuentes](#15-errores-frecuentes)
16. [Glosario](#16-glosario)
17. [Preguntas de repaso](#17-preguntas-de-repaso)
18. [Para profundizar](#18-para-profundizar)

---

## 1. Qué agrega Next.js a React

**React** dibuja componentes. No decide cómo se organizan las páginas, de dónde salen los datos ni qué ve un buscador. **Next.js** es un marco construido sobre React que ya trae esas decisiones tomadas.

| Necesidad | React solo | Next.js |
|---|---|---|
| **Páginas** | Instalar una biblioteca de rutas | Una carpeta es una ruta |
| **Datos** | Se piden cuando la página ya cargó | Se pueden pedir en el servidor |
| **Buscadores** | Reciben una página casi vacía | Reciben el HTML completo |
| **Imágenes** | `<img>` tal cual | Tamaño y formato ajustados |
| **API propia** | Otro proyecto | Dentro del mismo |

Componentes, props y estado desde cero están en [Desarrollo móvil multiplataforma](../../../05-5to-cuatrimestre/Desarrollo-m%C3%B3vil-multiplataforma/README.md), con React Native. Consumir una API desde React se explica en [Desarrollo web profesional](../../../08-8vo-cuatrimestre/Desarrollo-web-profesional/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#7-usar-la-api-desde-react).

---

## 2. Crear un proyecto

```bash
npx create-next-app@latest biblioteca
cd biblioteca
npm run dev
```

El asistente pregunta por TypeScript, ESLint, Tailwind y la carpeta `src`. La página queda en <http://localhost:3000>.

| Archivo | Para qué sirve |
|---|---|
| `app/` | Las páginas |
| `app/layout.tsx` | Lo que se repite en todas: `<html>`, menú, pie |
| `app/globals.css` | Estilos generales |
| `next.config.ts` | Ajustes: por ejemplo, de qué sitios se aceptan imágenes |
| `tsconfig.json` | TypeScript y el atajo `@/` |
| `public/` | Archivos que se sirven tal cual |

| Comando | Qué hace |
|---|---|
| `npm run dev` | Trabajar, con recarga automática |
| `npm run build` | Preparar la versión final y **revisar los tipos** |
| `npm start` | Servir la versión final |
| `npm run lint` | Buscar errores comunes |

> Ejecuta `npm run build` antes de entregar. El modo de desarrollo solo compila las páginas que abres, así que un archivo roto que nadie visita pasa desapercibido.

---

## 3. Componentes de servidor y de cliente

En la carpeta `app` todo componente se ejecuta **en el servidor**, salvo que se indique lo contrario. Es como un restaurante: la cocina (servidor) prepara el plato y la mesa (navegador) lo recibe listo. Solo se cocina en la mesa lo que necesita interacción.

| | De servidor | De cliente |
|---|---|---|
| **Se marca con** | Nada | `"use client"` en la primera línea |
| **Dónde se ejecuta** | En el servidor | En el navegador (y una primera vez en el servidor) |
| **Puede leer la base o usar claves** | Sí | No: todo lo que recibe es público |
| **Puede usar `useState`, `onClick`** | No | Sí |
| **JavaScript que descarga la persona** | Nada | El del componente y lo que importe |

**Regla práctica:** empieza en el servidor y marca como cliente solo la pieza que se mueve.

```mermaid
flowchart TB
    P["page.tsx<br>servidor: pide los libros"] --> B["Buscador.tsx<br>cliente: filtra al escribir"]
    P --> T["Título<br>servidor"]
```

`"use client"` marca una frontera: todo lo que ese archivo importe también viaja al navegador. Por eso no se pone en `layout.tsx` ni en la página completa.

---

## 4. Archivos con nombre especial

Next.js reconoce ciertos nombres dentro de cada carpeta:

| Archivo | Cuándo aparece |
|---|---|
| `page.tsx` | Es la página de esa ruta |
| `layout.tsx` | Envuelve a la página y no se vuelve a cargar al navegar |
| `loading.tsx` | Mientras llegan los datos |
| `error.tsx` | Si algo falló. Debe ser de cliente |
| `not-found.tsx` | Si se llamó a `notFound()` |
| `route.ts` | Es una API, no una página |

| Carpeta | Dirección |
|---|---|
| `app/libros/page.tsx` | `/libros` |
| `app/libros/[id]/page.tsx` | `/libros/7` |
| `app/(admin)/reportes/page.tsx` | `/reportes`: los paréntesis agrupan sin cambiar la dirección |

---

## 5. Una lista y su detalle

Es el ejercicio más común: mostrar elementos y abrir uno. Este ejemplo es una biblioteca.

**La página** pide los datos en el servidor:

```tsx
// app/page.tsx
import { Suspense } from "react";
import { Buscador } from "@/componentes/Buscador";
import { obtenerLibros } from "@/lib/libros";

async function ListaDeLibros() {
  const libros = await obtenerLibros();
  return <Buscador libros={libros} />;
}

export default function Inicio() {
  return (
    <main>
      <h1>Biblioteca</h1>
      <Suspense fallback={<p>Cargando libros...</p>}>
        <ListaDeLibros />
      </Suspense>
    </main>
  );
}
```

**El buscador** filtra en el navegador:

```tsx
// componentes/Buscador.tsx
"use client";

import Link from "next/link";
import { useMemo, useState } from "react";
import type { Libro } from "@/lib/libros";

export function Buscador({ libros }: { libros: Libro[] }) {
  const [texto, setTexto] = useState("");
  const visibles = useMemo(
    () => libros.filter((l) => l.titulo.toLowerCase().includes(texto.trim().toLowerCase())),
    [libros, texto],
  );

  return (
    <section>
      <label>
        Buscar <input type="search" value={texto} onChange={(e) => setTexto(e.target.value)} />
      </label>
      {visibles.length === 0 && <p>Ningún libro coincide con &quot;{texto}&quot;.</p>}
      <ul>
        {visibles.map((l) => (
          <li key={l.id}><Link href={`/libros/${l.id}`}>{l.titulo}</Link></li>
        ))}
      </ul>
    </section>
  );
}
```

**El detalle** recibe el número en la dirección:

```tsx
// app/libros/[id]/page.tsx
import type { Metadata } from "next";
import Link from "next/link";
import { notFound } from "next/navigation";
import { obtenerLibro } from "@/lib/libros";

interface Props {
  params: Promise<{ id: string }>;
}

export async function generateMetadata({ params }: Props): Promise<Metadata> {
  const libro = await obtenerLibro(Number((await params).id));
  return { title: libro?.titulo ?? "No encontrado" };
}

export default async function DetalleDeLibro({ params }: Props) {
  const { id } = await params;
  const libro = await obtenerLibro(Number(id));
  if (!libro) notFound();

  return (
    <main>
      <Link href="/">Volver</Link>
      <h1>{libro.titulo}</h1>
      <p>{libro.autor}</p>
    </main>
  );
}
```

Tres cosas que se olvidan:

- `params` es una **promesa** desde Next.js 15, y en la 16 ya no se puede leer sin `await`.
- Sin `notFound()`, un número inexistente termina en un error 500 en lugar de un 404.
- `generateMetadata` pone el título de la pestaña. Sin él se queda "Create Next App".

### Pedir datos a una API externa

```ts
export async function obtenerProductos(): Promise<Producto[]> {
  const res = await fetch("https://api.ejemplo.com/productos", {
    next: { revalidate: 3600 },          // se guarda una hora
  });
  if (!res.ok) throw new Error(`La API respondió ${res.status}`);
  return res.json();
}
```

`fetch` no falla con un 404 o un 500: hay que revisar `res.ok`. Y TypeScript confía en lo que le digas; si la API cambia un campo, solo lo notarás al ejecutarla.

### Imágenes

```tsx
<Image src={foto} alt={titulo} fill sizes="(max-width: 768px) 100vw, 25vw" />
```

Con `fill` hay que indicar `sizes`. Si falta, el navegador supone que la imagen ocupa toda la pantalla y pide una mucho más grande de la necesaria. Los sitios externos se autorizan en `next.config.ts` con `images.remotePatterns`.

---

## 6. Cuándo se arma la página

| Siglas | Cuándo se crea el HTML | Sirve para |
|---|---|---|
| **SSG** | Una vez, al compilar | Página de inicio, documentación |
| **ISR** | Al compilar, y se renueva cada cierto tiempo | Catálogo que cambia cada hora |
| **SSR** | En cada visita | Datos de la persona que entró |
| **CSR** | En el navegador | Tableros con mucha interacción |

Al terminar `npm run build` aparece una lista. El símbolo dice cómo quedó cada ruta:

```text
┌ ○ /                  estática
├ ƒ /api/libros        dinámica
└ ƒ /libros/[id]       dinámica
```

> **Cuidado con lo estático.** Una página que pide datos sin indicar nada puede quedar fija con lo que había al compilar. Si un precio cambia, no se verá. Usa `revalidate` o, si debe ser del momento, `cache: "no-store"`.

---

## 7. Rutas de API y proxy

Un archivo `route.ts` responde datos en lugar de una página:

```ts
// app/api/libros/route.ts
import { NextResponse, type NextRequest } from "next/server";
import { obtenerLibros } from "@/lib/libros";

export async function GET(request: NextRequest) {
  const autor = request.nextUrl.searchParams.get("autor");
  const libros = await obtenerLibros();
  return NextResponse.json(autor ? libros.filter((l) => l.autor === autor) : libros);
}
```

Sirve para esconder una clave: el navegador llama a tu ruta y tu servidor llama a la API externa.

**Proxy** es código que se ejecuta antes de abrir una página. Hasta la versión 15 el archivo se llamaba `middleware.ts`; en la 16 es `proxy.ts`:

```ts
// proxy.ts
import { NextResponse, type NextRequest } from "next/server";

export function proxy(request: NextRequest) {
  if (!request.cookies.has("sesion")) {
    return NextResponse.redirect(new URL("/", request.url));
  }
  return NextResponse.next();
}

export const config = { matcher: "/admin/:path*" };
```

> Esto solo evita que se vea la pantalla. La revisión de verdad se hace donde se leen los datos: cualquiera puede inventar una cookie llamada `sesion`.

---

## 8. Hooks que se usan a diario

| Hook | Qué hace | Ejemplo |
|---|---|---|
| `useState` | Guarda un valor y redibuja al cambiar | Texto de un buscador |
| `useEffect` | Sincroniza con algo externo | Escuchar una tecla |
| `useMemo` | Recuerda el resultado de un cálculo | Ordenar una lista larga |
| `useCallback` | Recuerda una función | Pasarla a un componente optimizado |
| `useRef` | Guarda algo sin redibujar | Un campo, un temporizador |
| `useContext` | Lee un valor compartido | Tema, usuario actual |
| Propio | Agrupa lógica que se repite | `useCarrito()` |

Dos confusiones comunes:

**`useEffect` para calcular.** Si un dato sale de otro, no hace falta un efecto:

```tsx
// De más: redibuja dos veces
const [total, setTotal] = useState(0);
useEffect(() => setTotal(precio * cantidad), [precio, cantidad]);

// Basta con esto
const total = precio * cantidad;
```

**`sort` cambia el arreglo original.** Antes de ordenar algo que está en el estado se copia: `[...productos].sort(...)`.

---

## 9. Context y Provider

Pasar un dato por cinco componentes que no lo usan se llama *prop drilling*. **Context** abre un canal: quien está dentro puede leerlo directo.

| Pieza | Comparación | En código |
|---|---|---|
| **Context** | El canal de radio | `createContext` |
| **Provider** | La antena que transmite | `<TemaContext value={...}>` |
| **`useContext`** | El radio que escucha | Dentro de `useTema()` |

```tsx
// app/proveedores.tsx
"use client";

import { createContext, useContext, useMemo, useState } from "react";

type Tema = "claro" | "oscuro";
interface ValorTema {
  tema: Tema;
  alternar: () => void;
}

const TemaContext = createContext<ValorTema | null>(null);

export function Proveedores({ children }: { children: React.ReactNode }) {
  const [tema, setTema] = useState<Tema>("claro");
  const valor = useMemo(
    () => ({ tema, alternar: () => setTema((t) => (t === "claro" ? "oscuro" : "claro")) }),
    [tema],
  );
  return <TemaContext value={valor}>{children}</TemaContext>;
}

export function useTema() {
  const valor = useContext(TemaContext);
  if (!valor) throw new Error("useTema debe usarse dentro de Proveedores");
  return valor;
}
```

Se coloca una vez en `layout.tsx`. Las páginas siguen siendo de servidor aunque estén dentro, porque llegan como `children`:

```tsx
<body><Proveedores>{children}</Proveedores></body>
```

En React 19 se escribe `<TemaContext>`; antes era `<TemaContext.Provider>`, y las dos formas funcionan.

| Dato | Dónde ponerlo |
|---|---|
| Lo usa un solo componente | `useState` |
| Baja uno o dos niveles | Props |
| Tema, idioma, usuario | Context |
| Datos que vienen de una API | Componente de servidor o TanStack Query |
| Estado grande que cambia mucho | Zustand o Redux |

Cuando cambia el valor de un Context se redibujan todos los que lo leen. Por eso no se pone ahí el texto de un campo.

---

## 10. Atomic Design

**Atomic Design** ordena los componentes por tamaño, como en química: los átomos forman moléculas y las moléculas, organismos.

```mermaid
flowchart LR
    A["Átomos<br>Botón, Etiqueta"] --> M["Moléculas<br>Campo con etiqueta"] --> O["Organismos<br>Formulario"] --> T["Plantillas<br>Lugar de cada parte"] --> P["Páginas<br>Con datos reales"]
```

| Nivel | Qué es | En una biblioteca |
|---|---|---|
| **Átomo** | Lo más pequeño. No sabe del negocio | `Boton`, `Insignia`, `Imagen` |
| **Molécula** | Unos cuantos átomos con un propósito | `TarjetaDeLibro`, `CampoDeBusqueda` |
| **Organismo** | Una sección completa. Puede tener estado | `ListaDeLibros`, `FormularioDePrestamo` |
| **Plantilla** | Dónde va cada parte, sin datos | `PlantillaDeCatalogo` |
| **Página** | La plantilla con datos | `app/page.tsx` |

```tsx
// átomo
export function Insignia({ children }: { children: React.ReactNode }) {
  return <span className="rounded-full bg-blue-100 px-3 py-1 text-blue-800">{children}</span>;
}

// molécula: usa el átomo
export function TarjetaDeLibro({ libro }: { libro: Libro }) {
  return (
    <article>
      <h2>{libro.titulo}</h2>
      <Insignia>{libro.disponibles} disponibles</Insignia>
    </article>
  );
}

// organismo: usa la molécula
export function ListaDeLibros({ libros }: { libros: Libro[] }) {
  return <section>{libros.map((l) => <TarjetaDeLibro key={l.id} libro={l} />)}</section>;
}
```

---

## 11. Cómo decidir el nivel

1. ¿Tiene sentido solo y no contiene otros componentes propios? **Átomo.**
2. ¿Junta dos o tres átomos para una sola cosa? **Molécula.**
3. ¿Es una sección que podrías señalar en la pantalla? **Organismo.**
4. ¿Solo acomoda? **Plantilla.**

| Regla | Por qué |
|---|---|
| Un nivel solo usa los de abajo | Un átomo que importa un organismo crea un círculo |
| Los átomos no piden datos | Dejarían de servir en otra pantalla |
| Un tipo vive en un solo archivo | Si `SortOption` se declara en dos, tarde o temprano no coinciden |
| Una sola forma de exportar | Mezclar `export default` y `export` con nombre causa importaciones rotas |

Discutir media hora si algo es molécula u organismo no aporta. En proyectos chicos basta con dos carpetas: `ui`, para lo reutilizable, y otra por cada tema.

---

## 12. Microfrontends

Un **microfrontend** es una parte de la interfaz con su propio código, equipo y forma de publicarse. Es una plaza comercial: el edificio pone pasillos y luz; cada local decide qué hay adentro.

| Término | Significado |
|---|---|
| **Contenedor** (*host*, *shell*) | La aplicación que pone menú, sesión y espacio |
| **Remoto** | El microfrontend que se muestra dentro |
| **Dependencia compartida** | Se carga una sola vez para todos, como React |

Hay dos formas de unirlos:

| | Al ejecutar (Module Federation) | Al compilar (workspaces) |
|---|---|---|
| **Cómo llega el módulo** | El navegador lo descarga de otro servidor | Se compila dentro del contenedor |
| **Publicar un cambio** | Solo el módulo | Todo el contenedor |
| **Si el módulo falla** | Hay que preparar un mensaje | No aplica: o compila o no |
| **Dificultad** | Alta | Baja |
| **Conviene** | Varios equipos con calendarios distintos | Un equipo que quiere orden |

---

## 13. Cargar un módulo desde otro servidor

Con Vite y el complemento `@module-federation/vite`. El **remoto** dice qué comparte:

```js
// prestamos/vite.config.js
import { defineConfig } from 'vite';
import react from '@vitejs/plugin-react';
import { federation } from '@module-federation/vite';

export default defineConfig({
  base: 'http://localhost:5001/',
  preview: { port: 5001, cors: true },
  build: { target: 'esnext' },
  plugins: [
    react(),
    federation({
      name: 'prestamos',
      filename: 'remoteEntry.js',
      exposes: { './Modulo': './src/Modulo.jsx' },
      shared: { react: { singleton: true }, 'react-dom': { singleton: true } },
    }),
  ],
});
```

El **contenedor** dice de dónde lo toma. Repite `shared` y cambia el resto:

```js
federation({
  name: 'contenedor',
  remotes: {
    prestamos: {
      type: 'module',
      name: 'prestamos',
      entry: 'http://localhost:5001/remoteEntry.js',
    },
  },
  shared: { react: { singleton: true }, 'react-dom': { singleton: true } },
})
```

Y lo usa como cualquier componente, preparado para que no llegue:

```jsx
import { Component, lazy, Suspense } from 'react';

const Prestamos = lazy(() => import('prestamos/Modulo'));

class Protector extends Component {
  state = { fallo: false };
  static getDerivedStateFromError() {
    return { fallo: true };
  }
  render() {
    return this.state.fallo
      ? <p>Este módulo no está disponible por ahora.</p>
      : this.props.children;
  }
}

export default function App() {
  return (
    <Protector>
      <Suspense fallback={<p>Cargando...</p>}>
        <Prestamos />
      </Suspense>
    </Protector>
  );
}
```

- **`singleton`** obliga a usar un solo React. Con dos copias, los hooks fallan con *Invalid hook call*.
- **`Protector`** (*error boundary*) evita que un remoto apagado deje toda la página en blanco. Para probarlo, apaga el servidor del remoto y recarga: el menú debe seguir ahí.
- Se prueba con `npx vite build` y `npx vite preview` en cada carpeta.

---

## 14. Compartir paquetes en un monorepo

La otra forma: el módulo es un paquete local.

```yaml
# pnpm-workspace.yaml
packages:
  - apps/*
  - packages/*
```

```json
{ "name": "@biblioteca/prestamos", "version": "1.0.0", "exports": "./src/index.ts" }
```

```json
{ "dependencies": { "@biblioteca/prestamos": "workspace:*" } }
```

En el contenedor se importa como cualquier paquete: `import { ModuloPrestamos } from "@biblioteca/prestamos"`. Si el contenedor es de Next.js y el paquete está en TypeScript sin compilar, se agrega en `next.config.ts`:

```ts
const nextConfig = { transpilePackages: ["@biblioteca/prestamos"] };
```

Botones, colores y tipos van en un paquete aparte (`@biblioteca/ui`) que usan todos. Es lo que hace que varias partes parezcan una sola aplicación.

---

## 15. Errores frecuentes

| Mensaje o síntoma | Causa | Solución |
|---|---|---|
| `useState only works in Client Components` | Falta la marca | `"use client"` en la primera línea |
| `Module not found: Can't resolve './Carstore'` | El archivo se llama `carStore` | Escribir igual mayúsculas y minúsculas. Linux siempre las distingue, y Turbopack también en Windows |
| `Export X doesn't exist in target module` | Se importó con llaves algo exportado con `default` | Usar la misma forma en los dos lados |
| `hostname is not configured under images` | Imagen de un sitio no autorizado | `images.remotePatterns` |
| Texto blanco sobre tarjeta blanca | La plantilla activa el modo oscuro y la tarjeta no | Definir también el color del texto |
| `Hydration failed` | El servidor y el navegador dibujaron algo distinto | No usar `Date.now()` ni `Math.random()` al dibujar |
| Un botón dentro de un enlace | HTML no válido; confunde al teclado y al lector de pantalla | Dar estilo de botón al `<Link>` |
| Funciona con `dev` y falla con `build` | Un archivo que nadie abre tiene un error | Corregirlo o borrarlo |

---

## 16. Glosario

| Término | Significado |
|---|---|
| **App Router** | Forma actual de Next.js de organizar rutas, en la carpeta `app` |
| **Bundle** | Archivo de JavaScript que descarga el navegador |
| **Hidratación** | Cuando React toma el HTML ya dibujado y le agrega los eventos |
| **Prop** | Dato que un componente recibe de quien lo usa |
| **Renderizar** | Convertir componentes en HTML |
| **Suspense** | Muestra algo provisional mientras llega el contenido |
| **Turbopack** | Herramienta con la que Next.js 16 compila |

---

## 17. Preguntas de repaso

<details>
<summary><strong>¿Por qué no poner <code>"use client"</code> en la página completa?</strong></summary>

Porque todo su código se descargaría en el navegador, los datos se pedirían después de cargar y no se podrían usar claves. Es mejor marcar solo el buscador o el botón.

</details>

<details>
<summary><strong>¿Qué diferencia hay entre Context y Provider?</strong></summary>

Context es el canal y Provider es el componente que pone el valor en ese canal. Un componente fuera del Provider solo recibe el valor inicial.

</details>

<details>
<summary><strong>Alguien abre <code>/libros/999</code> y no existe. ¿Qué debe pasar?</strong></summary>

La página llama a `notFound()`, que muestra `not-found.tsx` y responde 404. Sin eso, el error llega como 500 y parece que el sitio se cayó.

</details>

<details>
<summary><strong>¿Una tarjeta de producto es átomo, molécula u organismo?</strong></summary>

Molécula: junta imagen, texto e insignia para mostrar un solo producto. La cuadrícula que las contiene es el organismo.

</details>

<details>
<summary><strong>Un equipo de tres personas con una sola aplicación. ¿Module Federation?</strong></summary>

No. Agrega otro servidor, otra publicación y más formas de fallar. Con carpetas por tema, o con paquetes locales, se logra el mismo orden.

</details>

---

## 18. Para profundizar

- [Aprende Next.js](https://nextjs.org/learn), curso oficial
- [Pasar a la versión 16](https://nextjs.org/docs/app/guides/upgrading/version-16)
- [React en español](https://es.react.dev/learn)
- [Atomic Design](https://atomicdesign.bradfrost.com/), libro gratuito
- [Module Federation](https://module-federation.io/)

---

[Unidad anterior](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Microservicios con NestJS](Guia%20complementaria%20-%20Microservicios%20con%20NestJS.md) · [Trabajos de la unidad](Trabajos/README.md) · [Siguiente unidad](../Unidad-4/Guia%20de%20estudio%20-%20Teoria.md) · [Volver a la materia](../README.md)
