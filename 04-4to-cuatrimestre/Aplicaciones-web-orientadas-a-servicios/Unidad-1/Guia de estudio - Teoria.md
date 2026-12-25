# Unidad 1 — Introducción a las aplicaciones web orientadas a servicios

Explica cómo se comunican las aplicaciones mediante servicios, qué son SOAP y REST, y qué se necesita para empezar a construir una API.

## Tabla de Contenidos

1. [Qué es una aplicación web orientada a servicios](#1-qué-es-una-aplicación-web-orientada-a-servicios)
2. [Servicios web y microservicios](#2-servicios-web-y-microservicios)
3. [Arquitectura orientada a servicios](#3-arquitectura-orientada-a-servicios)
4. [Estándares y protocolos](#4-estándares-y-protocolos)
5. [SOAP](#5-soap)
6. [REST](#6-rest)
7. [SOAP o REST](#7-soap-o-rest)
8. [HTTP](#8-http)
9. [JSON](#9-json)
10. [CORS](#10-cors)
11. [Bootstrap](#11-bootstrap)
12. [Git y GitHub](#12-git-y-github)
13. [Preguntas de repaso](#13-preguntas-de-repaso)
14. [Para profundizar](#14-para-profundizar)

---

## 1. Qué es una aplicación web orientada a servicios

Es una plataforma que ofrece sus funciones a través de internet, en forma de **servicios**. La interfaz no accede directamente a los datos: se los pide a un servicio.

Así viaja una petición en una aplicación típica:

```mermaid
flowchart LR
    C["Cliente<br>(navegador o app)"] -->|petición a una URL| K["Controlador"]
    K --> S["Servicio"]
    S --> R["Repositorio"]
    R --> B[("Base de datos")]
    B -.->|datos| R
    R -.-> S
    S -.-> K
    K -.->|respuesta JSON| C
```

| Parte | Responsabilidad |
|---|---|
| Cliente | Muestra la interfaz y hace peticiones |
| Controlador | Recibe la petición y devuelve la respuesta |
| Servicio | Aplica las reglas del negocio |
| Repositorio | Consulta la base de datos |

La ventaja es que un mismo servicio puede atender a una página web, una aplicación móvil y otro sistema.

## 2. Servicios web y microservicios

Un **servicio web** es un componente que permite que dos aplicaciones se comuniquen por la red con protocolos estándar, como HTTP. No importa en qué lenguaje esté hecha cada una.

Los **microservicios** son una forma de diseñar una aplicación: se divide en partes pequeñas e independientes, y cada una hace una tarea.

| Característica | Qué significa |
|---|---|
| Modularidad | Cada servicio tiene una responsabilidad |
| Independencia | Se puede actualizar uno sin tocar los demás |
| Escalabilidad | Se agregan recursos solo al servicio que los necesita |
| Desarrollo descentralizado | Cada equipo elige su tecnología |
| Resiliencia | Si uno falla, los demás pueden seguir funcionando |

| | Monolito | Microservicios |
|---|---|---|
| Despliegue | Una sola aplicación | Muchas aplicaciones |
| Al empezar | Más simple | Más configuración |
| Comunicación | Llamadas dentro del programa | Peticiones por la red, que pueden fallar |
| Conviene para | Proyectos pequeños o equipos pequeños | Sistemas grandes con varios equipos |

## 3. Arquitectura orientada a servicios

**SOA** (*Service-Oriented Architecture*) es una forma de diseñar software a partir de servicios reutilizables. Cada servicio es una unidad autónoma que hace una tarea, como consultar un saldo o registrar un pago. Los demás solo conocen su **interfaz**, no cómo está hecho por dentro.

A eso se le llama **bajo acoplamiento**: mientras la interfaz no cambie, el servicio se puede modificar sin afectar a quienes lo usan.

| Ventaja | Por qué |
|---|---|
| Reutilización | Un servicio de pagos sirve para la tienda y para la app |
| Entrega más rápida | Se combinan servicios que ya existen |
| Mantenimiento | Los cambios quedan dentro de un servicio |
| Flexibilidad | Se pueden unir tecnologías distintas |

También tiene costos: hay más comunicación por la red, más puntos de falla y es más difícil encontrar el origen de un error.

SOA y microservicios comparten la idea. SOA suele integrar los sistemas de toda una empresa; los microservicios dividen una sola aplicación.

## 4. Estándares y protocolos

- Un **estándar** es un acuerdo publicado por un organismo para que distintos productos sean compatibles.
- Un **protocolo** es un conjunto de reglas para intercambiar datos: qué se envía, en qué orden y qué se responde.

| Nombre | Tipo | Para qué sirve |
|---|---|---|
| HTTP | Protocolo | Peticiones y respuestas en la web |
| SOAP | Protocolo | Mensajes estructurados en XML |
| WebSocket | Protocolo | Comunicación continua en los dos sentidos |
| gRPC | Marco de llamadas remotas | Comunicación rápida entre servicios |
| GraphQL | Lenguaje de consulta | El cliente pide solo los campos que necesita |
| REST | Estilo de arquitectura | Organizar una API con recursos y HTTP |
| XML y JSON | Formatos | Representar datos |
| XSD | Estándar | Describir la estructura de un XML |
| WSDL | Estándar | Describir un servicio SOAP |
| OpenAPI | Especificación | Describir una API REST |
| OAuth 2.0 | Estándar | Dar permisos sin compartir la contraseña |
| WS-Security | Estándar | Firmar y cifrar mensajes SOAP |

## 5. SOAP

**SOAP** es un protocolo de mensajes en XML. Todos los mensajes tienen la misma estructura:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<soap:Envelope xmlns:soap="http://www.w3.org/2003/05/soap-envelope">
  <soap:Header>
    <!-- Opcional: datos de seguridad u otros -->
  </soap:Header>
  <soap:Body>
    <ObtenerPrecio xmlns="http://example.com/tienda">
      <Producto>Leche</Producto>
    </ObtenerPrecio>
  </soap:Body>
</soap:Envelope>
```

| Parte | Contenido |
|---|---|
| `Envelope` | El sobre que envuelve todo |
| `Header` | Opcional; información adicional, como la seguridad |
| `Body` | La petición o la respuesta |
| `Fault` | Dentro del cuerpo, cuando ocurre un error |

El archivo **WSDL** describe las operaciones, sus datos y la dirección del servicio. Con él, muchas herramientas generan el código del cliente.

| Ventajas | Desventajas |
|---|---|
| Contrato estricto y documentado | Más complejo de configurar |
| Seguridad a nivel del mensaje | Mensajes grandes |
| Puede usar HTTP, SMTP u otros | Más lento de procesar |

## 6. REST

**REST** es un estilo de arquitectura que aprovecha HTTP. Todo gira alrededor de **recursos**, como un usuario o una factura. Cada uno tiene una dirección:

| Acción | Petición |
|---|---|
| Listar los empleados | `GET /empleados` |
| Consultar el empleado 5 | `GET /empleados/5` |
| Registrar uno | `POST /empleados` |
| Reemplazar sus datos | `PUT /empleados/5` |
| Eliminarlo | `DELETE /empleados/5` |

Recomendaciones para las direcciones:

- Usar sustantivos, no verbos: `/empleados`, no `/obtenerEmpleados`. El método ya indica la acción.
- Mostrar la relación con la ruta: `/empleados/5/facturas`.
- Usar parámetros para filtrar: `/empleados?departamento=ventas`.

**Principios:**

| Principio | Qué significa |
|---|---|
| Cliente y servidor separados | Cada uno puede cambiar por su cuenta |
| Sin estado | Cada petición lleva todo lo necesario; el servidor no recuerda la anterior |
| Respuestas que se pueden guardar | El servidor indica si la respuesta se puede reutilizar |
| Interfaz uniforme | Todos los recursos se usan de la misma manera |

### Niveles de madurez

| Nivel | Qué agrega | Ejemplo |
|---|---|---|
| 0 | Una sola dirección para todo | `POST /servicio` |
| 1. Recursos | Una dirección por recurso | `/usuarios/5` |
| 2. Métodos HTTP | Cada método tiene su significado | `DELETE /usuarios/5` |
| 3. HATEOAS | La respuesta incluye enlaces a lo que se puede hacer después | `"enlaces": {"facturas": "/usuarios/5/facturas"}` |

Con **HATEOAS** el cliente descubre las acciones a partir de los enlaces y depende menos de rutas escritas a mano. La mayoría de las API llega al nivel 2.

## 7. SOAP o REST

| | SOAP | REST |
|---|---|---|
| Qué es | Protocolo | Estilo de arquitectura |
| Formato | XML | JSON, XML u otros |
| Contrato | WSDL | Opcional, con OpenAPI |
| Seguridad | HTTPS y WS-Security | HTTPS, OAuth 2.0 y JWT |
| Facilidad | Requiere herramientas | Basta un cliente HTTP |
| Conviene para | Banca, gobierno y sistemas que ya lo usan | Web, móviles y API públicas |

## 8. HTTP

Una petición tiene método, dirección, encabezados y, a veces, cuerpo. La respuesta tiene un código, encabezados y normalmente un cuerpo.

```http
POST /empleados HTTP/1.1
Host: api.example.com
Content-Type: application/json

{"nombre": "Ana", "puesto": "Ventas"}
```

```http
HTTP/1.1 201 Created
Location: /empleados/5
Content-Type: application/json

{"id": 5, "nombre": "Ana", "puesto": "Ventas"}
```

| Método | Uso | ¿Modifica? | ¿Repetirlo deja el mismo resultado? |
|---|---|---|---|
| `GET` | Consultar | No | Sí |
| `POST` | Crear | Sí | No: puede crear dos |
| `PUT` | Reemplazar | Sí | Sí |
| `PATCH` | Cambiar una parte | Sí | Depende |
| `DELETE` | Eliminar | Sí | Sí |

Si repetir una petición deja el servidor igual que hacerla una vez, el método es **idempotente**.

| Códigos | Significado | Los más comunes |
|---|---|---|
| 1xx | Información | 101, cambio de protocolo |
| 2xx | Salió bien | 200 correcto, 201 creado, 204 sin contenido |
| 3xx | Hay que ir a otro lugar | 301 movido, 304 no ha cambiado |
| 4xx | Error de quien pide | 400 datos no válidos, 401 sin autenticar, 403 sin permiso, 404 no existe, 409 conflicto |
| 5xx | Error del servidor | 500 error interno, 503 no disponible |

## 9. JSON

**JSON** es un formato de texto para intercambiar datos.

```json
{
  "nombre": "Ana",
  "edad": 20,
  "activo": true,
  "correo": null,
  "materias": ["Redes", "Bases de datos"],
  "domicilio": { "ciudad": "Cuernavaca" }
}
```

| Regla | Incorrecto | Correcto |
|---|---|---|
| Comillas dobles | `{'edad': 20}` | `{"edad": 20}` |
| Las claves llevan comillas | `{edad: 20}` | `{"edad": 20}` |
| Sin coma al final | `{"edad": 20,}` | `{"edad": 20}` |
| Sin comentarios | `{"edad": 20} // años` | `{"edad": 20}` |

No tiene un tipo para fechas. Se envían como texto, de preferencia en formato ISO: `"2024-09-12"`.

## 10. CORS

Por seguridad, el navegador no deja que una página lea las respuestas de **otro origen**. El origen se forma con el protocolo, el dominio y el puerto. `http://localhost:5500` y `http://localhost:8080` son orígenes distintos.

**CORS** permite que el servidor autorice a otros orígenes con encabezados:

```mermaid
sequenceDiagram
    participant N as Navegador
    participant S as Servidor de la API
    N->>S: OPTIONS /empleados (¿puedo enviar un PUT?)
    S-->>N: Access-Control-Allow-Origin y métodos permitidos
    N->>S: PUT /empleados/5
    S-->>N: Respuesta
```

La primera petición se llama **preflight**. El navegador la envía sola, antes de peticiones como `PUT`, `DELETE` o un `POST` con JSON.

- El error de CORS se corrige en el **servidor**, no en la página.
- Con `Access-Control-Allow-Origin: *` cualquier página puede leer la respuesta. En producción conviene indicar los dominios.
- CORS solo lo aplican los navegadores. Postman o `curl` no lo revisan, así que **no sustituye a la autenticación**.

## 11. Bootstrap

Bootstrap es una biblioteca de estilos y componentes listos para usar. Se basa en una **cuadrícula** de 12 columnas:

```html
<div class="container">
  <div class="row g-3">
    <div class="col-12 col-md-6 col-lg-3">Tarjeta</div>
    <div class="col-12 col-md-6 col-lg-3">Tarjeta</div>
  </div>
</div>
```

| Prefijo | Desde | Dispositivo aproximado |
|---|---|---|
| `col-` | 0 px | Teléfono |
| `col-sm-` | 576 px | Teléfono horizontal |
| `col-md-` | 768 px | Tableta |
| `col-lg-` | 992 px | Computadora portátil |
| `col-xl-` | 1200 px | Escritorio |

Se empieza por la pantalla más pequeña: cada clase vale desde su tamaño hacia arriba.

| Clase | Efecto |
|---|---|
| `d-flex`, `justify-content-center`, `align-items-center` | Centrar con flexbox |
| `m-3`, `p-3`, `mt-4`, `mx-auto` | Margen y relleno, de 0 a 5 |
| `card`, `badge`, `table`, `navbar` | Componentes |
| `btn btn-primary`, `btn-outline-danger` | Botones |

La guía de tercer cuatrimestre explica [HTML, CSS y diseño adaptable](../../../03-3er-cuatrimestre/Aplicaciones-web/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md).

## 12. Git y GitHub

**Git** guarda el historial de un proyecto. **GitHub** aloja repositorios de Git y ayuda a trabajar en equipo.

```mermaid
flowchart LR
    A["Carpeta de trabajo"] -->|git add| B["Área de preparación"]
    B -->|git commit| C["Repositorio local"]
    C -->|git push| D["GitHub"]
    D -->|git pull| A
```

| Comando | Qué hace |
|---|---|
| `git status` | Muestra qué cambió |
| `git log --oneline` | Muestra el historial resumido |
| `git switch -c rama` | Crea una rama y entra en ella |
| `git merge rama` | Trae a la rama actual los cambios de otra |
| `git merge --abort` | Cancela una combinación con conflictos |

**GitHub Pages** publica gratis páginas estáticas: HTML, CSS y JavaScript. No ejecuta Java, PHP ni bases de datos.

La [guía de Git y GitHub](../../../03-3er-cuatrimestre/Integradora-I/Proyecto-integrador/Guia%20de%20Git%20y%20GitHub.md) explica estos comandos con más detalle.

## 13. Preguntas de repaso

<details><summary>¿Por qué se dice que REST no tiene estado?</summary>

Porque el servidor no recuerda las peticiones anteriores. Cada una lleva todo lo necesario, incluida la identificación del usuario.

</details>

<details><summary>¿Qué diferencia hay entre un código 401 y uno 403?</summary>

401 significa que no se sabe quién hace la petición. 403 significa que se sabe, pero no tiene permiso.

</details>

<details><summary>Una petición funciona en Postman, pero el navegador muestra un error de CORS. ¿Por qué?</summary>

Porque solo el navegador aplica esa restricción. Hay que configurar el servidor para que permita el origen de la página.

</details>

<details><summary>¿Es correcto usar GET /empleados/5/eliminar?</summary>

No. `GET` es para consultar y no debe modificar datos. Lo correcto es `DELETE /empleados/5`.

</details>

<details><summary>¿Cómo ocupa toda la pantalla en el teléfono y un tercio en la computadora una columna de Bootstrap?</summary>

Con `col-12 col-lg-4`. La segunda clase se aplica desde 992 px.

</details>

## 14. Para profundizar

- [HTTP](https://developer.mozilla.org/es/docs/Web/HTTP), en MDN.
- [CORS](https://developer.mozilla.org/es/docs/Web/HTTP/Guides/CORS), en MDN.
- [SOAP 1.2](https://www.w3.org/TR/soap12-part0/), introducción del W3C.
- [Cuadrícula de Bootstrap](https://getbootstrap.com/docs/5.3/layout/grid/), en la documentación oficial.

Siguiente tema: [Unidad 2 — API con Spring Boot](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md).

[Trabajos de la unidad](Trabajos/README.md) · [Volver a la materia](../README.md)
