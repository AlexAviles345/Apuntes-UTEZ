# Patrones, Git avanzado y arquitecturas en la nube

Tres decisiones que se toman antes de que el proyecto crezca: dónde va cada parte del código, cómo deshacer un error sin perder trabajo y qué servicios de la nube elegir sin pagar de más.

## Tabla de Contenidos

1. [Reconocer un patrón](#1-reconocer-un-patrón)
2. [Dónde va cada cosa](#2-dónde-va-cada-cosa)
3. [Cuando los if crecen: Strategy](#3-cuando-los-if-crecen-strategy)
4. [Depender de un proveedor: Adapter](#4-depender-de-un-proveedor-adapter)
5. [Avisar y vigilar estados: Observer y State](#5-avisar-y-vigilar-estados-observer-y-state)
6. [Crear y simplificar: Factory y Facade](#6-crear-y-simplificar-factory-y-facade)
7. [Cuándo sobra un patrón](#7-cuándo-sobra-un-patrón)
8. [Mapa de Git](#8-mapa-de-git)
9. [Deshacer: revert y reset](#9-deshacer-revert-y-reset)
10. [Reescribir la historia: rebase](#10-reescribir-la-historia-rebase)
11. [Recuperar y copiar: reflog y cherry-pick](#11-recuperar-y-copiar-reflog-y-cherry-pick)
12. [Leer un diagrama de AWS](#12-leer-un-diagrama-de-aws)
13. [Cuatro arquitecturas que se repiten](#13-cuatro-arquitecturas-que-se-repiten)
14. [De qué se compone el costo](#14-de-qué-se-compone-el-costo)
15. [Calcular un presupuesto](#15-calcular-un-presupuesto)
16. [Glosario](#16-glosario)
17. [Preguntas de repaso](#17-preguntas-de-repaso)
18. [Para profundizar](#18-para-profundizar)

---

## 1. Reconocer un patrón

Un **patrón de diseño** es un nombre para una solución que ya se repitió muchas veces. Seguramente ya usaste varios sin saber cómo se llaman:

| ¿Hiciste esto? | Se llama |
|---|---|
| Pasar las consultas SQL a otra clase | Repository |
| Crear un servicio para que el controlador no haga todo | Service Layer |
| Definir una clase con los campos que acepta tu API | DTO |
| Recibir un servicio en el constructor | Inyección de dependencias |
| Encerrar el uso de una API externa en un solo archivo | Adapter |
| Mandar un correo cuando se guarda algo | Observer |

Qué es un patrón, las tres familias, Singleton, MVC y los patrones de microservicios ya están en [Patrones de diseño](../../../07-7mo-cuatrimestre/Arquitecturas-de-software/Unidad-3/Guia%20de%20estudio%20-%20Teoria.md). Aquí se parte del **problema** en el código y se llega al patrón. Todos los ejemplos son de una paquetería y están en TypeScript.

| Familia | De qué se ocupa | Ejemplos |
|---|---|---|
| **Creación** | Cómo se crean los objetos | Factory, Singleton |
| **Estructura** | Cómo se conectan | Adapter, Facade |
| **Comportamiento** | Cómo se reparten el trabajo | Strategy, Observer, State |

---

## 2. Dónde va cada cosa

Este controlador funciona, pero hace cuatro trabajos a la vez:

```ts
@Post()
async registrar(@Body() body: any) {
  if (!body.destino || body.kilos <= 0) throw new BadRequestException();   // validar
  const precio = 60 + body.kilos * 8;                                      // regla
  await this.db.query('INSERT INTO paquetes ...', [body.destino, precio]); // guardar
  await this.correo.enviar(body.email, 'Tu paquete fue registrado');       // avisar
  return { mensaje: 'Listo' };
}
```

Si mañana los paquetes también se registran desde un archivo de Excel, habría que copiar la regla del precio. Y para probarla hace falta una base de datos.

| Pieza | Responsabilidad | Lo que **no** debe hacer |
|---|---|---|
| **Controller** | Recibir la petición y devolver la respuesta | Calcular precios |
| **DTO** | Decir qué campos entran y con qué formato | Consultar la base |
| **Service** | Aplicar las reglas del negocio | Conocer HTTP o SQL |
| **Repository** | Leer y guardar | Decidir si algo se permite |

```mermaid
flowchart LR
    P["Petición"] --> C["Controller<br>+ DTO"] --> S["Service"] --> R["Repository"] --> D[("Base")]
```

La regla queda sola y se puede probar sin base de datos:

```ts
interface RepositorioPaquetes {
  guardar(p: Omit<Paquete, 'id'>): Promise<Paquete>;
}

class ServicioPaquetes {
  constructor(private readonly repo: RepositorioPaquetes) {}

  async registrar(destino: string, kilos: number) {
    if (kilos <= 0 || kilos > 30) throw new ErrorDeRegla('El peso va de 0 a 30 kg');
    return this.repo.guardar({ destino, kilos });
  }
}

// En una prueba basta con un repositorio de mentira
const enMemoria: RepositorioPaquetes = { guardar: async (p) => ({ id: 1, ...p }) };
const servicio = new ServicioPaquetes(enMemoria);
```

A que el servicio **reciba** su repositorio, en lugar de crearlo, se le llama **inyección de dependencias**. NestJS y Spring lo hacen solos.

---

## 3. Cuando los if crecen: Strategy

Al principio son dos opciones. Después llegan el envío exprés, el de fin de semana y el de clientes frecuentes, y el `if` ocupa una pantalla completa.

**Strategy** guarda cada variante por separado. Todas responden a lo mismo:

```ts
interface Envio {
  costo(kilos: number): number;
}

const envios: Record<string, Envio> = {
  normal:  { costo: (kg) => 60 + kg * 8 },
  urgente: { costo: (kg) => 120 + kg * 15 },
  recoger: { costo: () => 0 },
};

function cotizar(tipo: string, kilos: number) {
  const envio = envios[tipo];
  if (!envio) throw new Error(`Tipo de envío desconocido: ${tipo}`);
  return envio.costo(kilos);
}

cotizar('normal', 4);   // 92
cotizar('urgente', 4);  // 180
```

Agregar una variante es agregar una línea; las demás no se tocan.

> No hay que cambiar todos los `if`. Un `if` con dos casos que nunca crecerán es más claro que tres clases.

---

## 4. Depender de un proveedor: Adapter

El sistema pide distancias a un servicio de mapas. Si sus nombres (`from`, `meters`) aparecen en veinte archivos, cambiar de proveedor cuesta veinte cambios.

**Adapter** traduce al proveedor para que hable el idioma de tu sistema. Es el enchufe de viaje: tu cargador no cambia, cambia el adaptador.

```ts
interface Mapa {                                  // lo que necesita tu sistema
  distanciaKm(origen: string, destino: string): Promise<number>;
}

class MapaProveedorA implements Mapa {            // el único que conoce al proveedor
  async distanciaKm(origen: string, destino: string) {
    const r = await proveedorA.route({ from: origen, to: destino });
    return r.meters / 1000;
  }
}
```

Sirve para mapas, pagos, correo, almacenamiento de archivos y modelos de inteligencia artificial. También ayuda en las pruebas: se usa un `Mapa` de mentira y no se gastan llamadas reales.

---

## 5. Avisar y vigilar estados: Observer y State

### Observer: que cada quien se entere solo

Al entregar un paquete hay que avisar al cliente, escribir en la bitácora y cobrar la comisión. Si el servicio llama a los tres, los conoce a los tres.

Con **Observer**, el servicio solo anuncia lo que pasó:

```ts
import { EventEmitter } from 'node:events';

const eventos = new EventEmitter();
eventos.on('paquete.entregado', (p) => avisarCliente(p));
eventos.on('paquete.entregado', (p) => escribirBitacora(p));

eventos.emit('paquete.entregado', paquete);   // no sabe quién escucha
```

**Cuidado:** este aviso vive en la memoria. Si el servidor se reinicia a la mitad, se pierde. Para avisos importantes o entre servicios se usa una cola, como RabbitMQ o SQS.

### State: no todos los cambios se permiten

Un paquete entregado no puede volver a estar "en camino". Si el estado es solo un texto, cualquiera puede escribir lo que sea.

```mermaid
stateDiagram-v2
    [*] --> registrado
    registrado --> en_camino
    registrado --> cancelado
    en_camino --> entregado
    en_camino --> devuelto
```

```ts
const pasos: Record<string, string[]> = {
  registrado: ['en_camino', 'cancelado'],
  en_camino:  ['entregado', 'devuelto'],
  entregado:  [],
  devuelto:   [],
  cancelado:  [],
};

function avanzar(actual: string, nuevo: string) {
  if (!pasos[actual]?.includes(nuevo)) {
    throw new Error(`No se puede pasar de ${actual} a ${nuevo}`);
  }
  return nuevo;
}
```

Esta tabla es una versión sencilla de **State**. El patrón completo usa una clase por estado y conviene cuando cada uno se comporta muy distinto.

---

## 6. Crear y simplificar: Factory y Facade

### Factory: un solo lugar para crear

```ts
interface Aviso { enviar(texto: string): string; }

class AvisoCorreo implements Aviso { enviar(t: string) { return `correo: ${t}`; } }
class AvisoSms    implements Aviso { enviar(t: string) { return `sms: ${t.slice(0, 160)}`; } }

function crearAviso(canal: 'correo' | 'sms'): Aviso {
  return canal === 'correo' ? new AvisoCorreo() : new AvisoSms();
}
```

Se confunde mucho con Strategy. La diferencia está en la pregunta:

| Patrón | Pregunta | En la paquetería |
|---|---|---|
| **Factory** | ¿Qué objeto creo? | Aviso por correo o por SMS |
| **Strategy** | ¿De qué forma lo hago? | Cobrar como normal o como urgente |

Muchas veces van juntos: la fábrica elige la estrategia y el resto del código la usa.

### Facade: una puerta para algo complicado

Preparar una entrega toca cuatro piezas. **Facade** ofrece un solo método:

```ts
class EntregaFacade {
  constructor(
    private readonly paquetes: ServicioPaquetes,
    private readonly mapa: Mapa,
  ) {}

  async preparar(destino: string, kilos: number) {
    const paquete = await this.paquetes.registrar(destino, kilos);
    const km = await this.mapa.distanciaKm('Bodega', destino);
    const precio = cotizar('normal', kilos);
    eventos.emit('paquete.registrado', paquete);
    return { paquete, km, precio };
  }
}
```

El controlador llama a `preparar` y no sabe cuántos pasos hay detrás.

---

## 7. Cuándo sobra un patrón

**Sobreingeniería** es usar más piezas de las que el problema necesita.

| Señal | Qué hacer |
|---|---|
| Una interfaz con una sola implementación y ningún plan de otra | Quitar la interfaz |
| Un servicio que solo llama al repositorio | Está bien si se espera que crezca; si no, sobra |
| Hay que abrir seis archivos para leer una suma | Juntar |
| Nadie puede decir qué problema resuelve | Quitarlo |

**Orden recomendado:** primero que funcione, después que se repita y solo entonces el patrón. Si no hay repetición ni cambio a la vista, no hay nada que resolver.

---

## 8. Mapa de Git

Los comandos básicos (`clone`, `add`, `commit`, `push`, ramas y conflictos) están en la [Guía de Git y GitHub](../../../03-3er-cuatrimestre/Integradora-I/Guia%20de%20Git%20y%20GitHub.md). Lo que sigue es para cuando algo ya salió mal.

Un cambio pasa por tres lugares:

```mermaid
flowchart LR
    T["Carpeta de trabajo<br>lo que editas"] -- "git add" --> I["Preparado<br>lo que irá en el commit"] -- "git commit" --> H["Historia<br>los commits"]
```

Dos palabras que aparecen en todos los mensajes:

- **Rama:** una etiqueta que apunta a un commit. Avanza sola con cada commit nuevo.
- **`HEAD`:** la etiqueta que dice dónde estás parado. `HEAD~1` es el commit anterior.

```bash
git log --oneline --graph --all    # ver todas las ramas y dónde está HEAD
```

### Visitar el pasado sin romper nada

```bash
git switch --detach 93e50cf    # la carpeta queda como en ese commit
git switch main                # volver
```

A ese estado se le llama **detached HEAD**: estás en un commit, no en una rama. Se puede mirar y probar. Si haces commits ahí y te vas, no quedan en ninguna rama; para conservarlos, `git switch -c rama-nueva`.

---

## 9. Deshacer: revert y reset

| | `git revert` | `git reset` |
|---|---|---|
| **Qué hace** | Agrega un commit que deshace otro | Mueve la rama a un commit anterior |
| **La historia** | Se conserva | Cambia |
| **¿Ya lo subiste?** | Es la opción correcta | Causa problemas a los demás |
| **Comparación** | Escribir una nota de corrección | Arrancar la hoja |

```bash
git revert a82c71f     # crea un commit nuevo con lo contrario
```

`git reset` tiene tres intensidades. Las tres mueven la rama; cambia qué pasa con tus archivos:

| Comando | Commit | Preparado | Archivos | Para qué |
|---|---|---|---|---|
| `git reset --soft HEAD~1` | Se quita | Se queda | Se quedan | Olvidaste un archivo o te equivocaste de mensaje |
| `git reset --mixed HEAD~1` | Se quita | Se vacía | Se quedan | Separar un commit en dos |
| `git reset --hard HEAD~1` | Se quita | Se vacía | **Se pierden** | Descartar todo |

> `--hard` borra también los cambios que nunca guardaste en un commit, y esos **no se pueden recuperar**. Antes de usarlo, ejecuta `git status`.

---

## 10. Reescribir la historia: rebase

**Rebase** toma tus commits y los vuelve a aplicar sobre otra base. Son commits nuevos: su identificador cambia.

```text
Antes                          Después de: git rebase main

      D---E  mi-rama                         D'---E'  mi-rama
     /                                      /
A---B---C  main                  A---B---C  main
```

### Ordenar los commits antes de compartirlos

```bash
git rebase -i HEAD~4
```

Se abre una lista. Se cambia la primera palabra de cada línea:

```text
pick   1f3a2b9 feat: registrar paquetes
fixup  77c01de arreglo
reword 9be4410 cambios
pick   c3d9e52 test: peso máximo
```

| Palabra | Qué hace |
|---|---|
| `pick` | Lo deja igual |
| `reword` | Cambia el mensaje |
| `squash` | Lo une con el anterior y junta los mensajes |
| `fixup` | Lo une con el anterior y tira el mensaje |
| `drop` | Lo elimina |

### Mover una rama que salió del lugar equivocado

`hija` salió de `base`, pero debía salir de `main`:

```bash
git rebase --onto main base hija
#                 │    │    └── la rama que se mueve
#                 │    └── desde dónde se cortan los commits
#                 └── a dónde van
```

### Reglas para no hacer daño

1. No hagas rebase de una rama en la que otra persona también trabaja.
2. Si ya la habías subido, usa `git push --force-with-lease`, no `--force`: se detiene si alguien subió algo que no tienes.
3. Si te pierdes a la mitad, `git rebase --abort` deja todo como estaba.

---

## 11. Recuperar y copiar: reflog y cherry-pick

### reflog: el historial de tus movimientos

`git log` muestra commits. `git reflog` muestra **por dónde has pasado**, incluso los commits que ya no están en ninguna rama.

```bash
git reset --hard HEAD~2          # ¡era la rama equivocada!
git reflog
# 04184ac HEAD@{0}: reset: moving to HEAD~2
# ab2bab5 HEAD@{1}: commit: test: peso máximo
git reset --hard ab2bab5         # de vuelta
```

Es solo de tu computadora y Git limpia lo antiguo con el tiempo, normalmente después de 30 a 90 días.

### cherry-pick: copiar un commit

Hiciste un arreglo en la rama equivocada:

```bash
git log --oneline -1             # a82c71f fix: peso negativo
git switch main
git switch -c hotfix/peso
git cherry-pick a82c71f          # lo copia aquí
git switch rama-equivocada
git reset --hard HEAD~1          # y se quita de allá, si no se había subido
```

### ¿Qué uso?

| Qué pasó | Comando |
|---|---|
| Subí un error a `main` | `git revert` |
| El mensaje del último commit está mal y no lo he subido | `git commit --amend` |
| Hice commit demasiado pronto | `git reset --soft HEAD~1` |
| Tengo seis commits que dicen "arreglo" | `git rebase -i` |
| Borré una rama sin querer | `git reflog` y `git branch nombre <hash>` |
| Necesito un solo commit de otra rama | `git cherry-pick` |
| Quiero dejar esto a un lado un momento | `git stash` y después `git stash pop` |

---

## 12. Leer un diagrama de AWS

Un diagrama de nube responde tres preguntas: por dónde entra la gente, dónde se ejecuta el código y dónde quedan los datos.

| Pieza | Qué hace | Señal de que falta |
|---|---|---|
| **CloudFront** | Entrega archivos desde un lugar cercano al usuario | Imágenes lentas lejos del servidor |
| **WAF** | Filtra peticiones maliciosas antes de que entren | Formularios públicos sin protección |
| **Balanceador (ALB)** | Reparte peticiones y saca del grupo al servidor que falla | Un solo servidor recibe todo |
| **EC2** | Servidor virtual | — |
| **Auto Scaling** | Agrega y quita servidores según la carga | Se cae en horas pico o sobra de noche |
| **Lambda** | Ejecuta código solo cuando se necesita | Un servidor encendido para diez visitas al día |
| **RDS** | Base de datos relacional administrada | Respaldos hechos a mano |
| **DynamoDB** | Base por clave, muy rápida | — |
| **ElastiCache (Redis)** | Guarda en memoria lo que se consulta mucho | La base responde mil veces lo mismo |
| **S3** | Guarda archivos | Fotos guardadas en el disco del servidor |

EC2, RDS, grupos de seguridad y API Gateway se explican paso a paso en [Publicar una aplicación en la nube](../../../05-5to-cuatrimestre/Base-de-datos-para-c%C3%B3mputo-en-la-nube/Unidad-3/Guia%20de%20estudio%20-%20Teoria.md).

### Regiones y zonas

Una **región** es una zona del mundo con varios centros de datos: `us-east-1` está en Virginia y `mx-central-1`, en Querétaro. Dentro de cada región hay **zonas de disponibilidad**, que son centros separados entre sí.

Dos servidores en la misma zona no protegen de una falla de esa zona. Por eso los servidores y la réplica de la base se ponen en zonas distintas.

### Réplica y Multi-AZ no son lo mismo

| | Réplica de lectura | Multi-AZ |
|---|---|---|
| **Para qué** | Repartir consultas | Seguir funcionando si falla la principal |
| **¿Recibe consultas?** | Sí | En la modalidad de una copia, no |
| **¿Toma el control sola?** | No, hay que promoverla | Sí, en uno o dos minutos |

---

## 13. Cuatro arquitecturas que se repiten

### Sitio con formulario

```mermaid
flowchart LR
    U["Visitante"] --> C["CloudFront"] --> S["S3<br>página"]
    U --> L["Lambda<br>recibe el formulario"] --> D[("DynamoDB")]
```

La página se descarga de S3 y es el **navegador** quien llama a Lambda. Cuesta centavos si nadie entra.

### Aplicación con usuarios

```mermaid
flowchart LR
    U["Usuario"] --> W["WAF"] --> B["ALB"]
    B --> E1["EC2 zona A"]
    B --> E2["EC2 zona B"]
    E1 --> R[("RDS Multi-AZ")]
    E2 --> R
    E1 --> S["S3"]
    E2 --> S
```

Es el punto de partida para casi cualquier sistema con sesión y base de datos. Las fotos las guarda la aplicación en S3, no la base.

### Tienda con mucha lectura

```mermaid
flowchart LR
    B["ALB"] --> E["EC2 en Auto Scaling"]
    E -- "1. ¿lo tienes?" --> C[("Redis")]
    E -- "2. si no" --> R[("RDS")]
```

La aplicación pregunta primero a Redis y, si no está, a la base. Redis **no** consulta la base por su cuenta: en un diagrama, la flecha a RDS sale de la aplicación.

### Video o archivos pesados

```mermaid
flowchart LR
    U["Usuario"] --> C["CloudFront"]
    C --> S["S3<br>videos"]
    C --> B["ALB"] --> E["API en EC2"] --> D[("DynamoDB")]
```

El video nunca pasa por los servidores. Ellos solo entregan la lista, los permisos y el avance de cada persona.

### Preguntas para revisar cualquier diagrama

1. Si apago un servidor cualquiera, ¿sigue funcionando? Si no, es un **punto único de falla**.
2. ¿La base de datos está expuesta a internet? No debería.
3. ¿Qué pasa si llegan diez veces más personas en un minuto?
4. ¿Las flechas dicen quién llama a quién, o solo unen dibujos?
5. ¿Hay algo que nadie usa? Cada pieza cuesta y se mantiene.

---

## 14. De qué se compone el costo

| Se paga por | Servicios | Qué significa |
|---|---|---|
| **Tiempo encendido** | EC2, RDS, ElastiCache, balanceador | Cobra aunque nadie entre |
| **Uso** | Lambda, DynamoDB bajo demanda | Cero visitas, casi cero costo |
| **Espacio** | S3, discos | Por GB al mes |
| **Salida de datos** | Transferencia a internet, CloudFront | Lo que más sorprende en la factura |

Un mes se calcula con **730 horas**. Con los precios de Linux bajo demanda en Virginia que se usaron en los trabajos de la unidad:

| Servidor | Por hora | Por mes |
|---|---|---|
| T3 medium | $0.0416 | $30.37 |
| M5 large | $0.0960 | $70.08 |
| M6i 2xlarge | $0.3840 | $280.32 |
| M8g 2xlarge | $0.3590 | $262.10 |

Los precios cambian y varían por región. Antes de decidir se confirman en la [calculadora de AWS](https://calculator.aws/).

### Lo que suele faltar en un presupuesto

- **Descarga de datos.** CloudFront regala el primer TB al mes en el plan de pago por uso y cobra el resto por GB.
- **Discos** de los servidores y respaldos.
- **La copia de la base:** Multi-AZ cuesta aproximadamente el doble.
- **Registros** en CloudWatch.
- **Direcciones IPv4 públicas**, que se cobran por hora.

### Leer el nombre de un servidor

`m8g.2xlarge` se lee por partes:

| Parte | Significa |
|---|---|
| `m` | Familia. `t`: ráfagas; `m`: equilibrada; `c`: procesador; `r`: memoria |
| `8` | Generación. Entre más alta, más nueva |
| `g` | Procesador Graviton (ARM). `i` es Intel y `a`, AMD |
| `2xlarge` | Tamaño |

Un programa compilado para Intel no corre tal cual en ARM. Con Docker hay que construir la imagen para los dos, por eso no conviene mezclar tipos detrás del mismo balanceador.

---

## 15. Calcular un presupuesto

Lambda cobra dos cosas: las llamadas y los **GB-segundo** (memoria por tiempo). Para 10 millones de llamadas al mes, de 0.5 segundos y con 440 MB:

```text
Llamadas:   10 millones × $0.20 por millón                    = $ 2.00
Duración:   10,000,000 × 0.5 s × (440 ÷ 1024) GB = 2,148,438 GB-s
            2,148,438 × $0.0000166667                         = $35.81
Total sin descuento                                             $37.81

Capa gratuita: 1 millón de llamadas y 400,000 GB-s            − $ 6.87
Total                                                           $30.94
```

Ese total coincide con el del [trabajo de presupuestos](Trabajos/2.%20atinale-al-precio/README.md): la fila de Lambda muestra $37.81 y la suma de cómputo, $30.94.

### ¿Servidor o Lambda?

El mismo trabajo en un T3 medium cuesta $30.37, casi lo mismo. Con menos llamadas gana Lambda; con más, gana el servidor. Ese punto de cruce se calcula, no se adivina.

### Cómo gastar menos

| Medida | Qué cambia |
|---|---|
| Elegir el tamaño después de medir | Muchos servidores usan menos del 10 % de su procesador |
| Auto Scaling | De noche se queda el mínimo |
| Apagar lo de pruebas fuera de horario | 50 horas a la semana en lugar de 168 |
| Comprometerse a 1 o 3 años (*Savings Plans*) | Descuento por uso constante |
| Poner una alerta de presupuesto | Avisa antes de la sorpresa |

---

## 16. Glosario

| Término | Significado |
|---|---|
| **Alta disponibilidad** | Que siga funcionando aunque falle una parte |
| **Bajo demanda** | Pagar por hora, sin contrato |
| **CDN** | Red que guarda copias de archivos cerca de los usuarios |
| **DTO** | Objeto que define qué datos entran o salen |
| **Hash** | Identificador de un commit |
| **Punto único de falla** | Pieza que, si se cae, tira todo |
| **Réplica** | Copia de la base que se actualiza sola |
| **Sin servidor** (*serverless*) | El proveedor administra las máquinas; tú solo subes código |

---

## 17. Preguntas de repaso

<details>
<summary><strong>Un controlador valida, calcula, guarda y manda correo. ¿Qué sacarías primero?</strong></summary>

La regla del negocio, a un servicio. Es la parte que más cambia y la que más conviene probar sola.

</details>

<details>
<summary><strong>¿Factory o Strategy? Exportar un reporte en PDF, Excel o CSV.</strong></summary>

Las dos. Factory decide qué exportador crear según el formato, y Strategy hace que todos se usen igual.

</details>

<details>
<summary><strong>Subiste un commit con un error a la rama de todos. ¿revert o reset?</strong></summary>

`git revert`. Los demás ya tienen ese commit; si lo quitas de la historia, sus copias dejan de coincidir con la tuya.

</details>

<details>
<summary><strong>Hiciste <code>reset --hard</code> y desapareció un commit. ¿Se perdió?</strong></summary>

No. Su hash está en `git reflog`; con `git reset --hard <hash>` vuelve. Lo que sí se perdió son los cambios que no estaban en ningún commit.

</details>

<details>
<summary><strong>Un diagrama tiene CloudFront, un solo EC2 enorme, Redis y RDS. ¿Qué pasa en un evento con mucha gente?</strong></summary>

Ese EC2 es un punto único de falla. Aunque sea grande, si se reinicia no hay sitio. Son mejores varios servidores pequeños detrás de un balanceador, con Auto Scaling.

</details>

<details>
<summary><strong>¿Por qué una página de video puede costar mucho más que lo que suman sus servidores?</strong></summary>

Por la salida de datos. Diez mil personas viendo 2 GB son 20 TB, y eso se cobra por GB aunque los servidores no hayan trabajado.

</details>

---

## 18. Para profundizar

- [Catálogo de patrones](https://refactoring.guru/es/design-patterns/catalog), en español
- [Pro Git](https://git-scm.com/book/es/v2), libro gratuito
- [Marco de buena arquitectura de AWS](https://aws.amazon.com/es/architecture/well-architected/)
- [Precios de EC2](https://aws.amazon.com/es/ec2/pricing/on-demand/), [de Lambda](https://aws.amazon.com/es/lambda/pricing/) y [de CloudFront](https://aws.amazon.com/es/cloudfront/pricing/)

---

[Unidad anterior](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos de la unidad](Trabajos/README.md) · [Siguiente unidad](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md) · [Volver a la materia](../README.md)
