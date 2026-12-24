# Cajero automático en UML

El mismo sistema visto con seis tipos de diagramas: casos de uso, actividades, clases, secuencia, componentes y despliegue.

## Objetivo

Modelar un cajero automático según estas reglas:

- **Clientes:** depositan efectivo o cheque, retiran con o sin tarjeta, consultan saldo y movimientos, hacen recargas y transferencias, y cambian su NIP. Pueden imprimir o no el comprobante.
- **No clientes:** depositan, retiran, consultan y hacen recargas. Pagan comisión al retirar efectivo y al consultar.

| Diagrama | Estado |
|---|---|
| Casos de uso | Cumple parcialmente |
| Actividades | Cumple parcialmente |
| Clases | Cumple parcialmente, falta el retiro |
| Secuencia | Cumple parcialmente, un retiro no pide el NIP |
| Componentes | Cumple parcialmente |
| Despliegue | Cumple |

## Casos de uso

![Casos de uso del cajero para cliente y no cliente](imagenes/01-casos-de-uso.webp)

## Actividades

| Depositar | Retirar |
|---|---|
| ![Actividades para depositar efectivo o cheque](imagenes/02-actividades-depositar.webp) | ![Actividades para retirar con o sin tarjeta](imagenes/03-actividades-retirar.webp) |

| Consultar | Transferir o recargar |
|---|---|
| ![Actividades para consultar saldo y movimientos](imagenes/04-actividades-consultar.webp) | ![Actividades para transferir dinero o recargar un teléfono](imagenes/05-actividades-transferir-o-recargar.webp) |

Son la segunda versión. En la primera, las dos salidas de una decisión del depósito con cheque decían «Cantidad válida», y las dos de otra, «Operación aceptada». Quedó corregido:

![Primera versión del depósito, con etiquetas repetidas en el camino del cheque](imagenes/14-primera-version-depositar.webp)

## Clases

![Clases Cuenta, Tarjeta, Cliente, Depósito, Transferencia y otras](imagenes/06-clases.webp)

El primer borrador tenía solo tres clases, todavía sin relaciones:

![Primer borrador con las clases Usuario, Cliente y NoCliente](imagenes/15-primera-version-clases.webp)

## Secuencia

| Depositar efectivo | Depositar cheque |
|---|---|
| ![Secuencia para depositar efectivo](imagenes/07-secuencia-depositar-efectivo.webp) | ![Secuencia para depositar un cheque](imagenes/08-secuencia-depositar-cheque.webp) |

| Retirar con tarjeta | Retirar sin tarjeta |
|---|---|
| ![Secuencia para retirar con tarjeta](imagenes/09-secuencia-retirar-con-tarjeta.webp) | ![Secuencia para retirar sin tarjeta](imagenes/10-secuencia-retirar-sin-tarjeta.webp) |

![Secuencia para cambiar el NIP](imagenes/11-secuencia-cambiar-nip.webp)

## Componentes y despliegue

![Componentes de interfaz, operaciones y base de datos](imagenes/12-componentes.webp)

![Cajero con sus dispositivos conectado al servidor de base de datos](imagenes/13-despliegue.webp)

## Revisión del trabajo

**Resultado:** Cumple parcialmente.
**Comprobado con:** recorrido de cada camino, comparación entre los diagramas y con las reglas del enunciado.

### Lo que está bien

- Cubre la estructura, el comportamiento y la instalación del sistema.
- «Pagar comisión» usa `«include»` e «Imprimir recibo» usa `«extend»`, con las flechas en el sentido correcto.
- Los retiros verifican el saldo antes de descontar.
- El despliegue detalla los dispositivos físicos del cajero.

### Errores y cómo corregirlos

> **Se puede retirar con la tarjeta de otra persona.** Secuencia «Retirar con tarjeta».
> **Por qué está mal:** comprueba que la tarjeta exista y esté vigente, pero nunca pide el NIP ni la huella. El retiro sin tarjeta sí lo hace.
> **Cómo mejorarlo:** pedir el NIP antes de la cantidad y bloquear la tarjeta después de tres intentos.

```mermaid
sequenceDiagram
    actor C as Cliente
    participant I as Interfaz
    participant K as Cajero
    participant B as Banco
    C->>I: insertar tarjeta
    I->>K: leer tarjeta
    K->>B: validar vigencia
    B-->>K: vigente
    loop Hasta 3 intentos o NIP correcto
        I-->>C: pedir NIP
        C->>I: ingresar NIP
        I->>K: enviar NIP
        K->>B: validar NIP
        B-->>K: correcto o incorrecto
    end
    alt NIP correcto
        C->>I: ingresar cantidad
        I->>K: solicitar retiro
        K->>B: autorizar y descontar
        B-->>K: autorizado
        K-->>C: devolver tarjeta
        K-->>C: entregar efectivo
    else Tres intentos fallidos
        K->>B: bloquear tarjeta
        I-->>C: informar el bloqueo
    end
```

