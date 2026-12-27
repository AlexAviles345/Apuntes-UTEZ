# Microservicios con NestJS

La parte del servidor: un servicio con su base de datos, su caché y su documentación, una puerta de entrada para varios servicios y una herramienta para encenderlos juntos.

El ejemplo es el servicio de préstamos de una biblioteca. La [API de libros](Trabajos/5.%20api-de-libros/README.md) es un proyecto completo con las mismas piezas. Para no alargar los ejemplos, se omiten algunas líneas `import`; el editor las agrega solo.

## Tabla de Contenidos

1. [Qué es un microservicio](#1-qué-es-un-microservicio)
2. [Las piezas de NestJS](#2-las-piezas-de-nestjs)
3. [Crear el proyecto](#3-crear-el-proyecto)
4. [PostgreSQL y Redis con Docker](#4-postgresql-y-redis-con-docker)
5. [Prisma: el modelo y las migraciones](#5-prisma-el-modelo-y-las-migraciones)
6. [Validar lo que entra](#6-validar-lo-que-entra)
7. [Las reglas y la caché](#7-las-reglas-y-la-caché)
8. [Si Redis se cae](#8-si-redis-se-cae)
9. [El controlador y el módulo](#9-el-controlador-y-el-módulo)
10. [Documentar con OpenAPI](#10-documentar-con-openapi)
11. [Probar la regla](#11-probar-la-regla)
12. [API Gateway](#12-api-gateway)
13. [Sesión entre varios servicios](#13-sesión-entre-varios-servicios)
14. [Encender todo con un comando](#14-encender-todo-con-un-comando)
15. [Errores frecuentes](#15-errores-frecuentes)
16. [Glosario](#16-glosario)
17. [Preguntas de repaso](#17-preguntas-de-repaso)
18. [Para profundizar](#18-para-profundizar)

---

## 1. Qué es un microservicio

Un programa pequeño que cumple tres condiciones:

1. **Es dueño de sus datos.** Tiene su propia base; si otro servicio los necesita, los pide por HTTP, nunca con SQL.
2. **Se publica solo.** Actualizarlo no obliga a actualizar a los demás.
3. **Habla por contrato.** Su API está documentada y no cambia sin avisar.

Cuándo conviene y cuándo no se explica en la [Unidad 1](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#hace-falta-todo-esto).

```mermaid
flowchart LR
    C["Cliente"] --> CT["Controller"] --> S["Service"]
    S -- "1. ¿está guardado?" --> R[("Redis")]
    S -- "2. si no" --> P[("PostgreSQL")]
```

---

## 2. Las piezas de NestJS

**NestJS** es un marco para hacer servidores con TypeScript. Se parece a Spring: se marcan las clases y él las conecta.

| Pieza | Qué hace | Comparación |
|---|---|---|
| **Module** | Agrupa lo de un mismo tema | Un departamento |
| **Controller** | Recibe la petición y responde | La recepción |
| **Service** (*provider*) | Aplica las reglas | Quien hace el trabajo |
| **DTO** | Define qué datos se aceptan | El formulario que hay que llenar |
| **Pipe** | Revisa o convierte los datos antes de llegar | El filtro de la entrada |
| **Decorador** | La marca `@Algo()` que dice qué es cada clase | La etiqueta de una caja |

Dentro de `@Module` hay cuatro listas:

| Lista | Qué se pone |
|---|---|
| `imports` | Otros módulos que se necesitan |
| `controllers` | Quién atiende las rutas |
| `providers` | Lo que Nest puede crear y entregar |
| `exports` | Lo que se presta a otros módulos |

Una clase con `@Injectable()` se pide en el constructor y Nest la entrega ya creada. Nunca se escribe `new PrestamosService()`. Si falta en `providers`, el mensaje es *Nest can't resolve dependencies*.

---

## 3. Crear el proyecto

```bash
npx @nestjs/cli new prestamos --package-manager pnpm
cd prestamos
pnpm add @nestjs/config @prisma/client @prisma/adapter-pg pg ioredis class-validator class-transformer
pnpm add -D prisma dotenv
```

| Paquete | Para qué |
|---|---|
| `@nestjs/config` | Leer el archivo `.env` |
| `prisma`, `@prisma/client`, `@prisma/adapter-pg` | Hablar con PostgreSQL |
| `ioredis` | Hablar con Redis |
| `class-validator`, `class-transformer` | Validar los DTO |

> **pnpm 11 ya no lee ajustes del proyecto en `.npmrc`.** Ahí solo quedan los registros y sus accesos; lo demás va en `pnpm-workspace.yaml`. Si un proyecto más antiguo falla con *Cannot find module*, revisa eso primero.

---

## 4. PostgreSQL y Redis con Docker

```yaml
# docker-compose.yml
services:
  postgres:
    image: postgres:16-alpine
    environment:
      POSTGRES_USER: ${DB_USER}
      POSTGRES_PASSWORD: ${DB_PASSWORD}
      POSTGRES_DB: prestamos
    ports: ["127.0.0.1:5432:5432"]
    volumes: ["datos-postgres:/var/lib/postgresql/data"]

  redis:
    image: redis:7-alpine
    ports: ["127.0.0.1:6379:6379"]

volumes:
  datos-postgres:
```

```bash
docker compose up -d       # encender
docker compose ps          # ver el estado
docker compose down        # apagar; los datos se quedan en el volumen
```

- Los valores de `${...}` se toman del archivo `.env`, que no se sube al repositorio.
- `127.0.0.1:` hace que solo tu computadora pueda entrar. Sin eso, cualquiera en la misma red podría hacerlo.
- Si ya tienes PostgreSQL instalado, el puerto 5432 está ocupado. Usa `127.0.0.1:5433:5432` y cambia el puerto en la conexión.

---

## 5. Prisma: el modelo y las migraciones

**Prisma** lee un archivo con tus tablas y genera funciones para usarlas desde TypeScript.

```prisma
// prisma/schema.prisma
model Prestamo {
  id        String    @id @default(uuid())
  libroId   String
  personaId String
  creado    DateTime  @default(now())
  devuelto  DateTime?

  @@index([personaId, devuelto])
}
```

`libroId` no tiene relación con una tabla de libros: esos datos son de otro servicio. Aquí solo se guarda su identificador.

Una **migración** es un archivo con los cambios de la base, guardado junto al código:

| Comando | Cuándo |
|---|---|
| `npx prisma migrate dev --name crear_prestamos` | Al cambiar el modelo, en tu computadora. Crea y aplica la migración |
| `npx prisma migrate deploy` | En el servidor. Solo aplica las que falten |
| `npx prisma migrate status` | Para saber si la base está al día |
| `npx prisma generate` | Para actualizar las funciones después de cambiar el modelo |
| `npx prisma studio` | Para ver los datos en el navegador |

> **Cambiar el modelo no cambia la base.** Si renombras `Task` a `Book` y no creas una migración, el programa compila, arranca y falla en la primera consulta con el código `P2021`: la tabla no existe. La migración se sube al repositorio junto con el modelo.

El servicio de conexión:

```ts
// src/prisma/prisma.service.ts
import { Injectable, OnModuleDestroy, OnModuleInit } from '@nestjs/common';
import { ConfigService } from '@nestjs/config';
import { PrismaPg } from '@prisma/adapter-pg';
import { PrismaClient } from '@prisma/client';

@Injectable()
export class PrismaService extends PrismaClient implements OnModuleInit, OnModuleDestroy {
  constructor(config: ConfigService) {
    super({
      adapter: new PrismaPg({ connectionString: config.getOrThrow<string>('DATABASE_URL') }),
    });
  }

  onModuleInit() {
    return this.$connect();
  }

  onModuleDestroy() {
    return this.$disconnect();
  }
}
```

`getOrThrow` detiene el arranque si falta la variable. Es mejor enterarse ahí que con el primer usuario.

---

## 6. Validar lo que entra

```ts
// src/prestamos/dto/crear-prestamo.dto.ts
import { IsUUID } from 'class-validator';

export class CrearPrestamoDto {
  @IsUUID()
  libroId!: string;

  @IsUUID()
  personaId!: string;
}
```

```ts
// src/main.ts
app.useGlobalPipes(
  new ValidationPipe({ whitelist: true, forbidNonWhitelisted: true, transform: true }),
);
```

| Opción | Efecto |
|---|---|
| `whitelist` | Quita los campos que no están en el DTO |
| `forbidNonWhitelisted` | En lugar de quitarlos, responde 400 y dice cuál sobra |
| `transform` | Convierte el texto de la dirección a número cuando el DTO lo pide |

Cuatro casos que conviene probar siempre: el campo vacío, solo espacios, un número fuera de rango y `null`.

### El DTO para editar

No se copian los campos: se derivan.

```ts
import { PartialType } from '@nestjs/swagger';

export class ActualizarLibroDto extends PartialType(CrearLibroDto, {
  skipNullProperties: false,
}) {}
```

`PartialType` hace opcionales todos los campos y conserva las validaciones. Por defecto también deja pasar `null`, que después falla en la base con un 500; con `skipNullProperties: false` se responde 400.

---

## 7. Las reglas y la caché

**Caché aparte** (*cache-aside*): se pregunta primero a Redis; si no está, se consulta la base y se guarda el resultado por un tiempo corto.

```ts
// src/prestamos/prestamos.service.ts
const MAXIMO = 3;
const clave = (personaId: string) => `prestamos:${personaId}`;

@Injectable()
export class PrestamosService {
  constructor(
    private readonly prisma: PrismaService,
    private readonly redis: RedisService,
  ) {}

  async crear(dto: CrearPrestamoDto) {
    const activos = await this.prisma.prestamo.count({
      where: { personaId: dto.personaId, devuelto: null },
    });
    if (activos >= MAXIMO) throw new ConflictException(`Ya tiene ${MAXIMO} libros`);

    const prestamo = await this.prisma.prestamo.create({ data: dto });
    await this.redis.del(clave(dto.personaId));     // la lista guardada ya no sirve
    return prestamo;
  }

  async listar(personaId: string) {
    const guardado = await this.redis.get<unknown[]>(clave(personaId));
    if (guardado) return guardado;

    const prestamos = await this.prisma.prestamo.findMany({
      where: { personaId, devuelto: null },
      orderBy: { creado: 'desc' },
    });
    await this.redis.set(clave(personaId), prestamos, 30);
    return prestamos;
  }

  async devolver(id: string) {
    const { count } = await this.prisma.prestamo.updateMany({
      where: { id, devuelto: null },
      data: { devuelto: new Date() },
    });
    if (count === 0) throw new NotFoundException('No hay un préstamo activo con ese id');
    const prestamo = await this.prisma.prestamo.findUniqueOrThrow({ where: { id } });
    await this.redis.del(clave(prestamo.personaId));
    return prestamo;
  }
}
```

| Decisión | Motivo |
|---|---|
| La clave incluye a la persona | Con una sola clave, unos verían los préstamos de otros |
| Se borra al escribir | Si no, durante 30 segundos se vería la lista anterior |
| Vence sola | Si algo impide borrarla, el error dura poco |
| `devolver` filtra por `devuelto: null` | Devolver dos veces responde 404 y no cambia la fecha |

> **Dos peticiones al mismo tiempo.** Entre contar y guardar puede colarse otra y terminar con cuatro libros. Si la regla es estricta, las dos operaciones van en una transacción con nivel `Serializable`, y se vuelve a intentar si la base la rechaza.

---

## 8. Si Redis se cae

La caché es una ayuda: sin ella el servicio debe seguir, solo más lento. Con los valores normales de `ioredis` no pasa eso. Cada consulta se queda en espera y se reintenta 20 veces.

En la prueba con la API de libros y Redis apagado:

| | Sin cuidar el error | Con el cambio de abajo |
|---|---|---|
| `GET /books` | 500 después de 9.5 segundos | 200 en 0.09 segundos |
| `POST /books` | 500 después de 32 segundos, **pero el libro sí se guardó** | 201 en 0.04 segundos |

El segundo caso es el grave: la persona ve un error, lo intenta otra vez y el libro queda repetido.

```ts
// src/redis/redis.service.ts
@Injectable()
export class RedisService implements OnModuleInit, OnModuleDestroy {
  private client!: Redis;

  onModuleInit() {
    this.client = new Redis(process.env.REDIS_URL ?? 'redis://localhost:6379', {
      maxRetriesPerRequest: 1,
      enableOfflineQueue: false,      // sin conexión, falla de inmediato
    });
    this.client.on('error', (e) => console.warn('Redis:', e.message));
  }

  onModuleDestroy() {
    this.client.disconnect();
  }

  async get<T>(key: string): Promise<T | null> {
    try {
      const texto = await this.client.get(key);
      return texto ? (JSON.parse(texto) as T) : null;
    } catch {
      return null;                    // se consulta la base
    }
  }

  async set(key: string, value: unknown, segundos: number) {
    try {
      await this.client.set(key, JSON.stringify(value), 'EX', segundos);
    } catch { /* no guardar en caché no detiene la respuesta */ }
  }

  async del(key: string) {
    try {
      await this.client.del(key);
    } catch { /* la copia vence sola */ }
  }
}
```

---

## 9. El controlador y el módulo

```ts
// src/prestamos/prestamos.controller.ts
@Controller('prestamos')
export class PrestamosController {
  constructor(private readonly prestamos: PrestamosService) {}

  @Post()
  crear(@Body() dto: CrearPrestamoDto) {
    return this.prestamos.crear(dto);
  }

  @Get()
  listar(@Query('personaId', ParseUUIDPipe) personaId: string) {
    return this.prestamos.listar(personaId);
  }

  @Post(':id/devolucion')
  devolver(@Param('id', ParseUUIDPipe) id: string) {
    return this.prestamos.devolver(id);
  }
}

// src/prestamos/prestamos.module.ts
@Module({ controllers: [PrestamosController], providers: [PrestamosService] })
export class PrestamosModule {}
```

El controlador no tiene ningún `if`: recibe, llama y responde. `ParseUUIDPipe` contesta 400 si el identificador no tiene el formato correcto.

Falta agregar `PrestamosModule` a los `imports` de `AppModule`. Si se olvida, la ruta responde 404 sin ningún otro aviso.

| Petición | Respuesta |
|---|---|
| `POST /prestamos` con datos correctos | 201 |
| El cuarto libro de la misma persona | 409, "Ya tiene 3 libros" |
| `POST /prestamos/{id}/devolucion` | 201 |
| La misma devolución otra vez | 404 |
| `GET /prestamos?personaId=x` | 400 |

### Dirección de salud

```ts
@Get('health')
salud() {
  return { status: 'ok', servicio: 'prestamos' };
}
```

La usa el balanceador para saber si puede enviar visitas. Debe ser rápida y decir el nombre **correcto** del servicio.

---

## 10. Documentar con OpenAPI

**OpenAPI** es un archivo que describe la API: rutas, datos y respuestas. A partir de él se generan páginas para probarla. NestJS lo arma leyendo el código:

```bash
pnpm add @nestjs/swagger @scalar/nestjs-api-reference
```

```ts
// src/main.ts
const config = new DocumentBuilder()
  .setTitle('Servicio de préstamos')
  .setVersion('1.0')
  .build();
const documento = SwaggerModule.createDocument(app, config);

SwaggerModule.setup('api', app, documento);                  // Swagger en /api
app.use('/docs', apiReference({ content: documento }));      // Scalar en /docs
```

| Dirección | Qué hay |
|---|---|
| `/api` | Swagger UI, la página clásica |
| `/docs` | Scalar, con ejemplos en varios lenguajes |
| `/api-json` | El archivo OpenAPI, para otras herramientas |

| Decorador | Qué agrega |
|---|---|
| `@ApiTags('prestamos')` | Agrupa las rutas |
| `@ApiOperation({ summary })` | Una frase por ruta |
| `@ApiProperty({ example })` | Un ejemplo por campo |
| `@ApiOkResponse({ type })`, `@ApiNotFoundResponse()` | Qué puede responder |

Los de respuesta se olvidan casi siempre, y sin ellos la página dice *No Body*. Quien usa la API necesita saber qué recibe, no solo qué manda.

En producción, estas páginas se apagan o se protegen: son un mapa completo del servicio.

La idea de contrato y las versiones de una API están en [Aplicaciones web orientadas a servicios](../../../04-4to-cuatrimestre/Aplicaciones-web-orientadas-a-servicios/README.md).

---

## 11. Probar la regla

Como el servicio recibe lo que necesita, en la prueba se le entrega una base de mentira:

```ts
// src/prestamos/prestamos.service.spec.ts
describe('PrestamosService', () => {
  const dto = { libroId: 'l1', personaId: 'p1' };
  const redis = { get: jest.fn(), set: jest.fn(), del: jest.fn() };

  it('rechaza el cuarto libro', async () => {
    const prisma = { prestamo: { count: jest.fn().mockResolvedValue(3), create: jest.fn() } };
    const servicio = new PrestamosService(prisma as never, redis as never);

    await expect(servicio.crear(dto)).rejects.toThrow(ConflictException);
    expect(prisma.prestamo.create).not.toHaveBeenCalled();
  });
});
```

```bash
pnpm test
```

La última línea es la importante: no basta con que falle, tampoco debe guardar nada.

Al crear el proyecto, Nest incluye pruebas que esperan "Hello World!". Si borras ese controlador, borra o cambia también sus pruebas.

---

## 12. API Gateway

Con cinco servicios, la página tendría que conocer cinco direcciones. El **API Gateway** es la recepción del edificio: una sola puerta que manda a cada quien al lugar correcto.

```bash
pnpm add http-proxy-middleware
```

```ts
// api-gateway/src/main.ts
import { NestFactory } from '@nestjs/core';
import { createProxyMiddleware } from 'http-proxy-middleware';
import { AppModule } from './app.module';

const RUTAS: Record<string, string> = {
  '/prestamos': process.env.PRESTAMOS_URL ?? 'http://localhost:3001',
  '/libros': process.env.LIBROS_URL ?? 'http://localhost:3002',
};

async function iniciar() {
  const app = await NestFactory.create(AppModule, { bodyParser: false });
  app.enableCors({ origin: ['http://localhost:3000'] });

  for (const [prefijo, target] of Object.entries(RUTAS)) {
    app.use(
      createProxyMiddleware({
        target,
        changeOrigin: true,
        proxyTimeout: 5000,
        pathFilter: (ruta) => ruta === prefijo || ruta.startsWith(`${prefijo}/`),
      }),
    );
  }
  await app.listen(process.env.PORT ?? 8080);
}
iniciar();
```

| Línea | Por qué |
|---|---|
| `bodyParser: false` | El gateway no lee el contenido; lo deja pasar completo |
| `pathFilter` | Conserva la ruta entera y no confunde `/libros` con `/librosX` |
| `proxyTimeout` | Un servicio atorado no deja esperando para siempre |
| `enableCors` con una lista | Solo tu página puede llamar desde el navegador. `*` abre la puerta a todas |
| Direcciones en variables | Cambian entre tu computadora y el servidor |

Lo que se comprueba al terminar:

- `GET /health` lo contesta el gateway, con un controlador como el de la [sección 9](#dirección-de-salud).
- `GET /libros/7?x=1` llega al servicio con la misma ruta y los mismos parámetros.
- Con el servicio apagado, la respuesta es 504, no una espera sin fin.

**Qué va en el gateway:** CORS, revisión de la sesión, límite de peticiones y registro. **Qué no va:** reglas del negocio. Si el gateway sabe cuántos libros se permiten, ya hay dos lugares que cambiar.

---

## 13. Sesión entre varios servicios

Cómo se hace un JWT, cómo se renueva y cómo se manejan los roles ya está en [Iniciar sesión con JWT](../../../08-8vo-cuatrimestre/Desarrollo-web-profesional/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#8-iniciar-sesi%C3%B3n-con-jwt). Con varios servicios aparece una pregunta nueva: ¿todos deben conocer la clave secreta?

No. Si la conocen todos, cualquiera puede **fabricar** sesiones. La solución es un par de llaves:

| Llave | Quién la tiene | Para qué |
|---|---|---|
| **Privada** | Solo el servicio de acceso | Firmar |
| **Pública** | Todos | Comprobar la firma |

Es como el sello de una notaría: cualquiera puede reconocerlo, pero solo la notaría lo tiene.

```mermaid
sequenceDiagram
    participant N as Navegador
    participant A as Acceso
    participant P as Préstamos
    N->>A: Correo y contraseña
    A-->>N: Token firmado con la llave privada
    P->>A: GET /.well-known/jwks.json
    A-->>P: Llaves públicas
    N->>P: Petición con el token
    P->>P: Comprueba la firma sin preguntar a nadie
```

**JWKS** es la lista de llaves públicas en JSON. Cada una tiene un `kid`, su nombre, para poder cambiarlas sin cerrar todas las sesiones.

```js
import { createRemoteJWKSet, jwtVerify } from 'jose';

const llaves = createRemoteJWKSet(new URL('https://acceso.ejemplo.com/.well-known/jwks.json'));

const { payload } = await jwtVerify(token, llaves, {
  issuer: 'acceso',
  audience: 'biblioteca',
  algorithms: ['RS256'],
});
```

Hay que indicar los tres: quién lo emitió, para quién es y qué algoritmo se acepta. Si alguien cambia los permisos dentro del token, la firma deja de coincidir y se rechaza.

### Buenas prácticas

| Práctica | Motivo |
|---|---|
| Token de acceso de 5 a 15 minutos | Si se lo roban, dura poco |
| Token de renovación en una cookie `HttpOnly` | JavaScript no puede leerlo |
| Cambiar el de renovación en cada uso | Si aparece uno ya usado, alguien lo copió: se cierran todas las sesiones |
| Una sola renovación a la vez en el navegador | Cinco peticiones simultáneas gastarían el mismo token |
| Revisar permisos (`prestamos:crear`), no roles (`admin`) | Un rol nuevo no obliga a cambiar el código |
| Lista de tokens anulados en Redis | Para cerrar una sesión antes de que venza |
| Límite de intentos al entrar | Evita probar miles de contraseñas |

---

## 14. Encender todo con un comando

Con cuatro servicios se necesitan cuatro terminales. Una **CLI** (programa de terminal) puede preguntar cuáles encender y juntar sus mensajes.

```bash
pnpm add @inquirer/prompts chalk
```

```js
// dev.mjs
import { spawn } from 'node:child_process';
import { checkbox } from '@inquirer/prompts';
import chalk from 'chalk';

const WINDOWS = process.platform === 'win32';
const SERVICIOS = {
  gateway:   { carpeta: 'api-gateway', color: 'magenta', obligatorio: true },
  prestamos: { carpeta: 'prestamos',   color: 'cyan' },
  catalogo:  { carpeta: 'catalogo',    color: 'yellow' },
};

const elegidos = await checkbox({
  message: '¿Qué servicios levanto?',
  choices: Object.entries(SERVICIOS).map(([clave, s]) => ({
    value: clave,
    name: clave,
    checked: true,
    disabled: s.obligatorio ? 'siempre activo' : false,
  })),
});

const procesos = [];
for (const clave of new Set(['gateway', ...elegidos])) {
  const { carpeta, color } = SERVICIOS[clave];
  const hijo = spawn('pnpm start:dev', { cwd: carpeta, shell: true });
  const prefijo = chalk[color](`[${clave}]`);
  hijo.stdout.on('data', (d) => process.stdout.write(`${prefijo} ${d}`));
  hijo.stderr.on('data', (d) => process.stderr.write(`${prefijo} ${d}`));
  procesos.push(hijo);
}

process.on('SIGINT', () => {                       // Ctrl + C
  for (const hijo of procesos) {
    if (WINDOWS) spawn('taskkill', ['/pid', String(hijo.pid), '/T', '/F']);
    else hijo.kill();
  }
});
```

- **`spawn`** enciende otro programa y permite leer lo que escribe mientras trabaja.
- **`shell: true`** hace falta en Windows, donde `pnpm` es un archivo `.cmd`. El comando está fijo en el código: nunca se arma con texto que escriba alguien más.
- **`SIGINT`** es la señal de Ctrl + C. Sin atenderla, los servicios quedan encendidos y sus puertos, ocupados. En Windows, `/T` cierra también los programas que cada uno abrió.

Otra opción sin programar es [`concurrently`](https://www.npmjs.com/package/concurrently). La CLI propia vale la pena cuando hay pasos extra, como revisar que Docker esté encendido.

---

## 15. Errores frecuentes

| Mensaje | Causa | Solución |
|---|---|---|
| `P2021: The table does not exist` | Se cambió el modelo sin crear la migración | `npx prisma migrate dev` |
| `Cannot find module '@prisma/client-runtime-utils'` | pnpm 11 no leyó `.npmrc` | Pasar los ajustes a `pnpm-workspace.yaml` |
| `Cannot find module 'dist/main'` | Se compiló también un `.ts` de la raíz y todo quedó en `dist/src` | Excluir ese archivo en `tsconfig.build.json` |
| `Nest can't resolve dependencies` | Falta el servicio en `providers` o en `exports` | Agregarlo |
| `ECONNREFUSED 127.0.0.1:5432` | La base no está encendida | `docker compose up -d` |
| `password authentication failed` | Otra base ocupa el puerto, o el volumen guarda la contraseña anterior | Cambiar el puerto o borrar el volumen de prueba |
| `EADDRINUSE` | El puerto ya está ocupado | Cerrar el otro programa o cambiar `PORT` |

---

## 16. Glosario

| Término | Significado |
|---|---|
| **CORS** | Regla del navegador sobre qué páginas pueden llamar a una API |
| **Inyección de dependencias** | Recibir lo que se necesita en lugar de crearlo |
| **ORM** | Herramienta que permite usar la base con objetos en lugar de SQL |
| **Proxy inverso** | Servidor que recibe peticiones y las reenvía a otros |
| **TTL** | Tiempo que dura guardado un dato |
| **Upstream** | El servicio al que el gateway reenvía |
| **UUID** | Identificador largo que casi no se puede repetir |

---

## 17. Preguntas de repaso

<details>
<summary><strong>¿Por qué cada servicio tiene su propia base?</strong></summary>

Para poder cambiar sus tablas sin romper a los demás. Si dos escriben en la misma, ya no se pueden publicar por separado.

</details>

<details>
<summary><strong>¿Qué pasa si se guarda un préstamo y no se borra la caché?</strong></summary>

La lista sigue mostrando los datos anteriores hasta que venza. La persona cree que no se guardó y lo intenta otra vez.

</details>

<details>
<summary><strong>El programa compila y arranca, pero toda consulta da 500 con P2021. ¿Qué falta?</strong></summary>

Una migración. El modelo de Prisma cambió, pero la base sigue con las tablas anteriores.

</details>

<details>
<summary><strong>¿Por qué el servicio de préstamos no debe tener la llave privada?</strong></summary>

Porque con ella se fabrican sesiones. Si alguien entra a ese servicio, podría hacerse pasar por cualquiera. Con la pública solo puede comprobarlas.

</details>

<details>
<summary><strong>¿Dónde pondrías el límite de tres libros: en el gateway o en el servicio?</strong></summary>

En el servicio de préstamos, que es el dueño de esa regla y de los datos para revisarla.

</details>

---

## 18. Para profundizar

- [Documentación de NestJS](https://docs.nestjs.com/)
- [Prisma con PostgreSQL](https://www.prisma.io/docs)
- [Ajustes de pnpm](https://pnpm.io/settings)
- [Patrones de microservicios](https://microservices.io/patterns/)
- [Curso de Redis](https://university.redis.io/)

---

[Interfaces con Next.js](Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos de la unidad](Trabajos/README.md) · [Volver a la materia](../README.md)
