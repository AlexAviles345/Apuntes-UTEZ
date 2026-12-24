# Sistema de Gestión de Citas

Aplicación web para que los alumnos agenden citas en Servicios Escolares, suban sus documentos y sepan si fueron aprobados antes de presentarse. Es un proyecto de equipo hecho con Java, JSP y MySQL.

![Formulario para agendar: trámite, calendario con días disponibles, hora y documentos](imagenes/01-agendar.webp)

## Objetivo

Los trámites se pedían en persona y obligaban a ir dos o más veces a la ventanilla. El sistema debía llevar la solicitud y la revisión de documentos a internet.

| Requisito | Estado | Qué pasó |
|---|---|---|
| Registro de usuarios | Cumple parcialmente | Funciona, pero rechaza nombres con acentos y no compara las dos contraseñas |
| Inicio de sesión solo para cuentas activas | Cumple parcialmente | Un alumno inactivo sí puede entrar |
| Editar o eliminar la cuenta propia | Cumple parcialmente | Solo se puede cambiar la contraseña |
| Administrar cuentas del personal | Cumple parcialmente | Alta, edición, búsqueda y baja funcionan. Falta limitar quién las usa |
| Agendar según la disponibilidad | Cumple parcialmente | El calendario ofrece horas ya ocupadas |
| Consultar el historial | Cumple parcialmente | Muestra todas las citas, sin filtro por fecha |
| Asignar citas al personal | No cumple | El administrador asigna personas a ventanillas, no citas |
| Validar documentos en PDF | Cumple parcialmente | Se aprueban o rechazan, pero se acepta cualquier archivo |
| Bloquear la cuenta después de tres intentos | No cumple | No hay límite |
| Paginar las listas | No cumple | Muestran todos los registros |
| Adaptarse a teléfonos | Cumple parcialmente | Se cortan el calendario y la pantalla de validación |

## Qué puede hacer cada rol

| Rol | Pantallas |
|---|---|
| Alumno | Crear su cuenta, agendar, ver o cancelar citas pendientes, volver a subir documentos, subir el comprobante de pago y consultar su historial |
| Personal | Ver las citas de su ventanilla, revisar documentos y comprobantes, y consultar el historial |
| Administrador | Dar de alta, editar, buscar y dar de baja al personal. Buscar alumnos y cambiar su estado académico |

![Lista de citas pendientes con los botones Ver más y Cancelar cita](imagenes/02-citas-pendientes.webp)

![Pantalla del personal para aprobar o rechazar los documentos de una cita](imagenes/03-validar-documentos.webp)

![Lista del personal con su ventanilla y los botones para modificar o eliminar](imagenes/04-gestion-del-personal.webp)

## Cómo funciona

### Capas

| Capa | Dónde está | Tarea |
|---|---|---|
| Vista | [views](Gestion_Citas/src/main/webapp/views), [js](Gestion_Citas/src/main/webapp/js) y [css](Gestion_Citas/src/main/webapp/css) | Mostrar datos y formularios |
| Controlador | [controllers](Gestion_Citas/src/main/java/com/utez/edu/gestion_citas/controllers), 25 servlets | Leer la petición y decidir qué sigue |
| Modelo | [models](Gestion_Citas/src/main/java/com/utez/edu/gestion_citas/models) | Representar usuarios, citas, trámites y ventanillas |
| Datos | [dao](Gestion_Citas/src/main/java/com/utez/edu/gestion_citas/dao) y [MySQLConnection.java](Gestion_Citas/src/main/java/com/utez/edu/gestion_citas/utils/MySQLConnection.java) | Ejecutar el SQL |

### Recorrido de una cita

```mermaid
sequenceDiagram
    actor A as Alumno
    participant S as Sistema
    actor P as Personal
    A->>S: elige trámite, día y hora, y sube sus documentos
    S-->>A: cita en proceso, documentos por revisar
    A->>S: sube el comprobante de pago
    P->>S: revisa documentos y comprobante
    alt Todo es correcto
        S-->>A: documentos aprobados
    else Falta algo
        S-->>A: documentos rechazados y el motivo
        A->>S: vuelve a subirlos
    end
```

