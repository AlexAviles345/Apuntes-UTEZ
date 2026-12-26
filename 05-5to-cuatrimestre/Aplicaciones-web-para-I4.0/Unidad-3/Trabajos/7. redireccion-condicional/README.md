# Redirección condicional

Inicio de sesión que lleva a un panel si los datos son correctos.

## Objetivo

| Requisito | Estado |
|---|---|
| Pedir usuario y contraseña | Cumple |
| Ir al panel si son correctos | Cumple |
| Avisar si son incorrectos | Cumple |
| Impedir el acceso directo al panel | No cumple |

## Cómo funciona

[Login.jsx](src/Login.jsx) compara lo escrito con un usuario y una contraseña fijos. Si coinciden, `navigate('/dashboard')` cambia de página. Para probarlo usa `admin` y `1234`.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npm run dev
```

Después abre `http://localhost:5173`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La redirección funciona, pero el panel se abre sin iniciar sesión.
**Comprobado con:** ejecución en Chrome, entrando con sesión y escribiendo la dirección del panel.

### Lo que está bien

- Separa el inicio de sesión y el panel en componentes.
- Usa `useNavigate`, que cambia de ruta sin recargar.

### Errores y cómo corregirlos

> **El panel no está protegido.** [App.jsx](src/App.jsx#L15), línea 15.
> **Por qué está mal:** al escribir `/dashboard` en el navegador se abre directamente. `logeado` solo existe dentro de `Login` y nadie lo consulta.
> **Cómo mejorarlo:** guardar la sesión en `App` y decidir ahí qué mostrar.
>
> ```jsx
> const [sesion, setSesion] = useState(false)
>
> <Route path='/' element={<Login alEntrar={() => setSesion(true)} />} />
> <Route path='/dashboard' element={sesion ? <Dashboard /> : <Navigate to='/' replace />} />
> ```
>
> `Login` llama a `alEntrar()` antes de `navigate('/dashboard')`. Probado: sin sesión regresa al inicio.

> **La contraseña está en el código de la página.** [Login.jsx](src/Login.jsx#L8), línea 8.
> **Por qué está mal:** todo lo que se envía al navegador se puede leer. Sirve para practicar rutas, no para proteger algo.
> **Cómo mejorarlo:** validar en un servidor, como en [superhéroes con JWT](../../../Unidad-1/Trabajos/5.%20superheroes-con-jwt/README.md).

> **La contraseña se ve al escribirla.** [Login.jsx](src/Login.jsx#L33), línea 33.
> **Por qué está mal:** el campo es de tipo `text`.
> **Cómo mejorarlo:** usar `type="password"`.

### Mejoras opcionales

- Usar un `<form>` para que también funcione la tecla Enter.
- Quitar las importaciones que no se usan.
- La sesión se pierde al recargar. Se puede guardar en `sessionStorage`.

### Configuración modificada

Se quitaron los iconos y archivos de ejemplo de la plantilla de Vite que el trabajo no usa, junto con ESLint.

## Conceptos para repasar

- [Rutas protegidas](../../Guia%20de%20estudio%20-%20Teoria.md)
- `Navigate` y `useNavigate`
- Diferencia entre ocultar una pantalla y proteger datos

[Volver a los trabajos](../README.md)