> **Hay respuestas invertidas al consultar.** Un número de cuenta «válido» muestra «inválido», y quien tiene movimientos ve «No tiene movimientos recientes».
> **Por qué está mal:** el diagrama indica lo contrario de lo que se quería. Quien lo programe repetirá el error.
> **Cómo mejorarlo:** intercambiar las etiquetas en esas dos decisiones.

> **El retiro nunca entrega el dinero.** Actividades «Retirar»: después de cobrar la comisión, imprime el comprobante y guarda los datos.
> **Por qué está mal:** falta el resultado principal. Tampoco revisa el saldo, aunque la secuencia sí lo hace.
> **Cómo mejorarlo:** agregar la decisión «¿Tiene saldo?» y la actividad «Entregar efectivo».

> **Un cliente hereda de un no cliente.** Diagrama de clases.
> **Por qué está mal:** la herencia significa «es un», y un cliente no es un no cliente.
> **Cómo mejorarlo:** crear una clase general `Usuario` y dos subclases. El primer borrador ya tenía esa clase.

> **Falta el retiro, y las operaciones repiten datos.** Depósito, recarga y transferencia tienen cada una su cuenta y su cantidad.
> **Por qué está mal:** el retiro es la función principal del cajero.
> **Cómo mejorarlo:** una clase abstracta `Transaccion` con lo común y una subclase por operación.

```mermaid
classDiagram
    class Usuario {
        <<abstract>>
        #String nombre
    }
    class Cliente {
        -String numeroCliente
    }
    class NoCliente
    class Cuenta {
        -String numero
        -BigDecimal saldo
        +consultarSaldo() BigDecimal
    }
    class Tarjeta {
        -String numero
        -Date vencimiento
        +validarNip(String) boolean
    }
    class Transaccion {
        <<abstract>>
        #Date fecha
        #BigDecimal monto
        #BigDecimal comision
        +ejecutar()* boolean
    }
    class Comprobante {
        +imprimir()
    }
    Usuario <|-- Cliente
    Usuario <|-- NoCliente
    Transaccion <|-- Retiro
    Transaccion <|-- Deposito
    Transaccion <|-- Transferencia
    Transaccion <|-- Recarga
    Cliente "1" --> "1..*" Cuenta : tiene
    Cuenta "1" --> "0..*" Tarjeta : tiene
    Usuario "1" --> "0..*" Transaccion : realiza
    Transaccion "0..*" --> "1" Cuenta : afecta
    Transaccion "1" --> "0..1" Comprobante : genera
```

> **Los números de tarjeta y teléfono son `int`.** También el NIP y el código de seguridad.
> **Por qué está mal:** un `int` de Java llega a 2,147,483,647. Una tarjeta de 16 dígitos no cabe y un NIP `0123` se guarda como `123`.
> **Cómo mejorarlo:** usar `String`. No son cantidades: nunca se suman.

> **La cuenta de destino no se verifica.** Secuencias de depósito: el usuario escribe `numCuentaDestino` y se consulta `numCuenta`. Además, el ciclo se repite mientras la «cuenta existe».
> **Por qué está mal:** se revisa otra cuenta, y el ciclo debe repetirse cuando **no** existe.
> **Cómo mejorarlo:** consultar `numCuentaDestino` y cambiar la condición a `[la cuenta no existe]`.

> **Las interfaces de los componentes están al revés.** «Registro de transferencia» aparece como algo que ofrece la interfaz de usuario.
> **Por qué está mal:** quien registra es el componente `Transferencia`. La interfaz solo lo **necesita**.
> **Cómo mejorarlo:** dibujar el círculo en `Transferencia` y el semicírculo en la interfaz de usuario.

### Mejoras opcionales

> **El cajero se conecta directamente a la base de datos.**
> **Por qué conviene cambiarlo:** cualquier cajero comprometido tendría acceso a todos los datos.
> **Cómo mejorarlo:** agregar un servidor de aplicaciones del banco entre ambos.

- Extender también los depósitos y los retiros con «Imprimir recibo».
- Usar un solo caso de uso «Retirar dinero» conectado a los dos actores, en vez de repetirlo.
- Poner un nombre a los paquetes en lugar de `Package1`.
- Usar un sistema operativo con soporte: Windows 8 dejó de recibir actualizaciones.
- Mostrar «Depósito correcto» después de guardar, no al mismo tiempo.

## Conceptos para repasar

- [Casos de uso](../../Guia%20de%20estudio%20-%20Teoria.md#4-diagrama-de-casos-de-uso)
- [Relaciones entre clases](../../Guia%20de%20estudio%20-%20Teoria.md#relaciones)
- [Diagrama de secuencia](../../Guia%20de%20estudio%20-%20Teoria.md#7-diagrama-de-secuencia)

[Volver a los trabajos](../README.md)