Los documentos y el pago tienen cada uno su propio estado: `Por revisar`, `Aprobados` o `Rechazados`. La pantalla los combina en un solo aviso, y si no coinciden muestra `PENDIENTES`.

### Base de datos

```mermaid
erDiagram
    tipo_usuario ||--o{ usuario : clasifica
    carrera |o--o{ usuario : cursa
    usuario |o--o{ ventanilla : atiende
    usuario ||--o{ cita : agenda
    usuario ||--o| codigo_recuperacion : solicita
    ventanilla ||--o{ cita : recibe
    tramite ||--o{ cita : motiva
    estatus_cita ||--o{ cita : "estado de la cita"
    estatus_documento ||--o{ cita : "estado de documentos y pago"
    cita ||--o{ documento_estudiante : incluye
    tramite ||--o{ tramite_has_documento_requerido : pide
    documento_requerido ||--o{ tramite_has_documento_requerido : aparece
    usuario {
        int id_usuario PK
        varchar matricula
        varchar nombre
        varchar correo_electronico UK
        varchar contraseña "hash SHA-256"
        int id_tipo_usuario FK
        int id_carrera FK
        tinyint estado "0 inactivo, 1 activo, 2 por validar"
    }
    ventanilla {
        int numero_ventanilla PK
        time hora_inicio_servicio
        time hora_fin_servicio
        int id_administrador FK
    }
    cita {
        int id_cita PK
        int id_tramite FK
        int id_usuario FK
        int ventanilla_numero_ventanilla FK
        date fecha_cita
        time hora_cita
        tinyint id_estatus_cita FK
        tinyint id_estatus_documento FK
        tinyint pago_cita FK
    }
    documento_estudiante {
        int id_documento PK
        int id_tipo_documento "0 documento, 1 comprobante"
        varchar nombre_documento
        varchar direccion
        int id_cita FK
    }
    codigo_recuperacion {
        int id_codigo PK
        int id_usuario FK
        datetime fecha_codigo
        int codigo
    }
```

Hay una tabla más, `ventanilla_audit`. El trigger `update_after_ventanilla` anota ahí quién atendía cada ventanilla y quién la atiende ahora. El procedimiento `listStaffAppointment` devuelve las citas de una persona según su estado.

El modelo se puede abrir en MySQL Workbench: [Modelo relacional - Gestion de citas3.mwb](Gestion_Citas/src/main/webapp/BD/Modelo%20relacional/Modelo%20relacional%20-%20Gestion%20de%20citas3.mwb).

## Configuración y ejecución

Necesitas Java 11 o posterior, MySQL 8 y **Tomcat 10.1**. Las pantallas cargan Bootstrap, los iconos y el calendario desde internet.

1. En MySQL, ejecuta en este orden: [DDL](Gestion_Citas/src/main/webapp/BD/Codigo%20sql/DDL%20sistema_gestion_citas%20UTEZ.sql), [DML](Gestion_Citas/src/main/webapp/BD/Codigo%20sql/DML%20sistema_gestion_citas%20UTEZ.sql) y [procedimientos y triggers](Gestion_Citas/src/main/webapp/BD/Codigo%20sql/Procedimientos%20almacenados%2C%20triggers%20y%20events.sql).
2. En `Gestion_Citas/src/main/resources`, copia [db_connection.properties.example](Gestion_Citas/src/main/resources/db_connection.properties.example) como `db_connection.properties` y escribe tus datos.
3. Opcional: define las variables de [.env.example](Gestion_Citas/.env.example) para enviar correos.
4. Dentro de `Gestion_Citas`, genera el WAR con `./mvnw package`, o `mvnw.cmd package` en Windows.
5. Copia `target/Gestion_Citas-1.0-SNAPSHOT.war` a la carpeta `webapps` de Tomcat como `Gestion_Citas_war.war`.
6. Abre `http://localhost:8080/Gestion_Citas_war/`.

