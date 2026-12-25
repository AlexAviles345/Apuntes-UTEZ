# Proyecto integrador: seguimiento de proyectos

Sistema web para que un centro de desarrollo de software siga el avance de sus proyectos: quién participa, en qué fase están y qué tareas faltan. Se hizo en equipo.

**Tecnologías:** Java 17, Spring Boot 3.3, Spring Security con JWT, MySQL, JavaScript y Bootstrap.

## Objetivo

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Iniciar sesión | [AuthService.java](api/src/main/java/utez/edu/mx/SistemaCDS/modules/auth/AuthService.java#L30) y [login.js](cliente/src/js/login.js) | Cumple parcialmente |
| Responder con un error 401 si no hay sesión | [SecurityConfig.java](api/src/main/java/utez/edu/mx/SistemaCDS/utils/security/SecurityConfig.java#L27) y [error401.html](cliente/src/view/error401.html) | Cumple parcialmente |
| Mostrar a cada rol solo sus vistas | [login.js](cliente/src/js/login.js#L32) | Cumple |
| Registrar empleados con nombre, correo y estado | [EmployeeService.java](api/src/main/java/utez/edu/mx/SistemaCDS/modules/employee/EmployeeService.java#L126) | Cumple parcialmente |
| Formar cada equipo con un responsable de proyecto, uno de desarrollo y cuatro analistas | [ProjectService.java](api/src/main/java/utez/edu/mx/SistemaCDS/modules/project/ProjectService.java#L253), líneas 253 a 340 | Cumple parcialmente |
| No asignar a dos proyectos a responsables de desarrollo ni analistas | [ProjectService.java](api/src/main/java/utez/edu/mx/SistemaCDS/modules/project/ProjectService.java#L271), líneas 271 a 281 | Cumple |
| Avanzar de fase solo si se terminaron sus tareas | [ProjectService.java](api/src/main/java/utez/edu/mx/SistemaCDS/modules/project/ProjectService.java#L184), líneas 184 a 248 | Cumple |
| Terminar el proyecto al completar las cinco fases y liberar al equipo | [ProjectService.java](api/src/main/java/utez/edu/mx/SistemaCDS/modules/project/ProjectService.java#L344), líneas 344 a 404 | Cumple parcialmente |
| Al menos cuatro meses entre inicio y término | | No cumple |
| Que el analista vea el estado y las tareas de su proyecto | [analista.js](cliente/src/js/ad/analista.js) | Cumple |

## Cómo funciona

### Roles

| Rol | En el código | Qué hace |
|---|---|---|
| Administrador | `MASTER` | Registra empleados y proyectos, y forma los equipos |
| Responsable de proyecto | `RAPE` | Consulta los proyectos y los termina |
| Responsable de desarrollo | `RD` | Registra las tareas y cambia de fase |
| Analista programador | `AP` | Consulta su proyecto y marca sus tareas como terminadas |

### Recorrido de un proyecto

```mermaid
flowchart LR
    A["MASTER crea<br>el proyecto"] --> B["MASTER asigna<br>al equipo"]
    B --> C["RD registra<br>tareas de la fase"]
    C --> D["AP termina<br>las tareas"]
    D --> E{"¿Última<br>fase?"}
    E -->|No| F["RD pasa a la<br>siguiente fase"]
    F --> C
    E -->|Sí| G["RAPE termina<br>el proyecto"]
    G --> H["El equipo<br>queda libre"]
```

Las fases son Inicio, Planeación, Ejecución, Control y Cierre. No se pueden saltar ni repetir.

### Datos

```mermaid
erDiagram
    ROL ||--o{ EMPLOYEE : define
    EMPLOYEE }o--o{ PROJECT : participa
    PROJECT }o--o{ PHASE : ha_pasado_por
    PROJECT ||--o{ TASK : tiene
    PHASE ||--o{ TASK : agrupa
    EMPLOYEE {
        bigint id PK
        varchar name
        varchar email
        varchar username
        varchar password
        bit status
        int id_rol FK
    }
    PROJECT {
        bigint id PK
        varchar name
        varchar identifier
        varchar start_date
        varchar end_date
        bit status
    }
    TASK {
        bigint id PK
        varchar name
        bit status
        bigint id_project FK
        int id_phase FK
    }
```

Cada fase alcanzada se agrega a la lista del proyecto. La última de la lista es la fase actual.

### Las pantallas

![Inicio de sesión con usuario y contraseña](imagenes/01-inicio-de-sesion.webp)

El administrador ve los proyectos, su fase y su responsable:

![Tabla de proyectos con la fase actual y los botones Editar y Ver más](imagenes/02-proyectos.webp)

Al asignar el equipo, la página pide los cuatro analistas:

![Ventana para elegir responsable de proyecto, responsable de desarrollo y cuatro analistas](imagenes/03-asignar-equipo.webp)

También administra a los empleados y puede desactivarlos:

![Tabla de usuarios con rol, proyectos asignados y estado](imagenes/04-usuarios.webp)

El responsable de desarrollo registra tareas. El botón para cambiar de fase está bloqueado mientras haya alguna pendiente:

![Tareas de la fase de planeación y botón para pasar a la siguiente fase](imagenes/05-tareas-de-la-fase.webp)

El analista marca sus tareas como terminadas:

![Lista de tareas del analista con una casilla por tarea](imagenes/06-tareas-del-analista.webp)

### Rutas

Todas requieren el token, excepto `/auth`.

| Ruta | Qué hace | Rol |
|---|---|---|
| `POST /auth` | Inicia sesión y devuelve el token, el id y el rol | |
| `GET`, `POST` y `PUT /api/employee` | Consulta, registra y actualiza empleados | `MASTER` |
| `GET /api/employee/availables` | Lista a quienes pueden asignarse | `MASTER` |
| `PUT /api/employee/status/{id}` | Activa o desactiva | `MASTER` |
| `GET /api/project` | Lista los proyectos | `MASTER`, `RAPE` |
| `GET /api/project/employee/{id}` | Busca el proyecto de una persona | `RD`, `AP` |
| `POST` y `PUT /api/project` | Registra y actualiza proyectos | `MASTER` |
| `PUT /api/project/employees` | Asigna al equipo | `MASTER` |
| `PUT /api/project/phases` | Pasa a la siguiente fase | `MASTER`, `RD` |
| `PUT /api/project/changestatus/{id}` | Termina o reabre el proyecto | `RAPE` |
| `POST /api/task/byphase` | Lista las tareas de una fase | `RD`, `AP` |
| `POST` y `PUT /api/task` | Registra y actualiza tareas | `RD` |
| `PUT /api/task/changesstatus/{id}` | Termina o reabre una tarea | `AP` |

## Ejecución

Necesitas Java 17, [Maven](https://maven.apache.org/download.cgi) y MySQL.

1. Ejecuta las dos primeras instrucciones de [datos.sql](datos.sql) para crear la base.

2. Entra a la carpeta `api`, copia [.env.example](api/.env.example) con el nombre `.env` y escribe tus datos.

   | Variable | Qué debe tener |
   |---|---|
   | `DB_URL` | Dirección de la base, como `jdbc:mysql://localhost:3306/sistema_cds` |
   | `DB_USER` | Tu usuario de MySQL |
   | `DB_PASSWORD` | La contraseña de ese usuario |
   | `JWT_SECRET` | Clave para firmar los tokens. Se genera con `openssl rand -base64 32` |

3. Inicia la API en el puerto 8080. Las tablas se crean solas.

   ```bash
   mvn spring-boot:run
   ```

4. Ejecuta el resto de [datos.sql](datos.sql) para agregar las fases, los roles y los usuarios de prueba.

5. Abre [index.html](cliente/index.html). Entra con uno de estos usuarios; la contraseña de todos es `hola123`:

   | Usuario | Rol |
   |---|---|
   | `ana` | Administradora |
   | `luis` | Responsable de proyecto |
   | `sofia` | Responsable de desarrollo |
   | `eva`, `hugo`, `marta`, `ivan`, `rosa` | Analistas |

También puedes importar la [colección de Postman](proyectos.postman_collection.json).

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Los cuatro roles pueden completar el recorrido de un proyecto desde la página. Faltan los cuatro meses mínimos y hay operaciones de eliminación sin proteger.
**Comprobado con:** la API con MySQL y la página en el navegador, con los cuatro roles. También se probaron peticiones sin token, con un rol distinto y fuera de orden.

### Lo que está bien

- Las reglas de las fases están en el servidor: no se puede saltar una ni avanzar con tareas pendientes.
- Al terminar un proyecto, el equipo queda disponible de inmediato.
- Los DTO evitan devolver el usuario y la contraseña de los empleados.
- Cada vista revisa el rol y redirige a una página de error si no corresponde. Aunque alguien cambie el rol guardado en el navegador, la API responde 403.
- Desactivar a un empleado conserva sus datos, en lugar de borrarlos.

### Errores y cómo corregirlos

> **Cualquier usuario puede eliminar empleados, proyectos y tareas.** [EmployeeController.java](api/src/main/java/utez/edu/mx/SistemaCDS/modules/employee/EmployeeController.java#L57), línea 57; [ProjectController.java](api/src/main/java/utez/edu/mx/SistemaCDS/modules/project/ProjectController.java#L63), línea 63, y [TaskController.java](api/src/main/java/utez/edu/mx/SistemaCDS/modules/task/TaskController.java#L57), línea 57.
> **Por qué está mal:** a estas tres rutas les falta `@Secured`. En la prueba, un analista eliminó a un empleado y un proyecto.
> **Cómo mejorarlo:** agregar `@Secured("ROLE_MASTER")` en empleados y proyectos, y `@Secured("ROLE_RD")` en tareas.

> **Un proyecto puede terminarse en cualquier fase y sin los cuatro meses.** [ProjectService.java](api/src/main/java/utez/edu/mx/SistemaCDS/modules/project/ProjectService.java#L344), líneas 344 a 387.
> **Por qué está mal:** la página oculta el botón hasta la fase de Cierre, pero la API acepta la petición desde Inicio. Tampoco compara las fechas: un proyecto puede empezar y terminar el mismo día.
> **Cómo mejorarlo:** comprobar las dos condiciones antes de terminarlo:
>
> ```java
> if (!found.isStatus()) {
>     if (found.getPhases().size() < 5) {
>         return customResponseEntity.get400Response("Faltan fases por completar");
>     }
>     LocalDate inicio = LocalDate.parse(found.getStartDate());
>     if (LocalDate.now().isBefore(inicio.plusMonths(4))) {
>         return customResponseEntity.get400Response("Deben pasar al menos 4 meses");
>     }
> }
> ```

> **Las contraseñas se guardan como texto.** [EmployeeRepository.java](api/src/main/java/utez/edu/mx/SistemaCDS/modules/employee/EmployeeRepository.java#L19), líneas 19 a 26.
> **Por qué está mal:** quien vea la base de datos conoce todas. MySQL las compara sin distinguir mayúsculas, así que "HOLA123" también funciona.
> **Cómo mejorarlo:** cifrarlas con BCrypt, como se explica en la [guía](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#13-contraseñas).

> **Un empleado desactivado puede entrar.** [AuthService.java](api/src/main/java/utez/edu/mx/SistemaCDS/modules/auth/AuthService.java#L35), líneas 35 a 37.
> **Por qué está mal:** solo revisa el usuario y la contraseña, no el estado.
> **Cómo mejorarlo:** `if (found == null || !found.isStatus())`.

> **El equipo no puede completarse en dos pasos y la API acepta equipos incompletos.** [ProjectService.java](api/src/main/java/utez/edu/mx/SistemaCDS/modules/project/ProjectService.java#L271), líneas 271 a 312.
> **Por qué está mal:** al volver a asignar, el propio proyecto cuenta como pendiente y se rechaza a quienes ya estaban. La página sí exige a los seis, pero la API guarda un equipo de una sola persona. Además, rechaza a un responsable de proyecto que ya tenga otro, aunque los requisitos solo limitan a los otros dos roles.
> **Cómo mejorarlo:** ignorar el proyecto actual y a los responsables de proyecto:
>
> ```java
> boolean ocupado = projectsOfEmployee.stream()
>         .anyMatch(p -> p.getId() != found.getId());
> if (ocupado && !employee.getRol().getName().equals("ROLE_RAPE")) {
>     message = employee.getName() + " tiene un proyecto sin terminar";
>     error = true;
> }
> ```
>
> Después del conteo, comprobar que haya 1, 1 y 4.

> **Sin sesión, la API responde 403 y no 401.** [SecurityConfig.java](api/src/main/java/utez/edu/mx/SistemaCDS/utils/security/SecurityConfig.java#L27), líneas 27 a 31.
> **Por qué está mal:** el requisito pide 401. La página sí muestra ese error, pero los servicios responden 403, igual que cuando falta un permiso.
> **Cómo mejorarlo:** configurar un `authenticationEntryPoint` que responda 401 y permitir la ruta `/error`.

> **Los formularios recargan la página.** [rdTareas.js](cliente/src/js/rd/rdTareas.js#L144), líneas 144 y 180, y los formularios de [gestiondeProyectos.js](cliente/src/js/master/gestiondeProyectos.js#L105) y [gestiondeUsuarios.js](cliente/src/js/master/gestiondeUsuarios.js#L31).
> **Por qué está mal:** el navegador envía el formulario de la forma tradicional al mismo tiempo que `fetch`. Los datos aparecen en la dirección, como `?taskName=…`, y al crear un usuario también aparecería su contraseña.
> **Cómo mejorarlo:** empezar la función con `event.preventDefault();`.

> **Al cambiar de fase se siguen viendo las tareas anteriores.** [rdTareas.js](cliente/src/js/rd/rdTareas.js#L235), líneas 235 a 242, y línea 38.
> **Por qué está mal:** usa una variable `form` que no existe, y el error detiene la función antes de actualizar la tabla. Además, cuando la fase no tiene tareas la respuesta no incluye `data`.
> **Cómo mejorarlo:** quitar `form.reset()`, volver a consultar el proyecto y leer la lista con `tasks = response.data?.tasks ?? [];`.

> **Dos peticiones pueden mezclar sus respuestas.** [CustomResponseEntity.java](api/src/main/java/utez/edu/mx/SistemaCDS/utils/CustomResponseEntity.java#L13), línea 13.
> **Por qué está mal:** `body` es un atributo compartido por todas las peticiones. Una puede recibir los datos de otra, incluido su token.
> **Cómo mejorarlo:** declararlo dentro de cada método.

### Mejoras opcionales

- Actualizar a un empleado exige volver a enviar la contraseña. Se puede conservar la que ya tenía.
- Reabrir un proyecto lo deja sin equipo. La página debería pedir uno nuevo.
- Registrar responde HTTP 200 con el código 201 en el cuerpo.
- Guardar las fechas con el tipo `LocalDate`, no como texto.
- El formulario "Cambiar contraseña" no tiene una función que lo atienda.
- `rd.js` y `rapeInicio.html` no se usan; la vista del responsable de proyecto dice "Responsable de Desarrollo".

Se probó una versión con los permisos, las reglas para terminar y asignar, y los formularios corregidos. Los resultados fueron los esperados.

### Configuración modificada

- Los datos de conexión y la clave de los tokens se leen del archivo `.env`.
- Los usuarios de prueba usan nombres y correos inventados.
- El logotipo se reemplazó por uno propio.
- Bootstrap se carga desde internet, en lugar de una copia local.

## Conceptos para repasar

- [Autenticación con JWT](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#12-autenticación-con-jwt) y [permisos](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#14-permisos)
- [Relaciones entre entidades](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#5-relaciones)
- [DTO](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#10-dto)

[Volver a la materia](../README.md)
