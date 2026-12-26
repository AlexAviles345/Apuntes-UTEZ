# Proyecto integrador: registro de animales

Sistema web para que un zoológico lleve el registro de sus animales y especies, con foto de cada animal. Se hizo en equipo.

**Tecnologías:** Java 17, Spring Boot 3.4, Spring Security con JWT, MongoDB, React 19 y Vite.

## Objetivo

La lista resume lo que el sistema ofrece en sus pantallas y rutas.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Entrar con correo y contraseña | [TokenService.java](api/src/main/java/utez/edu/mx/API_AnimalesBD/modules/auth/TokenService.java) y [Login.jsx](web/src/Screens/Login.jsx) | Cumple |
| Registrar, consultar, editar y borrar animales | [AnimalService.java](api/src/main/java/utez/edu/mx/API_AnimalesBD/modules/animal/AnimalService.java) | Cumple parcialmente |
| Guardar la foto de cada animal en MongoDB | [AnimalService.java](api/src/main/java/utez/edu/mx/API_AnimalesBD/modules/animal/AnimalService.java#L198), líneas 198 a 230 | Cumple |
| Buscar por nombre y mostrar cinco animales por página | [AnimalRepository.java](api/src/main/java/utez/edu/mx/API_AnimalesBD/modules/animal/AnimalRepository.java) | Cumple parcialmente |
| Administrar las especies | [EspecieService.java](api/src/main/java/utez/edu/mx/API_AnimalesBD/modules/especie/EspecieService.java) | Cumple parcialmente |
| No borrar una especie que tenga animales | [AnimalRepository.java](api/src/main/java/utez/edu/mx/API_AnimalesBD/modules/animal/AnimalRepository.java#L15) | No cumple |
| Registrar usuarios y cambiar la contraseña | [UsuarioService.java](api/src/main/java/utez/edu/mx/API_AnimalesBD/modules/usuario/UsuarioService.java) | Cumple parcialmente |

## Cómo funciona

```mermaid
flowchart LR
    A["Página<br>React"] -->|"JSON y token"| B["API<br>Spring Boot"]
    B --> C[("MongoDB<br>zoologico")]
```

Al entrar, la API devuelve un token. La página lo guarda y lo envía en cada petición.

### Datos

```mermaid
erDiagram
    ESPECIES ||--o{ ANIMALES : clasifica
    ANIMALES ||--o| IMAGENES : tiene
    ESPECIES {
        ObjectId _id
        string nombreComun
        string nombreCientifico
        string genero
        string familia
        string orden
        int esperanzaVida
    }
    ANIMALES {
        ObjectId _id
        string nombre
        string sexo
        date fechaNacimiento
        double peso
        double altura
        string descripcion
        boolean estado
        object especie
        object imagen
    }
    IMAGENES {
        ObjectId _id
        string nombre
        string tipo
        binary datos
    }
```

Cada animal guarda solo el `_id` de su especie y de su foto. La API busca la especie y la agrega a la respuesta. La foto se guarda en binario y tiene su propia ruta, para que las listas no pesen de más.

Los usuarios están en otra colección, `usuarios`, con su contraseña cifrada con BCrypt.

### Las pantallas

![Formulario para entrar con correo y contraseña](imagenes/01-inicio-de-sesion.webp)

La pantalla principal muestra los animales de cinco en cinco:

![Tabla de animales con su especie y los botones para ver, editar y borrar](imagenes/02-animales.webp)

Al registrar un animal se elige su especie y se sube una foto:

![Formulario con los datos del animal y la vista previa de la foto](imagenes/03-registrar-animal.webp)

![Ficha de un animal con su foto, peso, altura y descripción](imagenes/04-detalle-de-animal.webp)

Las especies tienen su propia lista y formulario:

![Tabla de especies con género y familia](imagenes/05-especies.webp)

En Usuarios aparecen las demás cuentas, no la propia:

![Tabla de usuarios con nombre y correo](imagenes/06-usuarios.webp)

### Rutas

Todas necesitan el token, excepto `/auth/login`.

| Ruta | Qué hace |
|---|---|
| `POST /auth/login` | Recibe `username` y `password`. Devuelve el usuario y el token |
| `GET /api/animal/all` | Devuelve todos los animales |
| `GET /api/animal/paginacion?patron=&offset=&limit=` | Busca por nombre y devuelve una página |
| `GET /api/animal/{id}` | Devuelve un animal |
| `GET /api/animal/get-imagen/{idAnimal}` | Devuelve su foto |
| `POST /api/animal/save` y `PUT /api/animal/update` | Reciben un formulario con `animalInfo`, que es un texto en JSON, y `imagen` |
| `PUT /api/animal/update-estado/{id}` | Cambia entre disponible y no disponible |
| `DELETE /api/animal/delete/{id}` | Borra al animal y su foto |
| `/api/especie` y `/api/usuario` | Tienen `/all`, `/{id}`, `/save`, `/update` y `/delete/{id}` |

## Ejecución

Necesitas Java 17, [Maven](https://maven.apache.org/download.cgi), [Node.js](https://nodejs.org/) 20 o posterior y [MongoDB](https://www.mongodb.com/try/download/community) con [mongosh](https://www.mongodb.com/try/download/shell).

1. Carga los datos de ejemplo. [datos.js](datos.js) reemplaza lo que haya en la base `zoologico`.

   ```bash
   mongosh "mongodb://localhost:27017/zoologico" datos.js
   ```

2. En la carpeta `api`, copia [.env.example](api/.env.example) con el nombre `.env` y escribe tus datos.

   | Variable | Qué debe tener |
   |---|---|
   | `MONGODB_URI` | Dirección de MongoDB, local o de Atlas |
   | `JWT_SECRET` | Clave de 64 bytes para firmar los tokens. El archivo incluye la instrucción para generarla |

3. Inicia la API en el puerto 5000:

   ```bash
   mvn spring-boot:run
   ```

4. En la carpeta `web`, copia [.env.example](web/.env.example) con el nombre `.env` e inicia la página:

   ```bash
   npm install
   npm run dev
   ```

5. Abre `http://localhost:5173` y entra con `ana@ejemplo.com` y la contraseña `hola123`.

En Linux, corrige antes las importaciones que se explican [más abajo](#errores-y-cómo-corregirlos).

## Revisión del trabajo

**Resultado:** Cumple parcialmente. El registro de animales, con fotos, funciona de principio a fin. Dos situaciones comunes sacan a la persona de su sesión: buscar un nombre que no existe y borrar una especie que tiene animales.
**Comprobado con:** la API con MongoDB 8 y la página en el navegador. Se probaron todas las rutas, con y sin token, y con datos incorrectos.

### Lo que está bien

- Las fotos están en una colección aparte, así que las listas no las cargan.
- La paginación de animales se hace en la base de datos, no en el navegador.
- Las contraseñas se cifran con BCrypt y la API nunca las devuelve.
- Al editar un animal sin elegir otra foto, conserva la que tenía. Al borrarlo, también se borra su foto.
- La página revisa la sesión antes de mostrar cualquier pantalla privada.

### Errores y cómo corregirlos

> **Se puede borrar una especie que tiene animales, y el sistema queda bloqueado.** [AnimalRepository.java](api/src/main/java/utez/edu/mx/API_AnimalesBD/modules/animal/AnimalRepository.java#L15), línea 15.
> **Por qué está mal:** la consulta busca en `especieEntity._id`, pero el campo se llama `especie`. Como nunca encuentra animales, permite borrar. Después, la lista falla porque un animal apunta a una especie que ya no existe, y la página vuelve al inicio de sesión cada vez que se entra. La página no tiene botón para borrar especies; ocurre al usar la API.
> **Cómo mejorarlo:** corregir el nombre del campo:
>
> ```java
> @Query("{ 'especie._id': ?0 }")
> List<AnimalEntity> getAnimalesConEspecie(ObjectId idEspecie);
> ```

> **Buscar un nombre que no existe cierra la sesión.** [AnimalRepository.java](api/src/main/java/utez/edu/mx/API_AnimalesBD/modules/animal/AnimalRepository.java#L28), líneas 28 a 32.
> **Por qué está mal:** cuando no hay coincidencias, `$count` no devuelve ningún documento y no hay un número que convertir a `long`. También falla al buscar un paréntesis, porque el texto se usa como expresión regular.
> **Cómo mejorarlo:** dejar que Spring escriba las dos consultas. Así cuenta cero y trata los símbolos como texto:
>
> ```java
> long countByNombreContainingIgnoreCase(String nombre);
>
> List<AnimalEntity> findByNombreContainingIgnoreCase(String nombre, Pageable pagina);
> ```
>
> En el servicio, la página se pide con `PageRequest.of(offsetPagination / limitPagination, limitPagination)`.

> **Los errores del servidor se convierten en 403.** [SecurityConfig.java](api/src/main/java/utez/edu/mx/API_AnimalesBD/utils/security/SecurityConfig.java#L30), línea 30.
> **Por qué está mal:** Spring envía los errores a la ruta `/error`, que también pide sesión. Un dato faltante o una falla interna llegan como "sin permiso", y la página cierra la sesión porque trata igual los códigos 401 y 403.
> **Cómo mejorarlo:** permitir `/error` y responder 401 cuando falta la sesión. En la página, cerrar la sesión solo con 401:
>
> ```java
> .requestMatchers("/auth/login", "/error").permitAll()
> .anyRequest().authenticated()
> )
> .exceptionHandling(e -> e.authenticationEntryPoint(
>         new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
> ```

> **Cualquier usuario puede cambiar la contraseña de otro o borrar su cuenta.** [UsuarioService.java](api/src/main/java/utez/edu/mx/API_AnimalesBD/modules/usuario/UsuarioService.java#L85), líneas 85 y 126.
> **Por qué está mal:** la API usa el `id` que recibe sin comprobar de quién es. En la prueba, una cuenta cambió la contraseña de otra y entró con ella. Tampoco pide la contraseña actual.
> **Cómo mejorarlo:** comparar la cuenta con la de la sesión. Para borrar cuentas conviene agregar un rol de administrador:
>
> ```java
> String correo = SecurityContextHolder.getContext().getAuthentication().getName();
> if (!usuarioActual.get().getCorreo().equals(correo)) {
>     throw new ResponseStatusException(HttpStatus.FORBIDDEN,
>             "Solo puedes cambiar tu propia cuenta");
> }
> ```

> **La fecha de nacimiento aparece un día antes.** [AnimalDetails.jsx](web/src/Screens/Animal/AnimalDetails.jsx#L114), línea 114.
> **Por qué está mal:** `new Date('2021-06-10')` es la medianoche en horario universal; en México todavía es 9 de junio. Se nota en las capturas: se registró el 10 y la ficha muestra el 9.
> **Cómo mejorarlo:** indicar la hora local con ``new Date(`${animal.fechaNacimiento}T00:00:00`)``.

> **La página no se puede construir en Linux.** [EspecieDetails.jsx](web/src/Screens/Especies/EspecieDetails.jsx#L6), línea 6, y los otros cuatro archivos de `Especies` y `Usuarios` que importan desde `./Css/`.
> **Por qué está mal:** la carpeta se llama `css`, en minúsculas. Windows no distingue la diferencia, pero Linux sí, y los servicios como Amplify usan Linux.
> **Cómo mejorarlo:** escribir `./css/` en los cinco archivos.

> **El estado elegido al registrar se ignora.** [AnimalService.java](api/src/main/java/utez/edu/mx/API_AnimalesBD/modules/animal/AnimalService.java#L185), línea 185.
> **Por qué está mal:** el formulario permite elegir "No disponible", pero la API siempre guarda "Disponible".
> **Cómo mejorarlo:** asignarlo solo si falta: `if (animal.getEstado() == null) animal.setEstado(true);`.

> **La API acepta datos imposibles y falla si faltan otros.** [AnimalEntity.java](api/src/main/java/utez/edu/mx/API_AnimalesBD/modules/animal/AnimalEntity.java#L22), líneas 22 a 41, y [AnimalService.java](api/src/main/java/utez/edu/mx/API_AnimalesBD/modules/animal/AnimalService.java#L188), líneas 188 y 294.
> **Por qué está mal:** guardó un animal con peso de -5 kg y nacido en 2090. En cambio, si no se envían la descripción o la especie, ocurre un error interno.
> **Cómo mejorarlo:** agregar `@Positive` al peso y la altura, `@PastOrPresent` a la fecha y `@NotNull` a la especie. Para la descripción, comparar al revés: `if ("".equals(animal.getDescripcion()))`.

> **La página no muestra la causa de los errores.** Por ejemplo, [UserRegister.jsx](web/src/Screens/Usuarios/UserRegister.jsx#L54), línea 54.
> **Por qué está mal:** lee `mensaje`, pero la API envía el texto en `reason`. Al repetir un correo solo dice "Error al registrar el usuario".
> **Cómo mejorarlo:** cambiar `data?.mensaje` por `data?.reason`. En [EspeciesListApp.jsx](web/src/Screens/Especies/EspeciesListApp.jsx#L43), línea 43, además falta definir `handleAuthError`.

### Mejoras opcionales

- El menú envía a `/animales`, pero la ruta es `/animals`. Llega porque la página redirige, aunque la opción nunca se ve seleccionada.
- En la ficha, "Familia" muestra el nombre común de la especie.
- Agregar una imagen en `public/placeholder-animal.jpg`, que se usa cuando el animal no tiene foto.
- Limitar el sexo a `M` y `F` con un `enum`. La API acepta cualquier letra.
- Aceptar solo imágenes. La API guarda cualquier tipo de archivo.
- Agregar a la página el botón para borrar especies, después de corregir la consulta.
- La sesión de la página dura 8 horas y el token, 24. Deberían coincidir.
- `@Transactional` no tiene efecto sin un `MongoTransactionManager`. Si falla el guardado del animal, su foto queda guardada.
- Quitar la dependencia `frontend-animales-bd` de `package.json`, que apunta al propio proyecto, y la función de registro sin usar en `Login.jsx`.

Se probó una versión con estas correcciones y los resultados fueron los esperados. Faltó probar los permisos para borrar cuentas y la construcción en Linux.

### Configuración modificada

- La dirección de MongoDB y la clave de los tokens se leen del archivo `.env`.
- Se agregó [datos.js](datos.js). La primera cuenta no se puede crear desde la página, porque registrar usuarios requiere una sesión.
- Se quitaron dos pantallas antiguas que ya no se usaban.

## Conceptos para repasar

- [De tablas a documentos](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#5-de-tablas-a-documentos)
- [Buscar texto con `$regex`](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#buscar-texto-con-regex)
- [Guardar archivos en MongoDB](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#8-guardar-archivos-binary-y-gridfs)
- [Publicar la API y la página en AWS](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#10-arquitectura-completa)

[Volver a la materia](../README.md)
