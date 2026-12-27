# Cadena de bloques

Cadena de bloques sencilla que registra transacciones, mina bloques con SHA-256 y detecta si alguien cambió un dato.

## Objetivo

Entender cómo se enlazan los bloques con su hash y para qué sirve la prueba de trabajo. El objetivo se deduce del código.

| Requisito | Dónde | Estado |
|---|---|---|
| Bloques enlazados por su hash | [block.py](block.py) | Cumple |
| Prueba de trabajo con dificultad ajustable | `mine_block()` | Cumple |
| Registrar transacciones y calcular saldos | `add_transaction()`, `get_balance()` | Cumple parcialmente: no revisa el saldo |
| Detectar un bloque modificado | `is_chain_valid()` | Cumple parcialmente: no revisa el primero |

## Cómo funciona

```mermaid
flowchart TD
    A["add_transaction<br/>guarda en pendientes"] --> B["mine_pending_transactions<br/>crea un bloque"]
    B --> C{"¿El hash empieza<br/>con 0000?"}
    C -->|No| D["nonce + 1<br/>calcula otra vez"] --> C
    C -->|Sí| E["Se agrega a la cadena"]
    E --> F["La recompensa del minero<br/>queda pendiente"]
```

El hash de cada bloque se calcula con su número, fecha, transacciones, hash anterior y *nonce*. Si cambia cualquiera, el hash ya no coincide.

| Dificultad | Intentos en una prueba | Tiempo |
|---|---|---|
| 3 | 2 179 | 0.02 s |
| 4 | 23 969 | 0.18 s |
| 5 | 1 124 445 | 8.3 s |

Los intentos cambian en cada ejecución. En promedio, cada cero más los multiplica por 16.

## Ejecución

Necesitas Python 3.9 o posterior. No usa bibliotecas externas.

```bash
python blockchain.py
```

Parte de la salida:

```text
7. Balances de las cuentas:
Alice: -65
Bob: 25
Carlos: 45
Diana: -5
Minero1: 20
Minero2: 10

8. Validando integridad del blockchain...
¿Blockchain válido? ✓ SÍ

9. Demostrando seguridad: Intentando manipular un bloque...
Modificando la primera transacción del bloque 1...
Validando blockchain después de la manipulación...
Hash inválido en bloque 1
¿Blockchain válido? ✗ NO (Manipulación detectada!)
```

Los hash y las fechas son distintos en cada ejecución.

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** Python 3.12, la demostración completa y casos con saldo insuficiente, cantidades negativas y bloques alterados.

### Lo que está bien

- Separa el bloque de la cadena en dos clases claras.
- Usa `sort_keys=True` al convertir a JSON. Así, el mismo bloque da siempre el mismo hash.
- La validación revisa tres cosas: el hash, el enlace y la dificultad.
- La demostración altera un bloque y comprueba que se detecta.

### Errores y cómo corregirlos

> **Permite gastar dinero que no se tiene.** [blockchain.py](blockchain.py#L41-L60), líneas 41 a 60.
> **Por qué está mal:** no revisa el saldo ni el signo. En la misma demostración Alice termina en −65. También acepta una cantidad negativa, que le quita dinero a quien la recibe.
> **Cómo mejorarlo:** comprobarlo antes de guardar la transacción:
>
> ```python
> if amount <= 0:
>     raise ValueError("La cantidad debe ser mayor que cero")
> if self.get_balance(sender) < amount:
>     raise ValueError(f"{sender} no tiene saldo suficiente")
> ```
>
> Con esto, la demostración necesita dar saldo inicial a las cuentas.

> **No revisa el bloque génesis.** [blockchain.py](blockchain.py#L137), línea 137.
> **Por qué está mal:** el ciclo empieza en 1. Al agregarle una transacción inventada al primer bloque, la cadena siguió apareciendo como válida.
> **Cómo mejorarlo:** antes del ciclo, comparar `self.chain[0].hash` con `self.chain[0].calculate_hash()`.

### Mejoras opcionales

- **Explicar el límite de la demostración.** Si después de cambiar un dato se vuelven a minar los bloques, la cadena queda válida otra vez. Con dificultad 4 y dos bloques tomó 1.6 segundos. Lo que protege a una red real es que hay muchas copias.
- Firmar cada transacción, para que solo el dueño pueda enviar su dinero.
- Usar `Decimal` para las cantidades. Con `float`, `0.1 + 0.2` da `0.30000000000000004`.
- Copiar las transacciones pendientes al crear el bloque, para que nada de fuera pueda modificarlas.

## Conceptos para repasar

- [Funciones hash](../../Guia%20de%20estudio%20-%20Teoria.md#5-funciones-hash)
- [Cadena de bloques y prueba de trabajo](../../Guia%20de%20estudio%20-%20Teoria.md#8-cadena-de-bloques)
- Firma digital

[Volver a los trabajos](../README.md)
