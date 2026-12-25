# Investigación de Firebase

Dos investigaciones sobre servicios de Firebase: Authentication, para manejar cuentas, y Realtime Database, para guardar y sincronizar datos.

## Objetivo

Objetivo inferido del contenido.

| Requisito | Estado |
|---|---|
| Explicar qué es Firebase y sus servicios | Cumple |
| Tipos de autenticación, sesiones e integración en Android | Cumple |
| Costos y ejemplos reales de Authentication | Cumple parcialmente: las cifras son de otro servicio |
| Estructura, lectura, escritura y reglas de Realtime Database | Cumple parcialmente: un paso de configuración es inseguro |
| Comparación con Firestore | Cumple parcialmente: un dato es falso |

## Contenido

### Qué es Firebase

Es una plataforma de Google con servicios listos para aplicaciones: base de datos, cuentas, archivos, páginas web, notificaciones y reportes de fallas. Evita montar un servidor propio.

### Authentication

| Método | Cómo funciona |
|---|---|
| Correo y contraseña | Firebase crea la cuenta y envía el correo para recuperarla |
| Proveedores | Entrar con Google, Facebook, GitHub y otros |
| Teléfono | Envía un código por SMS |
| Anónimo | Crea una cuenta temporal, que después se puede convertir en una normal |
| Personalizado | Conecta un sistema de cuentas que ya existe |

**Sesiones.** Al entrar, Firebase entrega dos datos: un **token de identidad**, que dura una hora, y uno **de actualización**, que sirve para pedir otro. Por eso la sesión sigue abierta días después. Se cierra si se borra o deshabilita la cuenta, o si cambian el correo o la contraseña.

| A favor | En contra |
|---|---|
| Se integra en pocas líneas | Se depende de un proveedor |
| Google guarda y protege las contraseñas | Menos control que un sistema propio |
| Varios métodos de entrada | Los SMS tienen costo |

### Realtime Database

Guarda todo en un solo árbol JSON. Cuando un dato cambia, avisa a los dispositivos conectados:

```json
{
  "users": {
    "alovelace": {
      "name": "Ada Lovelace",
      "contacts": { "ghopper": true }
    }
  }
}
```

| Operación | Método |
|---|---|
| Escribir o reemplazar | `setValue()` |
| Crear una clave única | `push()` |
| Cambiar varios datos a la vez | `updateChildren()` |
| Escuchar cambios | `addValueEventListener()` |
| Leer una sola vez | `get()` |

**Sin conexión.** Los datos ya leídos siguen disponibles y los cambios se envían al volver la red. Para que sobrevivan a un reinicio de la aplicación se activa la persistencia en disco.

**Estructura.** Conviene un árbol poco profundo. Al leer un nodo se descarga todo lo que tiene dentro, así que las listas grandes van en su propia rama.

**Límites por base de datos:** 200,000 conexiones a la vez en el plan de pago, 10 MB por texto, 256 MB por respuesta y 64 MB de escritura por minuto. Para crecer más, se reparte en varias.

### ¿Realtime Database o Firestore?

| Tema | Realtime Database | Firestore |
|---|---|---|
| Datos | Un árbol JSON | Colecciones y documentos |
| Consultas | Sencillas, por un campo | Por varios campos |
| Escalar | Repartir en varias bases | Automático |
| Costo principal | Datos guardados y descargados | Lecturas, escrituras y borrados |
| Conviene para | Chat, presencia, ubicación en vivo | La mayoría de las aplicaciones nuevas |

## Revisión del trabajo

**Resultado:** Cumple parcialmente

**Comprobado con:** lectura de los dos documentos y comparación con la documentación y la página de precios de Firebase, en diciembre de 2026.

### Lo que está bien

- Explica cómo se renueva la sesión, algo que suele omitirse.
- El código de cada operación viene acompañado de su explicación.
- Las dos investigaciones incluyen referencias, varias a la documentación oficial.
- La comparación termina con una recomendación de cuándo usar cada base.

### Errores y cómo corregirlos

> **Pide generar una clave que da acceso total.** Realtime Database, "Utilizar las credenciales de autenticación".
>
> **Por qué está mal:** indica crear la clave privada de una **cuenta de servicio** para conectar la aplicación de Android. Esa clave es para servidores y se salta todas las reglas de seguridad. Dentro de una aplicación, cualquiera podría extraerla y leer o borrar los datos.
>
> **Cómo mejorarlo:** en Android se registra la aplicación en la consola, se descarga `google-services.json` y se copia en la carpeta `app/`. No se genera ninguna clave privada.

> **Los límites gratuitos son de otro servicio.** Authentication, "Costos".
>
> **Por qué está mal:** 1 GB, 20,000 escrituras y 50,000 lecturas al día son de **Cloud Firestore**. Authentication no se mide así.
>
> **Cómo mejorarlo:** se mide por usuarios activos al mes, gratis hasta 50,000. Los SMS se cobran aparte, en el plan de pago. Como los precios cambian, conviene poner la fecha de consulta y el enlace a la [página oficial](https://firebase.google.com/pricing).

> **Realtime Database sí escribe varios datos a la vez.** "Comparación con Firestore".
>
> **Por qué está mal:** dice que solo permite escrituras individuales.
>
> **Cómo mejorarlo:** `updateChildren()` cambia varias rutas en una operación: se aplican todas o ninguna. También hay transacciones, con `runTransaction()`, para casos como un contador.

> **Las ventajas son de Firebase en general.** Authentication, "Ventajas y desventajas".
>
> **Por qué está mal:** menciona el almacenamiento en tiempo real, las estadísticas y el modelo NoSQL, que no son parte de Authentication.
>
> **Cómo mejorarlo:** usar las de la tabla de arriba: métodos de entrada, protección de contraseñas, dependencia del proveedor y costo de los SMS.

> **Una fila compara con el servicio equivocado.** Realtime Database, "Diferencia con otras bases de datos".
>
> **Por qué está mal:** el punto de escalabilidad describe a Firestore, no a Realtime Database.
>
> **Cómo mejorarlo:** "Realtime Database crece hasta un límite por base. Para pasarlo, se reparten los datos en varias".

> **Faltan dos tipos de regla.** Realtime Database, "Reglas de seguridad".
>
> **Por qué está mal:** solo menciona `.read` y `.write`.
>
> **Cómo mejorarlo:** agregar `.validate`, que revisa la forma del dato antes de guardarlo, y `.indexOn`, que acelera las consultas.

> **Los ejemplos de empresas no están comprobados.** En los dos documentos.
>
> **Por qué está mal:** afirma que WhatsApp, Uber, Snapchat o Gmail usan servicios concretos, con datos de blogs que no citan su origen.
>
> **Cómo mejorarlo:** usar los [casos publicados por Firebase](https://firebase.google.com/case-studies), o escribir "según el blog…".

### Mejoras opcionales

- Aclarar que con el plan gratuito son 100 conexiones a la vez, no 200,000.
- Poner juntos el enlace y la frase que respalda, en lugar de una lista al final.

## Conceptos para repasar

- [Firebase](../../Guia%20de%20estudio%20-%20Teoria.md#10-firebase)
- [Cuentas con Authentication](../../Guia%20de%20estudio%20-%20Teoria.md#11-cuentas-con-authentication)
- [Datos con Realtime Database](../../Guia%20de%20estudio%20-%20Teoria.md#12-datos-con-realtime-database)

[Volver a los trabajos](../README.md)
