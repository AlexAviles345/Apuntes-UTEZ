# Publicar en AWS

Dos formas de poner una aplicación en la nube: sin servidores, con Lambda y DynamoDB, y con servidores que aumentan solos cuando llega más gente.

## Tabla de Contenidos

1. [Qué opción elegir](#1-qué-opción-elegir)
2. [Antes de empezar](#2-antes-de-empezar)
3. [La página: S3 y Amplify](#3-la-página-s3-y-amplify)
4. [Lambda: código sin servidor](#4-lambda-código-sin-servidor)
5. [Qué recibe y qué devuelve](#5-qué-recibe-y-qué-devuelve)
6. [DynamoDB](#6-dynamodb)
7. [Un CRUD con Lambda y DynamoDB](#7-un-crud-con-lambda-y-dynamodb)
8. [Permisos de la función](#8-permisos-de-la-función)
9. [Abrirla con una URL](#9-abrirla-con-una-url)
10. [RDS y el problema de conexión](#10-rds-y-el-problema-de-conexión)
11. [Varios servidores: cómo se conectan las piezas](#11-varios-servidores-cómo-se-conectan-las-piezas)
12. [El servidor modelo](#12-el-servidor-modelo)
13. [Balanceador](#13-balanceador)
14. [Auto Scaling](#14-auto-scaling)
15. [Probar que funciona](#15-probar-que-funciona)
16. [Borrar todo al terminar](#16-borrar-todo-al-terminar)
17. [Errores frecuentes](#17-errores-frecuentes)
18. [Glosario](#18-glosario)
19. [Preguntas de repaso](#19-preguntas-de-repaso)
20. [Para profundizar](#20-para-profundizar)

---

## 1. Qué opción elegir

| | Sin servidor (Lambda) | Servidores (EC2) |
|---|---|---|
| Se paga | Por uso | Por hora encendida |
| Crece | Sola | Con Auto Scaling configurado |
| Mantenimiento | Solo tu código | Sistema, parches y programas |
| Tiempo máximo por petición | 15 minutos | Sin límite |
| Conviene para | Formularios, tareas cortas, poco tráfico | Tráfico constante, programas que ya existen |

```mermaid
flowchart TD
    A["¿Qué vas a publicar?"] --> B{"¿Solo HTML, CSS y JavaScript?"}
    B -- "Sí" --> S["S3 con CloudFront, o Amplify"]
    B -- "No" --> C{"¿Peticiones cortas y tráfico irregular?"}
    C -- "Sí" --> L["Lambda y DynamoDB"]
    C -- "No" --> E["EC2, balanceador y Auto Scaling"]
```

Qué es cada servicio y cuánto cuesta se ve en la [Unidad 2](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#12-leer-un-diagrama-de-aws).

---

## 2. Antes de empezar

- **Pon una alerta de presupuesto.** En *Billing → Budgets*, una de 5 dólares basta para enterarse a tiempo.
- **No trabajes con el usuario raíz.** Crea otro con permisos limitados y activa el segundo factor en los dos.
- **Revisa la región** arriba a la derecha. Si creas algo en Virginia y miras Ohio, parece que desapareció.
- **Usa el mismo prefijo en todo**, por ejemplo `recetas-`. Al final sabrás qué borrar.

Una cuenta de laboratorio escolar suele traer un rol ya creado y se apaga sola al terminar el tiempo. Lo que guardes ahí puede borrarse.

---

## 3. La página: S3 y Amplify

El procedimiento está en [Publicar la página: S3 y Amplify](../../../05-5to-cuatrimestre/Base-de-datos-para-c%C3%B3mputo-en-la-nube/Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#7-publicar-la-p%C3%A1gina-s3-y-amplify). En resumen:

1. `npm run build` genera los archivos finales.
2. Se suben a un bucket de S3 o a Amplify.
3. Para tener HTTPS con S3 se agrega CloudFront; Amplify ya lo incluye.

Una aplicación de Next.js que arma páginas en el servidor no cabe en S3, porque S3 solo entrega archivos. Va en Amplify, que sí ejecuta esa parte, o en un servidor.

---

## 4. Lambda: código sin servidor

Una **función Lambda** es un fragmento de código que AWS ejecuta cuando ocurre algo: llega una petición, se sube un archivo o da cierta hora. Es como un taxi: pagas el viaje, no el coche estacionado.

```mermaid
sequenceDiagram
    participant U as Usuario
    participant L as Lambda
    U->>L: Primera petición
    Note over L: Prepara el entorno<br/>(arranque en frío)
    L-->>U: Respuesta
    U->>L: Segunda petición
    Note over L: Reutiliza el entorno
    L-->>U: Respuesta más rápida
```

| Ajuste | Valor inicial | Qué considerar |
|---|---|---|
| **Runtime** | Se elige | El lenguaje y su versión |
| **Memoria** | 128 MB | Con más memoria también recibe más procesador |
| **Tiempo límite** | 3 segundos | Máximo, 15 minutos |
| **Variables de entorno** | — | El nombre de la tabla, por ejemplo |

Dos consecuencias importantes:

1. **Lo que está fuera del `handler` se reutiliza.** Ahí se crean las conexiones, para no repetirlas en cada petición.
2. **No se guarda nada en el disco ni en variables.** La siguiente petición puede llegar a otra copia de la función.

---

## 5. Qué recibe y qué devuelve

AWS llama a la función con un objeto `event`. Con una URL propia llega así:

| Dato | Dónde está |
|---|---|
| Método | `event.requestContext.http.method` |
| Ruta | `event.rawPath` |
| Parámetros `?a=1` | `event.queryStringParameters` |
| Contenido | `event.body`, siempre **texto** |
| ¿Viene codificado? | `event.isBase64Encoded` |

La respuesta es un objeto con tres partes:

```js
return {
  statusCode: 200,
  headers: { 'content-type': 'application/json; charset=utf-8' },
  body: JSON.stringify({ mensaje: 'Listo' }),
};
```

> **Los datos no viajan en la dirección.** Guardar algo con `?nombre=Ana&correo=…` deja esos datos en el historial del navegador y en los registros. Para crear se usa `POST` y los datos van en el contenido.

---

## 6. DynamoDB

Una base que guarda elementos parecidos a un JSON y los encuentra por su clave. No hay tablas relacionadas ni `JOIN`.

| Término | Significado |
|---|---|
| **Clave de partición** | Identifica al elemento y decide dónde se guarda. Obligatoria |
| **Clave de ordenación** | Opcional. Permite varios elementos con la misma partición |
| **Atributo** | Cualquier otro dato. Cada elemento puede tener distintos |
| **Índice secundario** | Para buscar por otro campo |

Al crear la tabla solo se definen las claves. Los demás campos aparecen al guardar.

| Operación | Qué hace |
|---|---|
| `GetCommand` | Lee uno por su clave |
| `PutCommand` | Guarda uno; **si ya existe, lo reemplaza** |
| `UpdateCommand` | Cambia algunos campos; si no existe, **lo crea** |
| `DeleteCommand` | Borra uno; si no existe, no se queja |
| `QueryCommand` | Lee varios con la misma partición |
| `ScanCommand` | Lee **toda** la tabla |

`Scan` cobra por todo lo que lee, aunque después lo filtre. Sirve con cien elementos, no con un millón.

`ConditionExpression` evita las sorpresas de la tabla:

```js
ConditionExpression: 'attribute_not_exists(id)'   // crear sin reemplazar
ConditionExpression: 'attribute_exists(id)'       // cambiar solo si existe
```

Cómo organizar los datos se explica en [Diseño de DynamoDB](../../Desarrollo-para-Dispositivos-Inteligentes/Unidad-2/Guia%20complementaria%20-%20Arreglos%20y%20dise%C3%B1o%20de%20DynamoDB.md#13-organizaci%C3%B3n-recomendada-de-dynamodb).

---

## 7. Un CRUD con Lambda y DynamoDB

Una función para un recetario. La tabla se llama `Recetas` y su clave de partición es `id`, de tipo texto.

| Petición | Qué hace |
|---|---|
| `GET /recetas` | Lista |
| `GET /recetas/123` | Una |
| `POST /recetas` | Crea |
| `PUT /recetas/123` | Cambia |
| `DELETE /recetas/123` | Borra |

Las funciones de apoyo, en `index.mjs`:

```js
import { randomUUID } from 'node:crypto';
import { DynamoDBClient } from '@aws-sdk/client-dynamodb';
import {
  DeleteCommand, DynamoDBDocumentClient, GetCommand, PutCommand, ScanCommand, UpdateCommand,
} from '@aws-sdk/lib-dynamodb';

const base = DynamoDBDocumentClient.from(new DynamoDBClient({}));
const TableName = process.env.TABLA;

const responder = (statusCode, cuerpo) => ({
  statusCode,
  headers: { 'content-type': 'application/json; charset=utf-8' },
  body: cuerpo === undefined ? '' : JSON.stringify(cuerpo),
});

function leerCuerpo(event) {
  const texto = event.isBase64Encoded
    ? Buffer.from(event.body ?? '', 'base64').toString('utf8')
    : event.body;
  try {
    return JSON.parse(texto || '{}');
  } catch {
    return null;
  }
}

function validar(receta) {
  if (!receta) return 'El cuerpo no es JSON válido';
  if (typeof receta.nombre !== 'string' || !receta.nombre.trim()) return 'Falta el nombre';
  if (!Number.isInteger(receta.minutos) || receta.minutos < 1) return 'Los minutos deben ser un entero mayor que 0';
}
```

Y la parte que decide según el método:

```js
export const handler = async (event) => {
  const metodo = event.requestContext.http.method;
  const id = event.rawPath.split('/')[2];        // /recetas/123 → 123

  try {
    if (metodo === 'GET' && !id) {
      const { Items } = await base.send(new ScanCommand({ TableName, Limit: 50 }));
      return responder(200, Items);
    }
    if (metodo === 'GET') {
      const { Item } = await base.send(new GetCommand({ TableName, Key: { id } }));
      return Item ? responder(200, Item) : responder(404, { error: 'No existe' });
    }
    if (metodo === 'POST' || (metodo === 'PUT' && id)) {
      const receta = leerCuerpo(event);
      const error = validar(receta);
      if (error) return responder(400, { error });
      const { nombre, minutos } = receta;

      if (metodo === 'POST') {
        const Item = { id: randomUUID(), nombre: nombre.trim(), minutos };
        await base.send(new PutCommand({ TableName, Item }));
        return responder(201, Item);
      }
      const { Attributes } = await base.send(new UpdateCommand({
        TableName,
        Key: { id },
        UpdateExpression: 'SET #nombre = :nombre, minutos = :minutos',
        ConditionExpression: 'attribute_exists(id)',
        ExpressionAttributeNames: { '#nombre': 'nombre' },
        ExpressionAttributeValues: { ':nombre': nombre.trim(), ':minutos': minutos },
        ReturnValues: 'ALL_NEW',
      }));
      return responder(200, Attributes);
    }
    if (metodo === 'DELETE' && id) {
      await base.send(new DeleteCommand({ TableName, Key: { id } }));
      return responder(204);
    }
    return responder(405, { error: 'Método no permitido' });
  } catch (error) {
    if (error.name === 'ConditionalCheckFailedException') return responder(404, { error: 'No existe' });
    console.error(error);                        // el detalle va al registro, no al usuario
    return responder(500, { error: 'Error interno' });
  }
};
```

| Detalle | Motivo |
|---|---|
| El nombre de la tabla viene de `process.env.TABLA` | La misma función sirve para pruebas y producción |
| El `id` lo crea el servidor | Si lo manda el usuario, podría reemplazar una receta ajena |
| `#nombre` en lugar de `nombre` | DynamoDB tiene [cientos de palabras reservadas](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/ReservedWords.html); así nunca chocan |
| `isBase64Encoded` | Según el tipo de contenido, AWS lo entrega codificado |
| "Error interno", sin detalles | El mensaje real puede mostrar nombres de tablas y permisos |

Lo que debe responder:

| Prueba | Respuesta |
|---|---|
| Crear una receta correcta | 201 |
| JSON mal escrito, nombre vacío o minutos como texto | 400 |
| Leer o cambiar una que no existe | 404 |
| `PATCH` | 405 |
| Borrar | 204 |

### Probarla en la consola

En la pestaña *Test* se escribe un evento:

```json
{
  "requestContext": { "http": { "method": "POST" } },
  "rawPath": "/recetas",
  "body": "{\"nombre\": \"Sopa de lima\", \"minutos\": 40}"
}
```

`body` es texto, por eso lleva las comillas escapadas. Después de cambiar el código hay que presionar **Deploy**; si no, se prueba la versión anterior.

---

## 8. Permisos de la función

Una función no puede tocar nada por sí sola. Usa un **rol**: una credencial temporal con una lista de acciones permitidas.

```json
{
  "Version": "2012-10-17",
  "Statement": [
    {
      "Effect": "Allow",
      "Action": [
        "dynamodb:GetItem",
        "dynamodb:PutItem",
        "dynamodb:UpdateItem",
        "dynamodb:DeleteItem",
        "dynamodb:Scan"
      ],
      "Resource": "arn:aws:dynamodb:us-east-1:CUENTA:table/Recetas"
    }
  ]
}
```

Solo esas acciones y solo esa tabla. Con `"Action": "*"` y `"Resource": "*"`, un error en la función pone en riesgo toda la cuenta.

**Nunca se escriben claves de acceso en el código.** El rol ya las entrega y las renueva.

---

## 9. Abrirla con una URL

Una **Function URL** es una dirección HTTPS propia de la función. Se crea en *Configuration → Function URL*.

| Tipo de acceso | Quién entra |
|---|---|
| `AWS_IAM` | Solo quien firme la petición con credenciales de AWS |
| `NONE` | Cualquiera con la dirección |

Con `NONE`, la función debe revisar por su cuenta quién llama. No la dejes abierta con datos reales.

Desde octubre de 2025, una URL nueva necesita **dos** permisos. La consola los agrega; con la terminal van por separado:

```bash
aws lambda create-function-url-config --function-name recetas --auth-type NONE

aws lambda add-permission --function-name recetas --statement-id url-publica \
  --action lambda:InvokeFunctionUrl --principal "*" --function-url-auth-type NONE

aws lambda add-permission --function-name recetas --statement-id url-invocar \
  --action lambda:InvokeFunction --principal "*" --invoked-via-function-url
```

Si falta uno, responde 403 aunque el acceso sea `NONE`.

```bash
curl -X POST "$URL/recetas" -H "content-type: application/json" -d '{"nombre":"Sopa","minutos":30}'
curl "$URL/recetas"
```

**CORS** se configura en la misma pantalla, con la dirección de tu página. No lo agregues también en el código: el encabezado sale dos veces y el navegador lo rechaza.

### ¿Function URL o API Gateway?

| | Function URL | API Gateway |
|---|---|---|
| Costo adicional | No | Sí |
| Varias funciones en una dirección | No | Sí |
| Límite de peticiones y claves | No | Sí |
| Conviene para | Una función sola | Una API completa |

---

## 10. RDS y el problema de conexión

Qué es RDS, cómo se crea y cómo entrar por un túnel está en [RDS: bases de datos administradas](../../../05-5to-cuatrimestre/Base-de-datos-para-c%C3%B3mputo-en-la-nube/Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#6-rds-bases-de-datos-administradas). El tropiezo más común es este: la base aparece como disponible, los datos son correctos, y aun así el programa se queda esperando.

| Mensaje | Qué significa | Dónde buscar |
|---|---|---|
| `Connection timed out` | Nadie contestó: la petición no llegó | Grupo de seguridad, acceso público o tu propia red |
| `Access denied` | Sí llegó, pero la contraseña no es correcta | Usuario y contraseña |
| `Unknown database` | Entró, pero esa base no existe | El nombre inicial al crearla |

El **grupo de seguridad** que se crea por defecto solo acepta a quien esté en ese mismo grupo. Tu computadora no lo está. En la regla de entrada del puerto 3306 se elige *My IP*.

> **`0.0.0.0/0` abre la base a todo internet.** En minutos empiezan los intentos de adivinar la contraseña. No se usa "solo para probar": *My IP* toma el mismo tiempo.

Lambda y RDS juntos piden cuidado: cada copia de la función abre su propia conexión, y con mucha gente la base se queda sin lugares. **RDS Proxy** las comparte. Con DynamoDB no ocurre, porque trabaja por HTTPS.

---

## 11. Varios servidores: cómo se conectan las piezas

```mermaid
flowchart LR
    U["Usuarios"] -- "80 / 443" --> B["Balanceador<br/>(ALB)"]
    B -- "3000" --> T["Grupo de destino"]
    T --> E1["EC2 zona A"]
    T --> E2["EC2 zona B"]
    A["Auto Scaling"] -. "crea y quita" .-> E1
    A -. "crea y quita" .-> E2
    P["Plantilla + AMI"] -. "molde" .-> A
```

Comparado con un restaurante:

| Pieza | Qué es | En el restaurante |
|---|---|---|
| **AMI** | Copia de un servidor listo | La receta |
| **Plantilla de lanzamiento** | AMI, tamaño, red y permisos | La ficha de contratación |
| **Grupo de destino** | Lista de servidores que pueden atender | Los meseros en turno |
| **Balanceador** | Reparte a la gente | Quien asigna las mesas |
| **Auto Scaling** | Decide cuántos servidores hay | Quien llama a más personal |

Se arman en ese orden: servidor, AMI, plantilla, grupo de destino, balanceador y Auto Scaling.

### Grupos de seguridad

| Grupo | Entrada permitida | Desde |
|---|---|---|
| `recetas-alb` | 80 y 443 | Cualquier lugar |
| `recetas-app` | 3000 | **El grupo** `recetas-alb` |
| `recetas-db` | 3306 | **El grupo** `recetas-app` |

Cada capa solo acepta a la anterior. Nadie llega directo a un servidor ni a la base.

---

## 12. El servidor modelo

Se crea una instancia EC2 como se explica en [EC2: servidores virtuales](../../../05-5to-cuatrimestre/Base-de-datos-para-c%C3%B3mputo-en-la-nube/Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#4-ec2-servidores-virtuales), con Amazon Linux 2023. La aplicación:

```js
// /opt/app/app.js
const http = require('node:http');
const os = require('node:os');

http.createServer((req, res) => {
  if (req.url === '/salud') return res.end('ok');
  res.setHeader('content-type', 'text/html; charset=utf-8');
  res.end(`<h1>Recetario</h1><p>Atiende: ${os.hostname()}</p>`);
}).listen(3000);
```

Mostrar el nombre del servidor sirve para comprobar después que el balanceador reparte.

**Tiene que encender sola.** Si se inicia con `node app.js`, se apaga al cerrar la terminal, y en las copias nunca arranca: habría servidores encendidos que no contestan. Para eso está `systemd`:

```ini
# /etc/systemd/system/recetario.service
[Unit]
Description=Recetario
After=network-online.target

[Service]
ExecStart=/usr/bin/node /opt/app/app.js
Restart=always
User=ec2-user

[Install]
WantedBy=multi-user.target
```

```bash
sudo dnf install -y nodejs
sudo systemctl daemon-reload
sudo systemctl enable --now recetario
curl localhost:3000/salud                 # ok
```

`enable` la enciende con el servidor y `Restart=always` la levanta si falla. Usa el puerto 3000 y un usuario normal: los puertos menores de 1024 piden permisos de administrador, y el balanceador ya se ocupa del 80.

### Crear la AMI

*Actions → Image and templates → Create image*. Antes, tres revisiones:

1. Reinicia el servidor y confirma que la página vuelve sola.
2. Quita contraseñas y archivos `.env`: se copiarían a todos.
3. AWS reinicia la instancia al crear la imagen, para que el disco quede completo.

---

## 13. Balanceador

**Grupo de destino**

| Campo | Valor |
|---|---|
| Tipo | Instancias |
| Protocolo y puerto | HTTP, 3000 |
| Revisión de salud | `/salud` |

| Tipo de destino | Para |
|---|---|
| Instancias | Servidores EC2 |
| IP | Contenedores o servidores fuera de AWS |
| Lambda | Funciones |
| Otro balanceador | Un balanceador de red delante de uno de aplicación |

La **revisión de salud** pide `/salud` cada cierto tiempo. Si no contesta 200, deja de mandarle gente. Debe comprobar que el programa responde, no que la base funcione: si la base falla, se marcarían mal todos los servidores a la vez.

**Balanceador de aplicación**

1. Expuesto a internet, con el grupo `recetas-alb`.
2. Al menos **dos zonas** de disponibilidad.
3. El puerto 80 reenvía al grupo de destino.
4. En un proyecto real, un certificado de ACM en el 443, y que el 80 redirija a HTTPS.

Al terminar se abre la dirección DNS del balanceador, no la de un servidor.

---

## 14. Auto Scaling

**Plantilla de lanzamiento:** la AMI, el tipo de instancia y el grupo `recetas-app`. Conviene activar el monitoreo detallado: sin él, los datos llegan cada 5 minutos en lugar de cada uno.

**Grupo de Auto Scaling:**

| Campo | Ejemplo | Significado |
|---|---|---|
| Mínimo | 2 | Nunca hay menos. Con dos, si uno falla hay otro |
| Deseado | 2 | Con cuántos empieza |
| Máximo | 4 | El límite de gasto |
| Zonas | Dos o más | Las mismas del balanceador |
| Revisión de salud | EC2 **y ELB** | Con ELB también reemplaza al que está encendido pero no contesta |

**Política de seguimiento** (*target tracking*): se indica una meta, por ejemplo 50 % de procesador, y él agrega o quita. Funciona como un termostato: se pide una temperatura, no cuándo encender.

| Meta | Efecto |
|---|---|
| 20 % | Agrega muy pronto. Útil para una demostración, caro en la vida real |
| 50–60 % | Deja margen mientras arranca el siguiente |
| 90 % | Cuando el nuevo esté listo, los demás ya se saturaron |

**Horizontal y vertical:** más servidores o uno más grande. Auto Scaling hace lo primero. Lo segundo obliga a reiniciar y tiene un tope.

Para crecer así, los servidores no guardan nada propio: las sesiones van en Redis o en un token, y los archivos, en S3. Si no, cada visita podría ver algo distinto.

---

## 15. Probar que funciona

**¿Reparte?**

```bash
for i in 1 2 3 4 5 6; do curl -s http://DIRECCION_DEL_BALANCEADOR | grep -o 'Atiende: [^<]*'; done
```

Deben aparecer dos nombres distintos.

**¿Se recupera?** Termina una instancia desde la consola. La página sigue respondiendo y en unos minutos aparece otra.

**¿Crece?** Entra a un servidor y ocupa el procesador durante diez minutos:

```bash
for i in $(seq "$(nproc)"); do timeout 10m yes > /dev/null & done
```

En *Auto Scaling → Activity* se ve cuándo y por qué agregó uno. La cuenta es el **promedio** del grupo: con dos servidores y uno al 100 %, sale 50 %. Si la meta es 50, no pasa nada; ocupa los dos o baja la meta para la prueba.

Al terminar, tarda más en quitar que en agregar. Es a propósito: evita encender y apagar sin parar.

---

## 16. Borrar todo al terminar

El orden importa. Si borras primero los servidores, Auto Scaling los vuelve a crear.

1. Grupo de **Auto Scaling**: también termina sus instancias.
2. **Balanceador** y después su **grupo de destino**.
3. Plantilla de lanzamiento e instancia modelo.
4. **AMI** (*Deregister*) y su **snapshot**, que se sigue cobrando por separado.
5. Base **RDS**, sin copia final si era una práctica.
6. Función Lambda, su grupo de registros en CloudWatch y la tabla de DynamoDB.
7. Bucket de S3: hay que vaciarlo antes.
8. IP elásticas y discos sin usar.
9. Grupos de seguridad, al final.

Una semana después, revisa la factura. Si algo sigue sumando, ahí dice en qué región.

---

## 17. Errores frecuentes

| Qué se ve | Causa probable | Solución |
|---|---|---|
| Lambda sigue con el código anterior | Faltó *Deploy* | Presionarlo y probar de nuevo |
| `AccessDeniedException` | El rol no tiene esa acción o esa tabla | Agregarla en el rol |
| `ResourceNotFoundException` | La tabla está en otra región o el nombre no coincide | Revisar `TABLA` y la región |
| 403 en la Function URL | Falta uno de los dos permisos | [Agregarlo](#9-abrirla-con-una-url) |
| `Task timed out after 3.00 seconds` | La función tarda más que el límite | Buscar qué tarda y luego subir el límite |
| 502 en el balanceador | El programa no contesta o cerró la conexión | Revisar `systemctl status` |
| 503 en el balanceador | No hay ningún servidor sano | Ver el motivo en el grupo de destino |
| 504 en el balanceador | El servidor tardó demasiado o el grupo de seguridad bloquea | Abrir el puerto 3000 desde el grupo del balanceador |
| `UNPROTECTED PRIVATE KEY FILE` | Otros usuarios pueden leer el `.pem` | `chmod 400 clave.pem` |

---

## 18. Glosario

| Término | Significado |
|---|---|
| **ACM** | Servicio que da certificados HTTPS |
| **ARN** | Nombre completo y único de algo en AWS |
| **Arranque en frío** | Demora de la primera petición a una función |
| **IAM** | Usuarios, roles y permisos |
| **Listener** | Puerto en el que escucha el balanceador |
| **Snapshot** | Copia de un disco |
| **Subred** | Parte de una red, dentro de una zona |
| **VPC** | Tu red privada dentro de AWS |

---

## 19. Preguntas de repaso

<details>
<summary><strong>¿Por qué el cliente de DynamoDB se crea fuera del handler?</strong></summary>

Porque esa parte se ejecuta una vez y se reutiliza. Dentro, cada petición abriría una conexión nueva.

</details>

<details>
<summary><strong>Un <code>PUT</code> a una receta que no existe la crea. ¿Cómo se evita?</strong></summary>

Con `ConditionExpression: 'attribute_exists(id)'`. Si no existe, DynamoDB lanza `ConditionalCheckFailedException` y se responde 404.

</details>

<details>
<summary><strong>La base RDS está disponible y la conexión termina en <em>timed out</em>. ¿Qué revisas?</strong></summary>

El grupo de seguridad y el acceso público. La contraseña no, porque la petición ni siquiera llegó.

</details>

<details>
<summary><strong>El grupo de Auto Scaling crea servidores y todos quedan en mal estado. ¿Por qué puede ser?</strong></summary>

El programa no arranca solo en la AMI, el puerto no coincide con el del grupo de destino, o el grupo de seguridad no acepta al balanceador.

</details>

<details>
<summary><strong>¿Por qué el mínimo es 2 y no 1?</strong></summary>

Con uno, cuando falla no hay página hasta que arranque el reemplazo. Con dos en zonas distintas, el otro sigue atendiendo.

</details>

<details>
<summary><strong>Borras un servidor y aparece otro. ¿Qué pasa?</strong></summary>

Auto Scaling mantiene el número deseado. Hay que borrar primero el grupo.

</details>

---

## 20. Para profundizar

- [Guía de Lambda](https://docs.aws.amazon.com/lambda/latest/dg/welcome.html)
- [Permisos de las Function URL](https://docs.aws.amazon.com/lambda/latest/dg/urls-auth.html)
- [DynamoDB para desarrolladores](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/Introduction.html)
- [Balanceador de aplicación](https://docs.aws.amazon.com/elasticloadbalancing/latest/application/introduction.html)
- [Auto Scaling](https://docs.aws.amazon.com/autoscaling/ec2/userguide/what-is-amazon-ec2-auto-scaling.html)

---

[Unidad anterior](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md) · [Volver a la materia](../README.md)