Cuentas de ejemplo, todas con la contraseña `Ejemplo123`:

| Rol | Correo |
|---|---|
| Administrador | `admin@example.com` |
| Personal | `personal01@example.com` |
| Alumno | `alumno01@example.com` |

Sin el paso 3, el código para recuperar una cuenta se consulta en la tabla `codigo_recuperacion`. Los datos son inventados y los logotipos son genéricos. La opción **Manual de usuario** no abre nada porque los manuales no se incluyen.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. El recorrido completo funciona: crear cuenta, agendar, subir documentos y validarlos. Faltan los permisos por rol y la disponibilidad real, así que no debe publicarse en internet sin corregir la sección de seguridad.
**Comprobado con:** ejecución en Tomcat 10.1 y MySQL 8.0, y Chrome para las pantallas. El correo se probó con un servidor local. Las correcciones marcadas con ✔ también se probaron.

| Prueba | Resultado |
|---|---|
| Entrar con los tres roles y abrir sus pantallas | Correcto |
| Crear cuenta y recibir el correo de bienvenida | Correcto |
| Agendar, subir el pago y validar | Correcto |
| Cambiar la contraseña conociendo solo el correo de la persona | **Se puede** |
| Dar de alta personal sin iniciar sesión | **Se crea la cuenta**, aunque la página responde error 500 |
| Un alumno abre la gestión del personal | **Ve la lista** |
| Subir un `.jsp` como documento | **El servidor lo ejecuta** |
| Dos citas en la misma ventanilla, día y hora | **Se guardan las dos** |
| Agendar en 2020 o un domingo a las 3:00 | **Se guarda** |
| Agendar en una instalación sin citas | **Imposible**, todo aparece sin disponibilidad |

### Lo que está bien

- Las capas están separadas: las vistas no tienen SQL y cada tabla importante tiene su DAO.
- Todas las consultas usan parámetros `?`. No hay inyección SQL.
- Las conexiones se cierran solas con `try-with-resources`.
- La base está normalizada, con llaves foráneas y catálogos para los estados.
- El trigger deja un historial de cambios de ventanilla sin que la aplicación tenga que acordarse.
- Al dar de baja al personal se conserva su registro con `estado = 0`, así no se pierde el historial de citas.

### Errores de seguridad

> **Se puede cambiar la contraseña de otra persona sin el código.** ✔ [UsuarioRecuperarCuenta1Servlet.java](Gestion_Citas/src/main/java/com/utez/edu/gestion_citas/controllers/UsuarioRecuperarCuenta1Servlet.java), línea 65, y [UsuarioRecuperarCuenta3Servlet.java](Gestion_Citas/src/main/java/com/utez/edu/gestion_citas/controllers/UsuarioRecuperarCuenta3Servlet.java), línea 45.
> **Por qué está mal:** el paso 1 guarda a la persona en la sesión y el paso 3 solo revisa que exista. Quien escribe un correo ajeno y salta al paso 3 se queda con la cuenta, incluida la del administrador. Además, el código nunca vence y se puede intentar sin límite.
> **Cómo mejorarlo:** que el paso 2 deje constancia de que el código fue correcto y que el paso 3 la exija.
>
> ```java
> // Paso 2, cuando el código coincide. No se guarda "user": todavía no inicia sesión.
> sessionApoyo.setAttribute("codigoValidado", true);
>
> // Paso 3, al inicio de doPost
> if (sessionApoyo == null || sessionApoyo.getAttribute("codigoValidado") == null) {
>     response.sendRedirect(request.getContextPath() + "/recover-account-1");
>     return;
> }
> ```
>
> El paso 1 debe borrar `codigoValidado`, para que un código no sirva con otro correo. Para que venza, se agrega a la consulta `AND fecha_codigo > NOW() - INTERVAL 15 MINUTE`.

