# Unidad 2 — De React a React Native

Cómo pasar de una página hecha con React a una app para teléfonos: componentes, estilos, navegación y temas.

## Tabla de Contenidos

1. [React en la web](#1-react-en-la-web)
2. [Datos que llegan después](#2-datos-que-llegan-después)
3. [El patrón de un CRUD](#3-el-patrón-de-un-crud)
4. [Material UI](#4-material-ui)
5. [React Native y Expo](#5-react-native-y-expo)
6. [Abrir una app en el teléfono](#6-abrir-una-app-en-el-teléfono)
7. [Componentes básicos](#7-componentes-básicos)
8. [Listas largas](#8-listas-largas)
9. [Estilos en React Native](#9-estilos-en-react-native)
10. [Acomodar con Flexbox](#10-acomodar-con-flexbox)
11. [Navegación](#11-navegación)
12. [Menú lateral y barra propia](#12-menú-lateral-y-barra-propia)
13. [Pantalla de carga e icono](#13-pantalla-de-carga-e-icono)
14. [Temas claro y oscuro](#14-temas-claro-y-oscuro)
15. [Diferencias entre el navegador y el teléfono](#15-diferencias-entre-el-navegador-y-el-teléfono)
16. [Errores frecuentes](#16-errores-frecuentes)
17. [Preguntas de repaso](#17-preguntas-de-repaso)
18. [Para profundizar](#18-para-profundizar)

---

## 1. React en la web

React divide la pantalla en **componentes**: funciones que reciben datos y devuelven lo que se ve.

```jsx
import { useState } from "react";

function Contador({ inicio }) {
  const [cuenta, setCuenta] = useState(inicio);
  return <button onClick={() => setCuenta((c) => c + 1)}>Van {cuenta}</button>;
}
```

| Concepto | En el ejemplo |
|---|---|
| Propiedad (*prop*) | `inicio`, un dato que llega desde fuera |
| Estado | `cuenta`, un dato que cambia y vuelve a dibujar la pantalla |

Los tres hooks que más se usan en esta unidad:

| Hook | Para qué | Ejemplo |
|---|---|---|
| `useState` | Guardar un dato que se muestra | El texto de un campo |
| `useRef` | Guardar un dato que no se muestra | El identificador de un `setInterval` |
| `useEffect` | Hacer algo al aparecer o al cambiar un dato | Pedir datos a una API |

La guía de [Aplicaciones web para I4.0](../../Aplicaciones-web-para-I4.0/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) explica con detalle [JSX](../../Aplicaciones-web-para-I4.0/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#3-jsx), [componentes](../../Aplicaciones-web-para-I4.0/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#5-componentes-y-props), [useState](../../Aplicaciones-web-para-I4.0/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#8-usestate), [useRef](../../Aplicaciones-web-para-I4.0/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#9-useref) y [useEffect](../../Aplicaciones-web-para-I4.0/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#10-useeffect).

### Preparar la computadora

| Programa | Para qué |
|---|---|
| [Node.js](https://nodejs.org/), versión LTS | Ejecutar React y Expo. Incluye `npm` |
| [Visual Studio Code](https://code.visualstudio.com/) | Escribir el código |
| [Git](https://git-scm.com/) | Guardar el historial del proyecto |
| MySQL Server y Workbench | La base de datos de la API |
| [IntelliJ IDEA](https://www.jetbrains.com/idea/) | La API en Java |
| Expo Go, en el teléfono | [Abrir la app](#6-abrir-una-app-en-el-teléfono) sin compilarla |

Antes de instalar, comprueba qué tienes ya. Después indica a Git quién eres:

```bash
node -v
git --version
git config --global user.name "Tu nombre"
git config --global user.email "tu_correo@ejemplo.com"
```

Extensiones útiles de Visual Studio Code: *Auto Rename Tag* cambia las dos partes de una etiqueta, *Material Icon Theme* distingue los archivos por icono y *React Native Tools* ayuda a depurar.

### Crear un proyecto con Vite

```bash
npm create vite@latest mi-proyecto -- --template react
cd mi-proyecto
npm install
npm run dev
```

La primera vez pregunta si puede instalar un paquete: se escribe `y` y <kbd>Enter</kbd>. La página se abre en `http://localhost:5173`.

**Vite** prepara y muestra el proyecto. Al guardar un cambio, actualiza solo ese archivo sin recargar la página. Al publicar, `npm run build` junta y reduce los archivos.

| Archivo o carpeta | Contenido |
|---|---|
| `index.html` | La página, con un `<div id="root">` vacío |
| `src/main.jsx` | Coloca la app dentro de ese `<div>` |
| `src/App.jsx` | El componente principal |
| `src/index.css` | Estilos de toda la página |
| `src/App.css` | Estilos del componente principal |
| `public/` | Archivos que se copian sin cambios, como el icono |
| `node_modules/` | Las librerías. No se modifica ni se sube a Git |
| `package.json` | Nombre, librerías y comandos |
| `vite.config.js` | Configuración de Vite |

Al desarrollar, `StrictMode` ejecuta los efectos dos veces para encontrar errores. Por eso una petición puede aparecer repetida. Al publicar no pasa.

**Agregar un componente propio:**

```jsx
// src/Saludo.jsx
export default function Saludo({ nombre }) {
  return <h2>¡Hola, {nombre}!</h2>;
}
```

```jsx
// src/App.jsx
import Saludo from "./Saludo";

export default function App() {
  return <Saludo nombre="Ana" />;
}
```

El nombre empieza con mayúscula. Con minúscula, React lo toma por una etiqueta de HTML.

Código completo: [primer proyecto](Trabajos/1.%20primer-proyecto-con-react/README.md) y [temporizador con `useState` y `useRef`](Trabajos/2.%20temporizador/README.md).

---

## 2. Datos que llegan después

Los datos de una API tardan. Mientras tanto la pantalla necesita mostrar algo. Se usan tres estados:

```jsx
const [productos, setProductos] = useState([]);
const [cargando, setCargando] = useState(true);
const [error, setError] = useState("");

useEffect(() => {
  const cargar = async () => {
    try {
      const respuesta = await fetch("https://fakestoreapi.com/products");
      if (!respuesta.ok) throw new Error();
      setProductos(await respuesta.json());
    } catch {
      setError("No se pudieron cargar los productos");
    } finally {
      setCargando(false);
    }
  };

  cargar();
}, []);
```

- El arreglo vacío del final indica que se ejecuta una sola vez.
- `finally` se ejecuta siempre, haya error o no.
- La función del efecto no puede ser `async`. Por eso se crea `cargar` dentro.

**Limpieza.** Un intervalo o una suscripción siguen activos aunque la pantalla se cierre. Se detienen en la función que devuelve el efecto:

```jsx
useEffect(() => {
  const id = setInterval(() => setSegundos((s) => s + 1), 1000);
  return () => clearInterval(id);
}, []);
```

---

## 3. El patrón de un CRUD

CRUD son las cuatro operaciones básicas: crear, leer, actualizar y borrar. En React conviene que un solo componente tenga la lista y que los demás le avisen.

```mermaid
flowchart TD
    H[Página: guarda la lista] -->|lista| T[Tabla]
    H -->|registro elegido| F[Formulario]
    T -->|editar o borrar| H
    F -->|guardar| H
```

| Operación | Código |
|---|---|
| Crear | `setLista([...lista, { ...dato, id: crypto.randomUUID() }])` |
| Actualizar | `setLista(lista.map((x) => (x.id === dato.id ? dato : x)))` |
| Borrar | `setLista(lista.filter((x) => x.id !== id))` |

**Tres cuidados:**

1. No usar el tamaño de la lista como identificador. Después de borrar, el número se repite. En React Native no existe `crypto.randomUUID()`; ahí se usa el paquete `expo-crypto`.
2. Al cerrar el formulario, quitar el registro elegido. Si no, «Agregar» abre el anterior.
3. Revisar los campos antes de guardar.

Un mismo formulario sirve para crear y editar: si recibe un registro, lo edita; si no, empieza vacío.

| Archivo | Qué contiene |
|---|---|
| `data/usuarios.js` | Datos de prueba |
| `components/Tabla.jsx` | Muestra la lista y avisa con `onEdit` y `onDelete` |
| `components/Formulario.jsx` | Ventana con los campos. Avisa con `onSave` |
| `pages/Inicio.jsx` | Guarda la lista y une los dos |

Código completo: [CRUD con Material UI](Trabajos/5.%20crud-con-material-ui/README.md).

---

## 4. Material UI

Material UI (MUI) es una colección de componentes con el diseño de Google. Se instala con sus dependencias de estilos:

```bash
npm install @mui/material @emotion/react @emotion/styled @mui/icons-material
```

| Componente | Uso |
|---|---|
| `Button`, `IconButton` | Botones con texto o con icono |
| `TextField` | Campo con etiqueta |
| `Dialog` | Ventana sobre la página |
| `Table`, `TableRow`, `TableCell` | Tabla |
| `Container`, `Grid` | Distribución |

**Cuadrícula.** Igual que Bootstrap, reparte el ancho en 12 partes:

```jsx
<Grid container spacing={2}>
  <Grid size={{ xs: 12, md: 6 }}>Izquierda</Grid>
  <Grid size={{ xs: 12, md: 6 }}>Derecha</Grid>
</Grid>
```

Así se escribe desde la versión 7. En la 6 ese componente se importa como `Grid2`; el `Grid` anterior usaba `<Grid item xs={12} md={6}>`.

La separación y el número de columnas también pueden cambiar con la pantalla:

```jsx
<Grid container spacing={{ xs: 2, md: 3 }} columns={{ xs: 4, sm: 8, md: 12 }}>
  <Grid size={4}>Uno</Grid>
  <Grid size={4}>Dos</Grid>
  <Grid size={4}>Tres</Grid>
</Grid>
```

| Pantalla | Columnas | Cada elemento ocupa 4 |
|---|---|---|
| `xs`, teléfono | 4 | Uno por fila |
| `sm`, tableta | 8 | Dos por fila |
| `md`, computadora | 12 | Tres por fila |

**Usar un componente ya hecho.** La documentación de MUI trae ejemplos completos, como una [barra con menú](https://mui.com/material-ui/react-app-bar/):

1. Presiona *Show code* y copia el código.
2. Pégalo en un archivo propio, por ejemplo `src/components/Barra.jsx`.
3. Impórtalo y úsalo: `<Barra />`.
4. Cambia los textos y enlaces, y quita lo que no uses.

**Páginas que ayudan a diseñar:**

| Página | Qué ofrece |
|---|---|
| [Coolors](https://coolors.co) | Combinaciones de colores |
| [unDraw](https://undraw.co) | Ilustraciones que toman el color que elijas |
| [Placehold](https://placehold.co) | Imágenes de prueba con la medida que necesites |
| [Collect UI](https://collectui.com) | Ejemplos de pantallas |
| [Sketch App Sources](https://www.sketchappsources.com) | Diseños para editar |

**Iconos.** Importa cada uno por su ruta. El paquete completo tiene miles de archivos y hace lenta la compilación:

```js
import Edit from "@mui/icons-material/Edit";
```

---

## 5. React Native y Expo

**React Native** usa React para crear apps. Las ideas son las mismas: componentes, propiedades, estado y hooks. Cambian las etiquetas, porque ya no hay HTML.

**Expo** es un conjunto de herramientas que evita instalar y configurar Android Studio o Xcode para empezar.

| | Expo | React Native CLI |
|---|---|---|
| **Para empezar** | Un comando | Instalar Android Studio o Xcode |
| **Probar** | Con Expo Go en el teléfono | Con un emulador o un teléfono conectado |
| **Cámara, GPS y avisos** | Librerías listas | Se configuran a mano |
| **Código de Android y iPhone** | No se toca, salvo que haga falta | Control total |
| **Actualizar** | Puede enviar cambios de JavaScript sin pasar por la tienda | Pasa por la tienda |

Expo conviene en casi todos los proyectos. La CLI se elige cuando se necesita modificar a fondo el código nativo.

```bash
npx create-expo-app MiApp --template blank
cd MiApp
npx expo start
```

| Archivo | Contenido |
|---|---|
| `App.js` | Primera pantalla |
| `app.json` | Nombre, icono y configuración |
| `package.json` | Librerías instaladas |
| `babel.config.js` | Complementos de compilación |
| `assets/` | Imágenes |

**Instala las librerías con `npx expo install`,** no con `npm install`. Expo elige la versión que funciona con tu proyecto:

```bash
npx expo install react-native-screens react-native-safe-area-context
```

Si al iniciar aparece un aviso de versiones, `npx expo install --fix` las corrige.

---

## 6. Abrir una app en el teléfono

**Expo Go** es una app que abre tu proyecto sin compilarlo. Se escanea el código que muestra `npx expo start`. El teléfono y la computadora deben estar en la misma red Wi-Fi.

Cada proyecto usa una versión del SDK de Expo y Expo Go solo abre la suya. Los trabajos de esta materia usan el **SDK 52** y la tienda ofrece una versión más nueva. Hay tres opciones:

| Opción | Cómo |
|---|---|
| Navegador | Presiona `w`. Es lo más rápido, aunque no todo funciona |
| Android con el SDK 52 | Instala [Expo Go para el SDK 52](https://expo.dev/go?sdkVersion=52&platform=android&device=true) |
| Actualizar el proyecto | `npx expo install expo@latest` y luego `npx expo install --fix`. Puede requerir cambios en el código |

En iPhone solo se puede instalar la versión más reciente de Expo Go, así que ahí hace falta actualizar.

**Si no abre:**

- Revisa que ambos equipos estén en la misma red. Algunas redes escolares no dejan que los equipos se comuniquen entre sí; `npx expo start --tunnel` lo evita.
- Borra la caché con `npx expo start -c`.
- `localhost` en el teléfono es el propio teléfono. Para llegar a una API de tu computadora usa su dirección de red.

---

## 7. Componentes básicos

| React Native | Parecido en HTML | Nota |
|---|---|---|
| `View` | `div` | Agrupa y acomoda |
| `Text` | `p`, `span` | Todo texto va dentro de uno |
| `Image` | `img` | Necesita ancho y alto si viene de internet |
| `TextInput` | `input` | Avisa con `onChangeText` |
| `Button` | `button` | Casi no se puede personalizar |
| `TouchableOpacity`, `Pressable` | `button` | Botón con el diseño que quieras |
| `ScrollView` | `div` con desplazamiento | Para poco contenido |
| `ActivityIndicator` | — | Círculo de carga |

```jsx
import { useState } from "react";
import { View, Text, TextInput, TouchableOpacity } from "react-native";

export default function Saludo() {
  const [nombre, setNombre] = useState("");

  return (
    <View style={{ padding: 20 }}>
      <TextInput placeholder="Tu nombre" value={nombre} onChangeText={setNombre} />
      <TouchableOpacity onPress={() => alert(`Hola, ${nombre}`)}>
        <Text>Saludar</Text>
      </TouchableOpacity>
    </View>
  );
}
```

`ScrollView` se desplaza hacia los lados con la propiedad `horizontal`:

```jsx
<ScrollView horizontal showsHorizontalScrollIndicator={false}>
  <Text>Uno</Text>
  <Text>Dos</Text>
</ScrollView>
```

Código completo: [primeras pantallas](Trabajos/6.%20primeras-pantallas/README.md) y [perfil de usuario](Trabajos/9.%20perfil-de-usuario/README.md).

**Tres diferencias importantes con HTML:**

1. El texto suelto dentro de un `View` detiene la app. Siempre va en `Text`.
2. Las etiquetas como `<strong>` o `<div>` no existen. Las negritas se ponen con un `Text` dentro de otro.
3. `onPress` recibe una función. `onPress={guardar()}` la ejecuta al dibujar; lo correcto es `onPress={guardar}` o `onPress={() => guardar(id)}`.

**Imágenes:**

```jsx
<Image source={require("./assets/logo.png")} style={{ width: 100, height: 100 }} />
<Image source={{ uri: "https://ejemplo.com/foto.jpg" }} style={{ width: 100, height: 100 }} />
```

`require` necesita la ruta escrita directamente. No acepta una variable, porque la imagen se incluye al compilar.

---

## 8. Listas largas

`ScrollView` dibuja todo su contenido de una vez. `FlatList` dibuja solo lo que está cerca de la pantalla, así que sirve para listas largas.

```jsx
<FlatList
  data={productos}
  keyExtractor={(item) => String(item.id)}
  renderItem={({ item }) => <Text>{item.nombre}</Text>}
  ListEmptyComponent={<Text>No hay productos</Text>}
  contentContainerStyle={{ padding: 20 }}
/>
```

| Propiedad | Uso |
|---|---|
| `data` | Arreglo con los datos |
| `keyExtractor` | Texto único de cada elemento |
| `renderItem` | Cómo se ve cada elemento |
| `ListHeaderComponent` | Contenido antes de la lista |
| `onEndReached` | Se ejecuta al llegar al final; sirve para cargar más |

`SectionList` es igual, pero agrupa los datos con encabezados:

```jsx
const menu = [
  { titulo: "Bebidas", data: ["Agua", "Café"] },
  { titulo: "Postres", data: ["Flan"] },
];

<SectionList
  sections={menu}
  keyExtractor={(item) => item}
  renderSectionHeader={({ section }) => <Text>{section.titulo}</Text>}
  renderItem={({ item }) => <Text>{item}</Text>}
/>
```

Los elementos de cada grupo deben llamarse `data`.

Código completo: [menú de restaurante](Trabajos/10.%20menu-de-restaurante/README.md).

**No pongas una `FlatList` dentro de un `ScrollView`.** La lista dibujaría todo y perdería su ventaja. Lo que va arriba se pone en `ListHeaderComponent`.

---

## 9. Estilos en React Native

Los estilos son objetos de JavaScript. Los nombres se escriben sin guiones y con mayúsculas intermedias.

```jsx
const styles = StyleSheet.create({
  tarjeta: {
    width: "80%",
    padding: 20,
    borderRadius: 12,
    backgroundColor: "#fff7d9",
  },
});

<View style={styles.tarjeta} />
<View style={[styles.tarjeta, { marginTop: 10 }]} />
```

| CSS | React Native |
|---|---|
| `background-color` | `backgroundColor` |
| `padding: 20px` | `padding: 20` |
| `border: 1px solid gray` | `borderWidth: 1, borderColor: "gray"` |
| `margin: 10px 20px` | `marginVertical: 10, marginHorizontal: 20` |

**Los tamaños van sin unidades.** `padding: "20px"` funciona en el navegador, pero en un teléfono se ignora. Solo se aceptan números y porcentajes como `"80%"`.

El número no son píxeles reales. Son puntos que cada teléfono multiplica según su densidad, para que un botón mida casi lo mismo en todos.

Los estilos no se heredan. Poner un color en un `View` no cambia el de sus textos; solo un `Text` dentro de otro hereda.

**Estilos compartidos.** Si varias pantallas usan los mismos, van en un archivo:

```js
// estilos.js
import { StyleSheet } from "react-native";

export const colores = { principal: "#007AFF", texto: "#222" };
export const comunes = StyleSheet.create({
  titulo: { fontSize: 24, fontWeight: "bold", color: colores.texto },
});
```

---

## 10. Acomodar con Flexbox

Todo `View` usa Flexbox. La diferencia con la web es que los elementos se acomodan **en columna**, no en fila.

| Propiedad | Qué controla |
|---|---|
| `flexDirection` | `column` (inicial) o `row` |
| `justifyContent` | Posición en la dirección principal |
| `alignItems` | Posición en la otra dirección |
| `flex: 1` | Ocupa el espacio disponible |
| `gap` | Separación entre elementos |

```jsx
<View style={{ flex: 1, justifyContent: "center", alignItems: "center" }}>
  <Text>Centrado en la pantalla</Text>
</View>

<View style={{ flexDirection: "row", gap: 10 }}>
  <View style={{ flex: 2, height: 50, backgroundColor: "tomato" }} />
  <View style={{ flex: 1, height: 50, backgroundColor: "gold" }} />
</View>
```

En el segundo ejemplo, el primer cuadro mide el doble que el otro.

Un ancho fijo más el margen puede superar la pantalla. Una tarjeta de 350 puntos con 30 de margen a cada lado ocupa 410 y se corta en un teléfono de 390. Es mejor dejar solo el margen.

---

## 11. Navegación

React Navigation maneja el paso entre pantallas. Tiene tres tipos principales, que se pueden combinar.

| Tipo | Comportamiento | Función |
|---|---|---|
| Pila | Una pantalla se abre sobre otra y se puede regresar | `createNativeStackNavigator` |
| Pestañas | Botones siempre visibles en la parte inferior | `createBottomTabNavigator` |
| Menú lateral | Se desliza desde un lado | `createDrawerNavigator` |

```bash
npm install @react-navigation/native @react-navigation/native-stack @react-navigation/bottom-tabs
npx expo install react-native-screens react-native-safe-area-context
```

```jsx
const Stack = createNativeStackNavigator();

export default function App() {
  return (
    <NavigationContainer>
      <Stack.Navigator>
        <Stack.Screen name="Inicio" component={InicioScreen} />
        <Stack.Screen name="Detalle" component={DetalleScreen} options={{ title: "Detalle del producto" }} />
      </Stack.Navigator>
    </NavigationContainer>
  );
}
```

**Enviar datos entre pantallas:**

```jsx
function InicioScreen({ navigation }) {
  return <Button title="Ver" onPress={() => navigation.navigate("Detalle", { id: 7 })} />;
}

function DetalleScreen({ route }) {
  return <Text>Producto {route.params.id}</Text>;
}
```

- El nombre en `navigate` debe ser igual al de `Stack.Screen`.
- Los parámetros deben ser datos simples: textos, números u objetos. No funciones.
- `navigation.goBack()` regresa. `navigation.replace("Inicio")` cambia la pantalla sin dejar la anterior.

**Combinar navegadores.** Una pestaña puede contener una pila. Así la barra inferior sigue visible en los detalles:

```mermaid
flowchart TD
    P[Pestañas] --> I[Inicio: una pila]
    P --> C[Perfil]
    I --> L[Lista] --> D[Detalle]
```

```jsx
const Pestanas = createBottomTabNavigator();
const iconos = { Inicio: "home-outline", Perfil: "person-outline" };

export default function App() {
  return (
    <NavigationContainer>
      <Pestanas.Navigator
        screenOptions={({ route }) => ({
          headerShown: false,
          tabBarActiveTintColor: "seagreen",
          tabBarIcon: ({ color, size }) => <Ionicons name={iconos[route.name]} size={size} color={color} />,
        })}
      >
        <Pestanas.Screen name="Inicio" component={InicioPila} />
        <Pestanas.Screen name="Perfil" component={PerfilScreen} />
      </Pestanas.Navigator>
    </NavigationContainer>
  );
}
```

`InicioPila` es un componente con el `Stack.Navigator` del primer ejemplo. Una forma de ordenar los archivos:

```text
src/
├── screens/      InicioScreen.js, DetalleScreen.js, PerfilScreen.js
└── navigation/   InicioPila.js, Pestanas.js
```

Código completo: [navegación con pestañas y pila](Trabajos/7.%20navegacion-con-pestanas-y-pila/README.md).

Con navegadores combinados pueden aparecer dos encabezados. Se oculta el de afuera con `options={{ headerShown: false }}`.

Solo debe haber un `NavigationContainer` en toda la app.

---

## 12. Menú lateral y barra propia

El menú lateral necesita además las librerías de gestos y animaciones:

```bash
npm install @react-navigation/drawer
npx expo install react-native-gesture-handler react-native-reanimated
```

Expo activa solo el complemento de Reanimated. Los ejemplos que lo agregan en `babel.config.js` siguen funcionando, pero ya no hace falta.

Cada opción puede tener su icono:

```jsx
<Drawer.Screen
  name="Inicio"
  component={InicioScreen}
  options={{ drawerIcon: ({ color, size }) => <Ionicons name="home-outline" size={size} color={color} /> }}
/>
```

`Ionicons` viene de `@expo/vector-icons`, incluido en Expo. En [icons.expo.fyi](https://icons.expo.fyi/) se busca el nombre de cada icono.

El menú conviene cuando hay más de cinco opciones. Con menos, son mejores las pestañas.

**Cambiar su aspecto** con `screenOptions`:

```jsx
<Drawer.Navigator
  screenOptions={{
    drawerStyle: { width: 260, backgroundColor: "#f4f4f4" },
    drawerActiveTintColor: "#ffffff",
    drawerActiveBackgroundColor: "seagreen",
    drawerLabelStyle: { fontSize: 16 },
    headerStyle: { backgroundColor: "seagreen" },
    headerTintColor: "#ffffff",
  }}
>
```

**Barra superior propia.** La opción `header` recibe un componente. Desde ahí se abre el menú o se regresa:

```jsx
import { DrawerActions } from "@react-navigation/native";

const alTocar = () =>
  esInicio ? navigation.dispatch(DrawerActions.openDrawer()) : navigation.goBack();
```

Código completo: [menú lateral](Trabajos/8.%20menu-lateral/README.md) y [menú lateral con pila](Trabajos/12.%20menu-lateral-con-pila/README.md).

---

## 13. Pantalla de carga e icono

La pantalla de carga (*splash screen*) aparece mientras la app se prepara. Se configura en `app.json`:

```json
{
  "expo": {
    "name": "Mi tienda",
    "slug": "mi-tienda",
    "icon": "./assets/icono.png",
    "splash": {
      "image": "./assets/carga.png",
      "resizeMode": "contain",
      "backgroundColor": "#f7c50a"
    }
  }
}
```

| Imagen | Recomendación |
|---|---|
| Icono | PNG cuadrado de 1024 × 1024 |
| Pantalla de carga | PNG con fondo transparente |

Desde el SDK 52, Expo recomienda configurarla con el complemento `expo-splash-screen`. La clave `splash` sigue funcionando en ese SDK.

`slug` identifica al proyecto en Expo. Cada proyecto debe tener uno distinto. Si una imagen no cambia, borra la caché con `npx expo start -c`.

Código completo: [pantalla de carga](Trabajos/11.%20pantalla-de-carga/README.md).

---

## 14. Temas claro y oscuro

Un **contexto** comparte un dato con toda la app sin pasarlo pantalla por pantalla. Para los temas se necesitan tres partes:

```jsx
import { createContext, useContext, useState } from "react";
import { useColorScheme } from "react-native";

const claro = { nombre: "claro", fondo: "#ffffff", texto: "#000000" };
const oscuro = { nombre: "oscuro", fondo: "#121212", texto: "#ffffff" };

const TemaContext = createContext(null);

export function TemaProvider({ children }) {
  const sistema = useColorScheme();
  const [elegido, setElegido] = useState(null);
  const nombre = elegido ?? sistema ?? "light";
  const tema = nombre === "dark" ? oscuro : claro;

  const cambiarTema = () => setElegido(nombre === "dark" ? "light" : "dark");

  return <TemaContext.Provider value={{ tema, cambiarTema }}>{children}</TemaContext.Provider>;
}

export const useTema = () => useContext(TemaContext);
```

Sigue el tema del teléfono hasta que la persona elige otro.

Cada pantalla toma los colores del tema:

```jsx
const { tema, cambiarTema } = useTema();
<View style={{ flex: 1, backgroundColor: tema.fondo }} />
```

Para detectar el tema del teléfono, `app.json` debe tener `"userInterfaceStyle": "automatic"`. Con `"light"` la app siempre usa el claro.

Código completo: [tema claro y oscuro](Trabajos/13.%20tema-claro-y-oscuro/README.md).

---

## 15. Diferencias entre el navegador y el teléfono

Probar con `w` es cómodo, pero no garantiza que la app funcione en un teléfono.

| Situación | Navegador | Teléfono |
|---|---|---|
| Tamaños con `"20px"` | Funcionan | Se ignoran |
| Texto fuera de `Text` | Se ve | Detiene la app |
| Etiquetas de HTML | Se ven | Detienen la app |
| `Alert.alert` | No hace nada | Muestra el aviso |
| `SafeAreaView` de React Native | Sin efecto | Solo funciona en iPhone |

Para el espacio de la cámara y la barra de estado usa `SafeAreaView` de `react-native-safe-area-context`, que funciona en los dos sistemas.

`Platform.OS` indica dónde se ejecuta: `"web"`, `"android"` o `"ios"`.

---

## 16. Errores frecuentes

| Mensaje | Causa | Solución |
|---|---|---|
| `Text strings must be rendered within a <Text> component` | Hay texto suelto | Ponerlo en `Text` |
| `View config not found for name div` | Se usó una etiqueta de HTML | Cambiarla por `View` o `Text` |
| `... is not a function` al tocar un botón | `onPress` recibió otra cosa | Pasar una función |
| `VirtualizedLists should never be nested` | Una `FlatList` está dentro de un `ScrollView` | Quitar el `ScrollView` |
| `The action 'NAVIGATE' ... was not handled` | La pantalla no existe | Revisar el nombre en `Stack.Screen` |
| `Couldn't find a navigation object` | Falta `NavigationContainer` | Envolver la app con uno |
| `Each child in a list should have a unique "key"` | Las claves faltan o se repiten | Usar un identificador único |
| `Project is incompatible with this version of Expo Go` | El SDK es distinto | Ver [abrir una app en el teléfono](#6-abrir-una-app-en-el-teléfono) |

---

## 17. Preguntas de repaso

<details>
<summary>¿Cuándo se usa `useRef` en lugar de `useState`?</summary>

Cuando el dato no se muestra. Cambiar una referencia no vuelve a dibujar la pantalla.

</details>

<details>
<summary>¿Por qué no se debe usar `lista.length + 1` como identificador?</summary>

Porque después de borrar un elemento el número se repite y dos registros quedan con el mismo.

</details>

<details>
<summary>¿Qué pasa en un teléfono con `padding: "20px"`?</summary>

Se ignora. Debe ser un número: `padding: 20`.

</details>

<details>
<summary>¿En qué dirección acomoda los elementos un `View`?</summary>

En columna. Para una fila se usa `flexDirection: "row"`.

</details>

<details>
<summary>¿Cuándo conviene `FlatList` y cuándo `ScrollView`?</summary>

`FlatList` para listas largas, porque dibuja solo lo visible. `ScrollView` para poco contenido.

</details>

<details>
<summary>¿Cómo se envía un dato a otra pantalla?</summary>

Con `navigation.navigate("Detalle", { id: 7 })`. Se recibe en `route.params`.

</details>

<details>
<summary>¿Por qué `require(imagen)` no funciona con una variable?</summary>

Porque las imágenes se incluyen al compilar y en ese momento la variable no tiene valor.

</details>

<details>
<summary>¿Para qué sirve un contexto?</summary>

Para compartir un dato, como el tema o la sesión, sin pasarlo por cada componente.

</details>

---

## 18. Para profundizar

- [Documentación de React Native](https://reactnative.dev/docs/getting-started)
- [Documentación de Expo](https://docs.expo.dev/)
- [React Navigation](https://reactnavigation.org/docs/getting-started)
- [Material UI](https://mui.com/material-ui/getting-started/)
- [Flexbox Froggy, un juego para practicar](https://flexboxfroggy.com/#es)
- [Hooks de React con ejemplos](../../Aplicaciones-web-para-I4.0/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md)

[Volver a la materia](../README.md)
