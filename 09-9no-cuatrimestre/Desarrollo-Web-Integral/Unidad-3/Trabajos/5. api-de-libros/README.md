# API de libros

Un microservicio para guardar libros en PostgreSQL, con las listas en Redis y documentación que se genera sola.

![Rutas de la API en Swagger](documentacion.webp)

## Objetivo

| Requisito | Dónde | Estado |
|---|---|---|
| Crear, leer, cambiar y borrar libros | [books.controller.ts](src/books/books.controller.ts#L20-L51) | Cumple al crear la migración |
| Guardar en PostgreSQL con Prisma | [schema.prisma](prisma/schema.prisma#L10-L20) | Cumple parcialmente |
| Usar Redis como caché | [books.service.ts](src/books/books.service.ts#L22-L35) | Cumple parcialmente |
| Validar los datos | [create-book.dto.ts](src/books/dto/create-book.dto.ts#L4-L33) | Cumple parcialmente |
| Documentar con OpenAPI | [main.ts](src/main.ts#L12-L32) | Cumple |

No se conserva el enunciado. Los requisitos se dedujeron del código. El trabajo adapta un servicio de tareas a libros.

## Cómo funciona

```mermaid
flowchart LR
    C["Cliente"] --> CT["BooksController"] --> S["BooksService"]
    S -- "lista guardada 30 s" --> R[("Redis")]
    S --> P[("PostgreSQL")]
```

| Petición | Qué hace |
|---|---|
| `POST /books` | Crea un libro y borra la lista guardada |
| `GET /books` | Lista; primero busca en Redis |
| `GET /books/{id}` | Un libro |
| `PATCH /books/{id}` | Cambia algunos campos |
| `DELETE /books/{id}` | Borra |
| `GET /health` | Dice si el servicio responde |
| `/docs` y `/api` | Documentación para probarla |

## Ejecución

Necesita Docker y pnpm 10.

```bash
cp .env.example .env                                # y cambia la contraseña
docker compose up -d
npx pnpm@10 install
npx prisma migrate dev --name crear_libros          # falta en el proyecto, ver el primer error
npx pnpm@10 start:dev
```

Se abre en `http://localhost:3001/docs`. Si el puerto 5432 ya está ocupado por otro PostgreSQL, cámbialo en `docker-compose.yml` y en `.env`.

### Configuración modificada

- Se quitó `.env` y se agregó [.env.example](.env.example).
- La contraseña de la base pasó de `docker-compose.yml` a la variable `POSTGRES_PASSWORD`.
- `.gitignore` ahora incluye `dist` y `coverage`.
- Se quitó el README de la plantilla de NestJS.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La estructura es correcta y el CRUD funciona, pero en una base nueva falla hasta que se crea la migración que falta.
**Comprobado con:** PostgreSQL 18 y un sustituto pequeño de Redis hecho para la prueba, no los contenedores del proyecto. Se probaron todas las rutas, la caché, datos incorrectos, Redis apagado, la versión compilada y las pruebas incluidas.

### Lo que está bien

- Controlador, servicio y acceso a datos están separados.
- La lista guardada se borra al crear, cambiar y eliminar: nunca se ven datos viejos.
- Un libro que no existe responde 404 con un mensaje claro.
- `whitelist: true` descarta los campos que no están en el DTO.
- `getOrThrow` detiene el arranque si falta la conexión.

### Errores y cómo corregirlos

> **La migración crea otra tabla.** [migration.sql](prisma/migrations/20260713050508_init/migration.sql#L2-L10), líneas 2 a 10.
> **Por qué está mal:** crea `Task`, pero el modelo es `Book`. El servicio arranca y todas las rutas de libros responden 500: la tabla no existe.
> **Cómo mejorarlo:** `npx prisma migrate dev --name crear_libros` crea `Book` y borra `Task`. Ese archivo también se sube al repositorio.

> **Con pnpm 11 no arranca.** [.npmrc](.npmrc#L1-L4), líneas 1 a 4.
> **Por qué está mal:** esa versión ya no lee estos ajustes en `.npmrc` y sale *Cannot find module '@prisma/client-runtime-utils'*. Con pnpm 10 funciona.
> **Cómo mejorarlo:** moverlos a [pnpm-workspace.yaml](pnpm-workspace.yaml):
>
> ```yaml
> publicHoistPattern:
>   - '*@nestjs*'
>   - '*class-transformer*'
>   - '*class-validator*'
>   - '*@prisma*'
> ```

> **Sin Redis, el servicio no funciona.** [redis.service.ts](src/redis/redis.service.ts#L8-L31), líneas 8 a 31.
> **Por qué está mal:** la caché es una ayuda, no un requisito. Con Redis apagado, `GET /books` tarda 9.5 segundos y falla. `POST /books` responde 500 después de 32 segundos, **pero el libro sí se guardó**: si la persona lo intenta otra vez, queda repetido.
> **Cómo mejorarlo:** rendirse pronto y seguir con la base. El código completo está en [Si Redis se cae](../../Guia%20complementaria%20-%20Microservicios%20con%20NestJS.md#8-si-redis-se-cae). Con ese cambio, las dos responden bien en menos de una décima de segundo.

> **La versión compilada no arranca.** [tsconfig.build.json](tsconfig.build.json#L3), línea 3.
> **Por qué está mal:** también se compila `prisma.config.ts`, que está fuera de `src`. Todo queda en `dist/src/main.js` y `pnpm start:prod` busca `dist/main`.
> **Cómo mejorarlo:** agregar `"prisma.config.ts"` a la lista `exclude`.

> **Validaciones que dejan pasar errores.** [create-book.dto.ts](src/books/dto/create-book.dto.ts#L5-L22), líneas 5 a 22, y [update-book.dto.ts](src/books/dto/update-book.dto.ts#L4-L39), líneas 4 a 39.
> **Por qué está mal:**
>
> | Dato | Qué pasa |
> |---|---|
> | Título con solo espacios | Se guarda |
> | Año -5 o 99999 | Se guarda |
> | Año 99999999999 | Error 500: no cabe en la columna |
> | `title: null` al editar | Error 500 |
>
> **Cómo mejorarlo:**
>
> ```ts
> @Transform(({ value }) => (typeof value === 'string' ? value.trim() : value))
> @IsString()
> @MinLength(1)
> title!: string;
>
> @IsInt()
> @Min(1450)
> @Max(new Date().getFullYear() + 1)
> publicationYear!: number;
> ```
>
> Para editar no hace falta repetir los campos: `class UpdateBookDto extends PartialType(CreateBookDto, { skipNullProperties: false }) {}`.

> **El identificador no se revisa.** [books.controller.ts](src/books/books.controller.ts#L35), líneas 35, 42 y 49.
> **Por qué está mal:** `/books/hola` llega hasta la base y responde 404. El problema es el formato, así que corresponde 400.
> **Cómo mejorarlo:** `@Param('id', ParseUUIDPipe) id: string`.

> **Se presenta con otro nombre.** [health.controller.ts](src/health/health.controller.ts#L10), línea 10, y [docker-compose.yml](docker-compose.yml#L7), línea 7.
> **Por qué está mal:** dice `tasks-service` y la base es `tasks_db`. Con varios servicios encendidos, nadie sabría cuál contesta.
> **Cómo mejorarlo:** `books-service` y `books_db`, también en `.env`.

> **La prueba de punta a punta falla.** [app.e2e-spec.ts](test/app.e2e-spec.ts#L19-L24), líneas 19 a 24.
> **Por qué está mal:** espera "Hello World!" en `/`, una ruta de la plantilla que ya no está registrada.
> **Cómo mejorarlo:** probar `/health` y crear un libro. Se pueden borrar `app.controller.ts`, `app.service.ts` y su prueba.

### Mejoras opcionales

- Describir las respuestas con `@ApiOkResponse` y `@ApiNotFoundResponse`. Ahora la documentación no dice qué devuelve cada ruta.
- Paginar `GET /books`: hoy devuelve todos.
- Decidir si se aceptan repetidos. Un campo ISBN único lo resolvería.
- Publicar los puertos solo en la computadora propia: `127.0.0.1:5432:5432`.
- Quitar los comentarios "← NUEVO" y la importación de `ApiPropertyOptional` que no se usa.

## Conceptos para repasar

- [Prisma: el modelo y las migraciones](../../Guia%20complementaria%20-%20Microservicios%20con%20NestJS.md#5-prisma-el-modelo-y-las-migraciones)
- [Las reglas y la caché](../../Guia%20complementaria%20-%20Microservicios%20con%20NestJS.md#7-las-reglas-y-la-caché)
- [Validar lo que entra](../../Guia%20complementaria%20-%20Microservicios%20con%20NestJS.md#6-validar-lo-que-entra)

[Volver a los trabajos](../README.md)
