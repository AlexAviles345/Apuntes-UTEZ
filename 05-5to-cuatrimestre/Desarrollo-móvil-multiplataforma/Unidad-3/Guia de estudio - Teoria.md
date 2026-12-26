# Unidad 3 — Apps conectadas a servicios y al teléfono

Cómo hacer una app con sesiones, datos de internet y funciones del teléfono: cámara, archivos y base de datos.

## Tabla de Contenidos

1. [Formularios y teclado](#1-formularios-y-teclado)
2. [Eventos táctiles](#2-eventos-táctiles)
3. [Compartir datos con un contexto](#3-compartir-datos-con-un-contexto)
4. [Pantallas según el rol](#4-pantallas-según-el-rol)
5. [Validar formularios](#5-validar-formularios)
6. [Consumir una API con Axios](#6-consumir-una-api-con-axios)
7. [Variables de entorno](#7-variables-de-entorno)
8. [Sesiones y tokens](#8-sesiones-y-tokens)
9. [Guardar datos en el teléfono](#9-guardar-datos-en-el-teléfono)
10. [Códigos QR](#10-códigos-qr)
11. [Generar un PDF](#11-generar-un-pdf)
12. [Descargar un proyecto de GitHub](#12-descargar-un-proyecto-de-github)
13. [Diferencias entre el navegador y el teléfono](#13-diferencias-entre-el-navegador-y-el-teléfono)
14. [Errores frecuentes](#14-errores-frecuentes)
15. [Preguntas de repaso](#15-preguntas-de-repaso)
16. [Para profundizar](#16-para-profundizar)

---

## 1. Formularios y teclado

`keyboardType` elige el teclado que se abre en cada campo. Ayuda a escribir más rápido y con menos errores.

| Valor | Teclado |
|---|---|
| `default` | Normal |
| `email-address` | Con `@` y punto |
| `numeric` | Números |
| `number-pad` | Solo números, sin punto decimal |
| `decimal-pad` | Números con punto decimal |
| `phone-pad` | Para teléfonos |
| `visible-password` | Sin sugerencias. Solo en Android |

Otras propiedades útiles de `TextInput`:

| Propiedad | Uso |
|---|---|
| `secureTextEntry` | Oculta lo escrito; para contraseñas |
| `autoCapitalize="none"` | No pone la primera letra en mayúscula; para correos y usuarios |
| `multiline` | Varias líneas |
| `maxLength` | Límite de letras |

El teclado solo es una ayuda. Quien use la app puede pegar cualquier texto, así que siempre hay que revisar el dato.

`onChangeText` siempre entrega texto. Para calcular hay que convertirlo: `Number(precio)`.

Si el teclado tapa los campos, `KeyboardAvoidingView` mueve el contenido.

---

## 2. Eventos táctiles

| Evento | Cuándo ocurre | Ejemplo |
|---|---|---|
| `onPress` | Al tocar y soltar | Abrir una pantalla |
| `onLongPress` | Al mantener el dedo medio segundo | Mostrar más opciones |
| `onPressIn` | En cuanto se toca | Cambiar el color del botón |
| `onPressOut` | Al levantar el dedo | Regresar al color original |

```jsx
<Pressable
  onPress={abrir}
  onLongPress={mostrarOpciones}
  style={({ pressed }) => ({ padding: 12, opacity: pressed ? 0.5 : 1 })}
>
  <Text>Producto</Text>
</Pressable>
```

`Pressable` es el componente más flexible: permite cambiar el estilo mientras se presiona. `TouchableOpacity` ya trae el efecto de transparencia.

Un botón necesita al menos 44 puntos de alto para tocarlo con comodidad. `hitSlop={10}` agranda la zona sensible sin cambiar su tamaño.

---

## 3. Compartir datos con un contexto

Un contexto guarda datos que muchas pantallas necesitan: la sesión, el tema o el carrito.

```jsx
import { createContext, useContext, useState } from "react";

const CarritoContext = createContext(null);

export function CarritoProvider({ children }) {
  const [productos, setProductos] = useState([]);

  const agregar = (producto) =>
    setProductos((actuales) =>
      actuales.some((p) => p.id === producto.id) ? actuales : [...actuales, producto]
    );
  const quitar = (id) => setProductos((actuales) => actuales.filter((p) => p.id !== id));
  const total = productos.reduce((suma, p) => suma + p.price, 0);

  return (
    <CarritoContext.Provider value={{ productos, agregar, quitar, total }}>
      {children}
    </CarritoContext.Provider>
  );
}

export const useCarrito = () => useContext(CarritoContext);
```

- El proveedor envuelve la app **una sola vez**. Si se repite, cada copia tiene sus propios datos.
- Conviene compartir funciones con nombre, como `agregar`, y no `setProductos`. Así las reglas están en un solo lugar.
- Los datos se pierden al cerrar la app. Para conservarlos se usa el [almacenamiento del teléfono](#9-guardar-datos-en-el-teléfono).

Se explica también en [useContext](../../Aplicaciones-web-para-I4.0/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#11-usecontext).

---

## 4. Pantallas según el rol

La sesión se guarda en un contexto. El navegador revisa quién entró y registra solo sus pantallas.

```mermaid
flowchart TD
    A{¿Hay sesión?} -->|No| L[Inicio de sesión]
    A -->|Administrador| B[Pantallas de administrador]
    A -->|Cliente| C[Pantallas de cliente]
```

```jsx
function Pantallas() {
  const { usuario } = useSesion();

  return (
    <Stack.Navigator screenOptions={{ headerShown: false }}>
      {!usuario && <Stack.Screen name="Entrar" component={EntrarScreen} />}
      {usuario?.rol === "admin" && <Stack.Screen name="Admin" component={AdminTabs} />}
      {usuario?.rol === "cliente" && <Stack.Screen name="Cliente" component={ClienteTabs} />}
    </Stack.Navigator>
  );
}
```

Al cambiar `usuario`, la pantalla cambia sola. No hace falta llamar a `navigate`.

`AdminTabs` y `ClienteTabs` son navegadores distintos. Pueden ser pestañas o menús laterales, y compartir pantallas como el perfil.

Código completo: [pantallas por rol](Trabajos/1.%20pantallas-por-rol/README.md), en las dos versiones.

**Qué protege y qué no.** Ocultar una pantalla ayuda a la persona que usa la app, pero no protege los datos. Todo lo que está en la app se puede leer al descargarla, incluidas las contraseñas escritas en el código. Quien decide si alguien tiene permiso es el **servidor**, en cada petición.

---

## 5. Validar formularios

**React Hook Form** guarda los campos y **Yup** define las reglas.

```bash
npm install react-hook-form @hookform/resolvers yup
```

```jsx
import { View, Text, TextInput, Button } from "react-native";
import { useForm, Controller } from "react-hook-form";
import { yupResolver } from "@hookform/resolvers/yup";
import * as Yup from "yup";

const reglas = Yup.object({
  correo: Yup.string().required("El correo es obligatorio").email("Escribe un correo válido"),
  clave: Yup.string().required("La contraseña es obligatoria").min(6, "Usa al menos 6 caracteres"),
  confirmar: Yup.string()
    .required("Confirma la contraseña")
    .oneOf([Yup.ref("clave")], "Las contraseñas no coinciden"),
});

function Campo({ control, name, ...props }) {
  return (
    <Controller
      control={control}
      name={name}
      render={({ field: { onChange, onBlur, value }, fieldState: { error } }) => (
        <View>
          <TextInput value={value} onChangeText={onChange} onBlur={onBlur} {...props} />
          {error && <Text style={{ color: "red" }}>{error.message}</Text>}
        </View>
      )}
    />
  );
}

export default function Registro() {
  const { control, handleSubmit } = useForm({
    resolver: yupResolver(reglas),
    defaultValues: { correo: "", clave: "", confirmar: "" },
  });

  const guardar = (datos) => console.log(datos.correo);

  return (
    <View style={{ padding: 20 }}>
      <Campo control={control} name="correo" placeholder="Correo" keyboardType="email-address" autoCapitalize="none" />
      <Campo control={control} name="clave" placeholder="Contraseña" secureTextEntry />
      <Campo control={control} name="confirmar" placeholder="Confirmar" secureTextEntry />
      <Button title="Registrar" onPress={handleSubmit(guardar)} />
    </View>
  );
}
```

| Regla de Yup | Revisa |
|---|---|
| `required()` | Que no esté vacío |
| `email()` | Que tenga forma de correo |
| `min(6)`, `max(20)` | El largo del texto o el valor del número |
| `oneOf([Yup.ref("clave")])` | Que sea igual a otro campo |
| `matches(/regex/)` | Que cumpla un patrón |

**Casilla obligatoria.** React Native no incluye una casilla, pero se puede hacer con `Pressable`. La regla es:

```js
terminos: Yup.boolean().oneOf([true], "Acepta los términos para continuar"),
```

```jsx
<Controller
  control={control}
  name="terminos"
  render={({ field: { onChange, value }, fieldState: { error } }) => (
    <View>
      <Pressable role="checkbox" aria-checked={value} onPress={() => onChange(!value)}>
        <Text>{value ? "☑" : "☐"} Acepto los términos</Text>
      </Pressable>
      {error && <Text style={{ color: "red" }}>{error.message}</Text>}
    </View>
  )}
/>
```

Su valor inicial, `terminos: false`, va en `defaultValues`. `role` y `aria-checked` permiten que un lector de pantalla diga si está marcada.

**Revisar mientras se escribe.** Con `mode: "onChange"` los mensajes aparecen al momento, y `isValid` indica si ya se puede enviar:

```jsx
const { control, handleSubmit, formState: { isValid } } = useForm({ mode: "onChange", resolver: yupResolver(reglas), defaultValues });

<Button title="Registrar" disabled={!isValid} onPress={handleSubmit(guardar)} />
```

- `Controller` conecta un campo de React Native con el formulario.
- `handleSubmit` llama a `guardar` solo si todo es correcto.
- El servidor debe repetir la validación, porque alguien puede enviar datos sin usar la app.

---

## 6. Consumir una API con Axios

Conviene crear una sola conexión y usarla en todas las pantallas:

```js
// api.js
import axios from "axios";
import { API_URL } from "@env";

export default axios.create({ baseURL: API_URL, timeout: 10000 });
```

```jsx
const [productos, setProductos] = useState([]);
const [cargando, setCargando] = useState(true);
const [error, setError] = useState("");

useEffect(() => {
  api.get("/products")
    .then((respuesta) => setProductos(respuesta.data))
    .catch(() => setError("No se pudieron cargar los productos"))
    .finally(() => setCargando(false));
}, []);
```

| Necesidad | Código |
|---|---|
| Consultar | `api.get("/products")` |
| Agregar parámetros | `api.get("/comments", { params: { postId: 3 } })` |
| Crear | `api.post("/products", producto)` |
| Actualizar | `api.put("/products/3", producto)` |
| Borrar | `api.delete("/products/3")` |

- Los datos están en `respuesta.data`.
- A diferencia de `fetch`, Axios trata los códigos 404 y 500 como errores.
- Si se escribe la dirección completa, Axios ignora `baseURL`.

Código completo: [consumo de una API](Trabajos/3.%20consumo-de-una-api/README.md), con lista, imágenes e indicador de carga.

**Varias peticiones.** Si no dependen una de otra, se hacen al mismo tiempo:

```js
const respuestas = await Promise.all([api.get("/a"), api.get("/b")]);
```

**Cargar por partes.** Para listas largas, la API entrega páginas. Se pide la siguiente con `onEndReached` de `FlatList`.

La forma de las rutas y los códigos de respuesta se explica en [REST](../../Aplicaciones-web-para-I4.0/Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#6-rest).

---

## 7. Variables de entorno

La dirección de la API cambia entre la computadora de cada persona y el servidor final. Por eso se guarda en un archivo `.env`:

```env
API_URL=https://pokeapi.co/api/v2
```

Con `react-native-dotenv` se activa en `babel.config.js` y se importa desde `@env`:

```js
plugins: ["module:react-native-dotenv"],
```

Expo tiene su propia forma y no necesita librerías. El nombre debe empezar con `EXPO_PUBLIC_`:

```js
const url = process.env.EXPO_PUBLIC_API_URL;
```

**Tres cuidados:**

1. `.env` va en `.gitignore`. Se comparte un `.env.example` sin datos reales.
2. Después de cambiarlo, reinicia con `npx expo start -c`.
3. **No es un lugar seguro.** Estos valores quedan dentro de la app y se pueden leer. Las claves secretas se guardan en el servidor.

---

## 8. Sesiones y tokens

Al iniciar sesión, el servidor entrega un **token**: un texto que identifica a la persona. La app lo envía en cada petición.

```mermaid
sequenceDiagram
    participant A as App
    participant S as Servidor
    A->>S: Usuario y contraseña
    S-->>A: Token
    A->>A: Guarda el token
    A->>S: Petición con Authorization: Bearer token
    S-->>A: Datos
```

Un **interceptor** de Axios lo agrega sin repetir código:

```js
api.interceptors.request.use(async (config) => {
  const token = await leerToken();
  if (token) config.headers.Authorization = `Bearer ${token}`;
  return config;
});
```

Las funciones para guardarlo, con `expo-secure-store`:

```js
import * as SecureStore from "expo-secure-store";

const CLAVE = "token";

export const guardarToken = (token) => SecureStore.setItemAsync(CLAVE, token);
export const leerToken = () => SecureStore.getItemAsync(CLAVE);
export const borrarToken = () => SecureStore.deleteItemAsync(CLAVE);
```

Entrar y salir quedan así:

```js
export async function entrar(usuario, contrasena) {
  const { data } = await api.post("/login", { usuario, contrasena });
  await guardarToken(data.token);
}

export const salir = () => borrarToken();
```

Los ejemplos que guardan el token con AsyncStorage funcionan igual, pero ahí queda sin cifrar.

- Al cerrar sesión se borra el token.
- Si el servidor responde 401, el token ya no sirve y hay que volver a entrar.
- Nunca se muestra en la consola ni se guarda la contraseña.

El contenido de un token se explica en [JSON Web Tokens](../../Aplicaciones-web-para-I4.0/Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#13-json-web-tokens).

---

## 9. Guardar datos en el teléfono

| Herramienta | Guarda | Úsala para |
|---|---|---|
| AsyncStorage | Textos con un nombre, sin cifrar | Tema, idioma o carrito |
| SecureStore | Textos cortos, cifrados | Tokens |
| SQLite | Tablas | Muchos datos que se buscan u ordenan |

**AsyncStorage** solo guarda texto. Los objetos se convierten a JSON:

```js
import AsyncStorage from "@react-native-async-storage/async-storage";

await AsyncStorage.setItem("carrito", JSON.stringify(carrito));
const guardado = JSON.parse((await AsyncStorage.getItem("carrito")) ?? "[]");
await AsyncStorage.removeItem("carrito");
```

**SQLite** es una base de datos dentro de un archivo del teléfono. No necesita servidor ni internet:

```js
import * as SQLite from "expo-sqlite";

const db = await SQLite.openDatabaseAsync("tareas.db");

await db.execAsync(`
  CREATE TABLE IF NOT EXISTS tareas (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    titulo TEXT NOT NULL
  );
`);

await db.runAsync("INSERT INTO tareas (titulo) VALUES (?)", [titulo]);
const tareas = await db.getAllAsync("SELECT * FROM tareas ORDER BY id DESC");
```

Actualizar y borrar:

```js
await db.runAsync("UPDATE tareas SET titulo = ? WHERE id = ?", [titulo, id]);
await db.runAsync("DELETE FROM tareas WHERE id = ?", [id]);
```

| Función | Para qué |
|---|---|
| `execAsync` | Crear tablas. No acepta parámetros |
| `runAsync` | `INSERT`, `UPDATE` y `DELETE` |
| `getAllAsync` | Todas las filas |
| `getFirstAsync` | Solo la primera |

Los datos siempre van con `?`. Si se unen al texto de la consulta, alguien puede escribir SQL en un campo y cambiar lo que hace. Se llama **inyección SQL**.

Los ejemplos antiguos usan `openDatabase()` con `transaction()`. Las versiones actuales usan `openDatabaseAsync` y `await`.

Estos datos están solo en ese teléfono. Se borran al desinstalar la app.

Código completo: [tareas con SQLite](Trabajos/11.%20tareas-con-sqlite/README.md).

---

## 10. Códigos QR

Un código QR guarda texto: una dirección, un número o una clave.

**Crear uno** con `react-native-qrcode-svg`, que necesita también `react-native-svg`:

```jsx
<QRCode value="https://ejemplo.com" size={200} />
```

**Leerlo** con `expo-camera`:

```jsx
import { useState } from "react";
import { Text, Button, View } from "react-native";
import { CameraView, useCameraPermissions } from "expo-camera";

export default function Lector() {
  const [permiso, pedirPermiso] = useCameraPermissions();
  const [texto, setTexto] = useState(null);

  if (!permiso) return null;
  if (!permiso.granted) return <Button title="Permitir cámara" onPress={pedirPermiso} />;

  return (
    <View style={{ flex: 1 }}>
      <CameraView
        style={{ flex: 1 }}
        barcodeScannerSettings={{ barcodeTypes: ["qr"] }}
        onBarcodeScanned={texto ? undefined : ({ data }) => setTexto(data)}
      />
      {texto && <Text>{texto}</Text>}
      {texto && <Button title="Leer otro" onPress={() => setTexto(null)} />}
    </View>
  );
}
```

**Otros códigos y la cámara frontal:**

```jsx
const [lado, setLado] = useState("back");

<CameraView
  facing={lado}
  barcodeScannerSettings={{ barcodeTypes: ["qr", "ean13", "code128"] }}
/>
<Button title="Cambiar cámara" onPress={() => setLado(lado === "back" ? "front" : "back")} />
```

`ean13` es el código de barras de los productos. `code128` se usa en paquetería. Con `({ type, data })` se sabe cuál se leyó.

La cámara avisa muchas veces por segundo. Por eso se deja de escuchar después de la primera lectura y se reinicia con «Leer otro».

**Permisos.** La cámara, la ubicación y las fotos requieren autorización. Pídela cuando se va a usar y explica para qué. Si la persona la niega, el resto de la app debe seguir funcionando.

**Seguridad.** Muestra la dirección antes de abrirla. Un QR puede llevar a una página falsa.

Código completo: [códigos QR](Trabajos/12.%20codigos-qr/README.md), con generador y lector.

---

## 11. Generar un PDF

| Dónde | Librería | Cómo se escribe |
|---|---|---|
| Página web | `@react-pdf/renderer` | Componentes `Document`, `Page`, `View` y `Text` |
| Teléfono | `expo-print` | HTML dentro de un texto |

En el teléfono se crea el archivo y después se comparte:

```js
import { printToFileAsync } from "expo-print";
import { shareAsync } from "expo-sharing";

const { uri } = await printToFileAsync({ html: "<h1>Recibo</h1><p>Total: $120</p>" });
await shareAsync(uri, { mimeType: "application/pdf" });
```

En la web, el documento es un componente:

```jsx
import { Document, Page, Text, StyleSheet, PDFDownloadLink } from "@react-pdf/renderer";

const estilos = StyleSheet.create({
  pagina: { padding: 40 },
  titulo: { fontSize: 24, marginBottom: 12 },
});

function Recibo({ total }) {
  return (
    <Document title="Recibo">
      <Page size="LETTER" style={estilos.pagina}>
        <Text style={estilos.titulo}>Recibo</Text>
        <Text>Total: ${total}</Text>
      </Page>
    </Document>
  );
}

export default function App() {
  return (
    <PDFDownloadLink document={<Recibo total={120} />} fileName="recibo.pdf">
      Descargar
    </PDFDownloadLink>
  );
}
```

Estas etiquetas son propias de la librería: dentro de `Document` no funcionan `<p>` ni `<div>`. `PDFViewer` muestra el PDF en la página.

Código completo: [generar PDF](Trabajos/10.%20generar-pdf/README.md), en web y en teléfono.

Si el HTML incluye datos escritos por alguien, hay que cambiar los signos `<` y `>` por `&lt;` y `&gt;`. Así no se interpretan como etiquetas.

---

## 12. Descargar un proyecto de GitHub

```bash
git clone https://github.com/usuario/proyecto.git
cd proyecto
npm install
npx expo start
```

`npm install` descarga las librerías, que no se suben al repositorio. Si hay un `.env.example`, se copia como `.env` y se completa.

**Repositorios privados.** GitHub no acepta la contraseña de la cuenta en la terminal. Se puede iniciar sesión en el navegador, usar una llave SSH o crear un **token de acceso personal**.

**Crear un token en GitHub:**

1. Abre tu foto, *Settings*, *Developer settings*, *Personal access tokens*, *Fine-grained tokens*.
2. Presiona *Generate new token*. Escribe un nombre y una fecha de vencimiento.
3. En *Repository access* elige solo el repositorio que necesitas.
4. En *Permissions* agrega *Contents* con *Read-only*. Para subir cambios hace falta *Read and write*.
5. Copia el token. No se vuelve a mostrar.

Al ejecutar `git clone`, la terminal pide el usuario y la contraseña: en la contraseña se pega el token. Git para Windows lo recuerda de forma segura.

Un token funciona como una contraseña:

- Dale solo los permisos necesarios y una fecha de vencimiento.
- No lo escribas en la dirección del repositorio. Queda guardado en el historial de la terminal y en la configuración de Git.
- No lo subas a un repositorio. Si pasa, elimínalo en GitHub y crea otro.

---

## 13. Diferencias entre el navegador y el teléfono

| Función | En el navegador |
|---|---|
| `Alert.alert` | No hace nada. Se usa `window.confirm` o una ventana propia |
| `expo-sqlite` del SDK 52 | No funciona |
| `expo-secure-store` | No funciona |
| `expo-print` | Imprime la página actual, no el HTML |
| Cámara | Necesita HTTPS o `localhost` |
| Peticiones | Dependen de CORS; en el teléfono no |

Una función que sirve en los dos:

```js
import { Alert, Platform } from "react-native";

export function confirmar(mensaje, alAceptar) {
  if (Platform.OS === "web") {
    if (window.confirm(mensaje)) alAceptar();
    return;
  }

  Alert.alert("Confirmar", mensaje, [
    { text: "Cancelar", style: "cancel" },
    { text: "Aceptar", onPress: alAceptar },
  ]);
}
```

---

## 14. Errores frecuentes

| Lo que pasa | Causa | Solución |
|---|---|---|
| `Network Error` en el teléfono con una API local | `localhost` es el propio teléfono | Usar la dirección de red de la computadora |
| Los cambios de `.env` no se notan | La caché guarda los valores anteriores | `npx expo start -c` |
| `useSesion` devuelve `null` | Falta el proveedor | Envolver la app con él |
| La sesión no cambia al entrar | El proveedor está repetido | Dejar solo uno |
| El lector solo lee una vez | No se reinició el estado | Volver a `null` después de leer |
| `JSON Parse error` al leer AsyncStorage | Se guardó un objeto sin convertir | `JSON.stringify` al guardar |
| `ERESOLVE` al instalar | Dos librerías piden versiones distintas | Quitar la que no se usa o elegir una versión compatible |
| `variable is not defined` | Se copió código de otra pantalla sin su estado | Crear el estado o quitar la línea |

---

## 15. Preguntas de repaso

<details>
<summary>¿Por qué ocultar una pantalla no protege los datos?</summary>

Porque el código de la app se puede leer. El permiso debe revisarlo el servidor en cada petición.

</details>

<details>
<summary>¿Dónde se guarda un token y por qué no en AsyncStorage?</summary>

En SecureStore, porque lo cifra. AsyncStorage guarda el texto tal cual.

</details>

<details>
<summary>¿Qué hace un interceptor de Axios?</summary>

Modifica cada petición antes de enviarla. Se usa para agregar el token.

</details>

<details>
<summary>¿Por qué se usa `?` en las consultas de SQLite?</summary>

Para que el dato nunca se interprete como parte de la consulta. Evita la inyección SQL.

</details>

<details>
<summary>¿Para qué sirve `keyboardType` y qué no hace?</summary>

Elige el teclado. No valida lo que se escribe.

</details>

<details>
<summary>¿Qué ventaja tiene `Promise.all`?</summary>

Hace varias peticiones a la vez en lugar de esperar una por una.

</details>

<details>
<summary>¿Qué valores no deben ir en el `.env` de una app?</summary>

Claves secretas, porque quedan dentro de la app y se pueden leer.

</details>

<details>
<summary>¿Qué pasa si hay dos `AuthProvider`?</summary>

Cada uno tiene su propia sesión. Un cambio en uno no se ve en el otro.

</details>

---

## 16. Para profundizar

- [React Hook Form](https://react-hook-form.com/)
- [Yup](https://github.com/jquense/yup)
- [Axios](https://axios-http.com/es/docs/intro)
- [Guardar datos con Expo](https://docs.expo.dev/develop/user-interface/store-data/)
- [Cámara de Expo](https://docs.expo.dev/versions/latest/sdk/camera/)
- [Autenticación en React Navigation](https://reactnavigation.org/docs/auth-flow/)
- [Spring Boot para crear tus propias APIs](../../Aplicaciones-web-para-I4.0/Unidad-1/Guia%20de%20estudio%20-%20Teoria.md)
- [Spring Boot paso a paso](../../../04-4to-cuatrimestre/Aplicaciones-web-orientadas-a-servicios/README.md)

[Volver a la materia](../README.md)