> **Los roles no se comprueban en el servidor.** ✔ Todos los servlets de administración y de personal. Por ejemplo, [AdminAgregarPersonalServlet.java](Gestion_Citas/src/main/java/com/utez/edu/gestion_citas/controllers/AdminAgregarPersonalServlet.java), líneas 30 y 50.
> **Por qué está mal:** ocultar una opción del menú no la protege. Los `doGet` solo revisan que haya sesión, y varios `doPost` ni eso: sin entrar al sistema se puede crear personal, cambiar el estado de un alumno o aprobar documentos.
> **Cómo mejorarlo:** un filtro que revise el rol antes de llegar a cualquier servlet.
>
> ```java
> @WebFilter("/*")
> public class FiltroDeAcceso implements Filter {
>     private static final Map<String, Set<String>> ROLES = Map.of(
>             "/add-personnel", Set.of("admin"),
>             "/personnel-validate-document", Set.of("personal"),
>             "/schedule-appointment", Set.of("alumno")); // y el resto de rutas privadas
>
>     @Override
>     public void doFilter(ServletRequest rq, ServletResponse rs, FilterChain cadena)
>             throws IOException, ServletException {
>         HttpServletRequest peticion = (HttpServletRequest) rq;
>         HttpServletResponse respuesta = (HttpServletResponse) rs;
>         Set<String> permitidos = ROLES.get(peticion.getServletPath());
>
>         if (permitidos != null) {
>             HttpSession sesion = peticion.getSession(false);
>             UsuarioBean usuario = sesion == null ? null : (UsuarioBean) sesion.getAttribute("user");
>             if (usuario == null) {
>                 respuesta.sendRedirect(peticion.getContextPath() + "/index.jsp");
>                 return;
>             }
>             if (!permitidos.contains(usuario.getTipo_usuario())) {
>                 respuesta.sendError(HttpServletResponse.SC_FORBIDDEN);
>                 return;
>             }
>         }
>         cadena.doFilter(rq, rs);
>     }
> }
> ```
>
> `Map.of` admite hasta 10 rutas. Con más, se usa `Map.ofEntries`.

> **Subir un documento permite ejecutar código en el servidor.** ✔ [UsuarioAgendarCitaServlet.java](Gestion_Citas/src/main/java/com/utez/edu/gestion_citas/controllers/UsuarioAgendarCitaServlet.java), líneas 107 a 130, y el mismo bloque en `AlumnoCitaPendienteServlet`.
> **Por qué está mal:** `accept=".pdf"` solo es una sugerencia para el navegador. El archivo se guarda dentro de la aplicación publicada: una JSP se ejecuta al abrir su dirección, y los documentos personales quedan visibles para quien tenga el enlace, sin iniciar sesión.
> **Cómo mejorarlo:** revisar el contenido y que el servidor elija el nombre.
>
> ```java
> private static boolean esPdf(Part parte) throws IOException {
>     try (InputStream in = parte.getInputStream()) {
>         return new String(in.readNBytes(5), StandardCharsets.US_ASCII).equals("%PDF-");
>     }
> }
>
> String guardado = UUID.randomUUID() + ".pdf";
> ```
>
> Los archivos deben ir a una carpeta fuera de `webapps` y entregarse con un servlet que revise de quién son. El tamaño se limita con `@MultipartConfig(maxFileSize = 5 * 1024 * 1024)`.

> **La contraseña viaja en la dirección.** ✔ [UsuarioCrearCuentaServlet.java](Gestion_Citas/src/main/java/com/utez/edu/gestion_citas/controllers/UsuarioCrearCuentaServlet.java), línea 79, y `UsuarioRecuperarCuenta3Servlet.java`, línea 61.
> **Por qué está mal:** al terminar redirige a `/user-login?email=...&password=...`. La contraseña queda en el historial del navegador y en los registros del servidor. Ese acceso por `GET` tampoco revisa si la persona fue dada de baja, así que el personal eliminado todavía puede entrar.
> **Cómo mejorarlo:** iniciar la sesión ahí mismo y borrar `doGet` de [UsuarioIniciarSesionServlet.java](Gestion_Citas/src/main/java/com/utez/edu/gestion_citas/controllers/UsuarioIniciarSesionServlet.java).
>
> ```java
> session.setAttribute("user", usuarioDAO.getUserByEmailAndPassword(correo, contrasena));
> response.sendRedirect(request.getContextPath() + "/user-profile");
> ```

> **Un alumno puede tocar las citas de otro.** ✔ `UsuarioAgendarCitaServlet.java`, línea 86, y [AlumnoCancelarCitaServlet.java](Gestion_Citas/src/main/java/com/utez/edu/gestion_citas/controllers/AlumnoCancelarCitaServlet.java), línea 39.
> **Por qué está mal:** el `id_user` llega de un campo oculto que se puede editar, y cancelar solo pide el número de la cita. Además cancela con `GET`, así que basta con abrir un enlace.
> **Cómo mejorarlo:** tomar a la persona de la sesión, `((UsuarioBean) session.getAttribute("user")).getId_usuario()`, y cancelar por `POST` con `UPDATE cita SET id_estatus_cita = 1 WHERE id_cita = ? AND id_usuario = ?`. Se probó la parte de agendar.

> **Las pantallas ejecutan el HTML que escriben los usuarios.** [gestionDeAlumnos.jsp](Gestion_Citas/src/main/webapp/views/Admin/gestionDeAlumnos.jsp), línea 92, y las demás vistas que usan `<%= %>`.
> **Por qué está mal:** el formulario valida el nombre con JavaScript, pero una petición directa se lo salta. Un nombre con `<img src=x onerror=...>` se ejecuta en el navegador del administrador. Es un ataque **XSS**.
> **Cómo mejorarlo:** recorrer las listas con `<c:forEach>` y mostrar cada dato con `<c:out>`, de la [biblioteca JSTL](../../Aplicaciones-web/Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#6-seguridad-básica). También hay que repetir las validaciones en el servlet.

> **La base de datos de ejemplo se puede descargar.** Carpeta [BD](Gestion_Citas/src/main/webapp/BD).
> **Por qué está mal:** todo lo que está en `webapp` se publica, menos `WEB-INF` y `META-INF`. Cualquiera puede abrir el `.sql` con los usuarios y sus contraseñas.
> **Cómo mejorarlo:** mover `BD` fuera de `src/main/webapp`.

### Errores de funcionamiento

> **El calendario no conoce la disponibilidad.** ✔ [agendarCita.jsp](Gestion_Citas/src/main/webapp/views/Alumno/agendarCita.jsp), líneas 88, 106, 135, 207 y 212.
> **Por qué está mal:** falla en cuatro cosas.
>
> - Busca `2026-12-29 09:00:00` dentro de una lista que solo tiene horas, `09:00:00`. Nunca coincide, así que ofrece horas ocupadas.
> - El horario de atención sale de las citas que ya existen. Sin citas, todos los días dicen `Sin disponibilidad` y nadie puede agendar la primera.
> - Solo calcula el mes actual. En los demás meses acepta cualquier día, incluso pasado.
> - Siempre asigna la primera ventanilla de la lista, aunque a esa hora ya haya cerrado.
>
> **Cómo mejorarlo:** enviar a la vista las ventanillas con `VentanillaDAO.getAllVentanillas()`, que ya existe y no se usa, y buscar una libre.
>
> ```js
> function ventanillaLibre(fecha, hora) {
>     return ventanillas.find(v => hora >= v.inicio && hora < v.fin &&
>         !citas.some(c => c.fecha === fecha && c.hora === hora && c.ventanilla === v.numero));
> }
> ```
>
> ![Calendario con todos los días futuros marcados sin disponibilidad](imagenes/05-sin-disponibilidad.webp)

> **Dos personas pueden quedar con la misma cita.** ✔ `UsuarioAgendarCitaServlet.java`, línea 93.
> **Por qué está mal:** el servidor confía en lo que calculó el navegador e ignora si `agendarCita` falló. Aunque el calendario se corrija, dos personas pueden confirmar al mismo tiempo.
> **Cómo mejorarlo:** que la base de datos lo impida. La columna queda en `NULL` al cancelar, y así la hora se libera.
>
> ```sql
> ALTER TABLE cita
>     ADD COLUMN ocupa_horario TINYINT AS (IF(id_estatus_cita = 1, NULL, 1)) STORED,
>     ADD UNIQUE KEY uq_horario (ventanilla_numero_ventanilla, fecha_cita, hora_cita, ocupa_horario);
> ```
>
> ```java
> if (!citaDAO.agendarCita(cita)) {
>     response.sendRedirect(request.getContextPath() + "/schedule-appointment?alerta=horarioOcupado");
>     return;
> }
> ```
>
> El servlet también debe rechazar fechas pasadas y horas fuera de servicio.

> **Se pierde el primer documento de cada trámite.** ✔ [TramiteDAO.java](Gestion_Citas/src/main/java/com/utez/edu/gestion_citas/dao/TramiteDAO.java), líneas 57 a 65.
> **Por qué está mal:** cuando cambia el trámite, el código guarda el anterior y prepara las listas, pero no agrega el documento de la fila que está leyendo. «Constancia de trámite de titulación» pide dos documentos y solo aparece uno. No se nota porque la pantalla todavía no muestra esa lista.
> **Cómo mejorarlo:** agregar el documento después del `if/else`, para que se haga en todos los casos.
>
> ```java
> if (id_tramite != rs.getInt("id_tramite")) {
>     tramites.add(new TramiteBean(id_tramite, tipo_tramite, id_documentos, documentos));
>     id_documentos = new ArrayList<>();
>     documentos = new ArrayList<>();
>     id_tramite = rs.getInt("id_tramite");
>     tipo_tramite = rs.getString("tipo_tramite");
> }
> if (rs.getString("nombre_documento") != null) {
>     id_documentos.add(rs.getInt("id_documento_requerido"));
>     documentos.add(rs.getString("nombre_documento"));
> }
> ```

> **Un administrador puede modificar a la persona equivocada.** [AdminModificarPersonalServlet.java](Gestion_Citas/src/main/java/com/utez/edu/gestion_citas/controllers/AdminModificarPersonalServlet.java), líneas 20 y 43.
> **Por qué está mal:** `empleadoDatosAntiguos` es un atributo del servlet y Tomcat usa **un solo objeto** para todos. Si dos administradores abren empleados distintos, o uno abre dos pestañas, los cambios se guardan en el último que se abrió. En la prueba, los datos de una persona reemplazaron a los de otra.
> **Cómo mejorarlo:** enviar `id_empleado` en un campo oculto y consultar los datos anteriores dentro de `doPost`, en una variable local.

> **La validación del personal falla en dos casos.** ✔ [PersonalValidarDocumentoServlet.java](Gestion_Citas/src/main/java/com/utez/edu/gestion_citas/controllers/PersonalValidarDocumentoServlet.java), líneas 53 a 58 y 73.
> **Por qué está mal:** `getParameter("voucher") + "s"` nunca es `null`: si no se elige nada vale `"nulls"` y el pago se rechaza solo. Y al borrar de la lista mientras se recorre por índice se salta el siguiente elemento, así que el segundo comprobante aparece entre los documentos.
> **Cómo mejorarlo:**
>
> ```java
> String desicionVoucher = request.getParameter("voucher");
>
> for (DocumentoEstudianteBean documento : documentos) {
>     if (documento.getId_tipo_documento() == 1) vouchers.add(documento);
> }
> documentos.removeAll(vouchers);
> ```

> **Los formularios rechazan datos válidos y aceptan otros que no lo son.** ✔ [js_crearCuenta.js](Gestion_Citas/src/main/webapp/js/js_crearCuenta.js), línea 102, y [js_modificarPersonal.js](Gestion_Citas/src/main/webapp/js/Admin/js_modificarPersonal.js), líneas 156 y 176.
> **Por qué está mal:**
>
> - «José» no puede registrarse: la expresión no incluye acentos ni ñ.
> - Al crear la cuenta no se comparan las dos contraseñas.
> - Para cambiar la ventanilla de un empleado hay que escribirle una contraseña nueva y tener dos apellidos.
> - En el alta de personal, `validateInputs` está escrita pero nunca se llama.
>
> **Cómo mejorarlo:** usar `/^[\p{L}\s'-]+$/u`, que acepta cualquier letra, comparar ambas contraseñas y validar los campos opcionales solo si tienen texto. Se probó la expresión.

> **La búsqueda de personal muestra a quien fue dado de baja y omite a otros.** ✔ [UsuarioDAO.java](Gestion_Citas/src/main/java/com/utez/edu/gestion_citas/dao/UsuarioDAO.java), líneas 47 a 51.
> **Por qué está mal:** falta filtrar por `estado`. Además, `CONCAT` devuelve `NULL` si falta el apellido materno, y esa persona nunca aparece.
> **Cómo mejorarlo:** `COALESCE(u.apellido_materno, '')` dentro del `CONCAT` y `AND u.estado = 1` al final.

> **Si falla un archivo, la página queda en blanco y la cita ya existe.** `UsuarioAgendarCitaServlet.java`, líneas 93 y 142.
> **Por qué está mal:** la cita se guarda antes que los documentos y el error solo se escribe en la consola. Pasa si dos archivos con el mismo nombre llegan en el mismo segundo. Con nombres de más de 50 caracteres es peor: avisa que todo salió bien y el documento no queda registrado.
> **Cómo mejorarlo:** guardar la cita y sus documentos en una sola transacción, y volver al formulario con un mensaje.

### Mejoras opcionales

- Guardar las contraseñas con BCrypt. SHA-256 sin sal es muy rápido y dos contraseñas iguales producen el mismo hash.
- Generar el código de recuperación con `SecureRandom`.
- Agregar la acción que cambia una cita a `Completada`. Hoy ninguna pantalla lo hace y se quedan `En proceso`.
- Poner el menú en un solo archivo e incluirlo con `<jsp:include>`. Está copiado en 16 vistas.
- En [recuperarContraseñaOlvidada.jsp](Gestion_Citas/src/main/webapp/views/recuperarContraseñaOlvidada.jsp), quitar el cuadro de texto que sobra, línea 42, que provoca un error 500 al presionar Enter.
- Usar `${pageContext.request.contextPath}` en las rutas que empiezan con `/`, como los iconos de `validarDocumentos.jsp`. Ahora dan 404.
- Mostrar el calendario en español con `locale: "es"`.
- Hacer `UNIQUE` la matrícula.
- Borrar lo que no se usa: `HelloServlet`, `citas.jsp`, `confirmarCita.jsp`, `calendario.js` y `js_agendarCita.js`.
- Agregar pruebas. JUnit está en el `pom.xml`, pero no hay ninguna.

## Trabajo en equipo

El equipo usó una rama por persona y revisó cada cambio con pull requests. El proceso está en la [Guía de Git y GitHub](Guia%20de%20Git%20y%20GitHub.md).

## Conceptos para repasar

- [Modelo, vista y controlador](../../Aplicaciones-web/Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#1-modelo-vista-y-controlador)
- [Seguridad básica](../../Aplicaciones-web/Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#6-seguridad-básica) y [subir archivos](../../Aplicaciones-web/Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#7-subir-archivos)
- [Publicar esta aplicación en EC2](../../Sistemas-operativos/Unidad-5/Trabajos/1.%20war-en-ec2/README.md) y [su base de datos en RDS](../../Sistemas-operativos/Unidad-5/Trabajos/2.%20rds-con-workbench/README.md)

[Volver a la materia](../README.md)
