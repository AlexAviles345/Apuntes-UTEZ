# Análisis de un registro

Investigar qué pasó en una tienda en línea leyendo solo lo que anotó su registro.

## Objetivo

| Requisito | Estado |
|---|---|
| Clasificar los eventos en normales, sospechosos y críticos | Cumple parcialmente |
| Identificar fuerza bruta, inyección SQL, XSS y accesos restringidos | Cumple |
| Reconstruir lo ocurrido en orden | Cumple |
| Decidir si hubo un incidente | Cumple parcialmente |
| Reflexionar sobre qué registrar y qué no | Cumple |

El registro original no se conserva. [registro.log](registro.log) es uno **inventado** que sigue la misma historia. Las direcciones IP pertenecen a los rangos reservados para ejemplos.

## Cómo funciona

Cada línea tiene fecha, nivel, módulo, usuario, IP y mensaje:

```text
2026-03-05 09:13:22 WARN  [auth]     user=admin     ip=198.51.100.91 msg="Contrasena incorrecta" intento=2
```

Lo que cuenta el archivo:

```mermaid
sequenceDiagram
    participant U as Ana y Luis
    participant T as Tienda
    participant X as 198.51.100.91
    U->>T: 09:10 Inician sesión y compran
    X->>T: 09:13:20 Tres contraseñas para "admin"
    T-->>X: 09:13:25 Cuenta bloqueada
    X->>T: 09:13:44 Inyección SQL en la búsqueda
    T-->>X: Error 500
    X->>T: 09:13:45 XSS en un comentario
    X->>T: 09:14:05 Panel de administración
    T-->>X: Acceso denegado
    U->>T: 09:16 Cierran sesión
```

## Ejecución

Cuenta los avisos y errores por dirección. En PowerShell, dentro de esta carpeta:

```powershell
Select-String -Path registro.log -Pattern 'WARN|ERROR' |
  ForEach-Object { if ($_.Line -match 'ip=([\d.]+)') { $Matches[1] } } |
  Group-Object | Sort-Object Count -Descending | Select-Object Count, Name
```

En Git Bash, Linux o macOS:

```bash
grep -E ' (WARN|ERROR) ' registro.log | grep -oE 'ip=[0-9.]+' | sort | uniq -c | sort -rn
```

Las ocho líneas sospechosas vienen de `198.51.100.91`.

## Respuestas del trabajo

| Pregunta | Respuesta |
|---|---|
| ¿Qué es normal? | Los `INFO`: acciones comunes de los usuarios |
| ¿Qué es sospechoso? | Los `WARN`: una sola IP, en poco tiempo, prueba varias formas de entrar |
| ¿Qué es crítico? | Cuando ya se entró, se aprovechó una falla o el sistema se cayó, como el `ERROR` |
| ¿Evidencia de fuerza bruta? | Intentos seguidos hasta llegar al límite |
| ¿Evidencia de inyección SQL? | El aviso de las 09:13:44 |
| ¿Evidencia de XSS? | El aviso de las 09:13:45 |
| ¿Recurso restringido? | El panel de administración, a las 09:14:05 |
| ¿Hubo incidente? | Solo actividad sospechosa, porque no logró entrar |
| ¿Qué no se debe registrar? | Contraseñas, *tokens*, cookies de sesión y datos bancarios |
| ¿Qué faltó registrar? | La traza del error que provocó la inyección |

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Encuentra los cuatro ataques, pero dos conclusiones no se sostienen.
**Comprobado con:** lectura de cada respuesta y los dos comandos sobre el registro de ejemplo.

### Lo que está bien

- Identifica la IP y cada ataque con su hora exacta.
- Ordena los hechos y separa a los usuarios normales del atacante.
- Señala que faltaba la traza, que es justo lo que se necesita para saber qué falló.

### Errores y cómo corregirlos

> **Dice que el error 500 ocurrió porque la aplicación usaba consultas preparadas.**
> **Por qué está mal:** es al revés. Con una consulta preparada, `' OR '1'='1` se busca como un texto cualquiera: no encuentra productos y responde 200 con una lista vacía. Un error 500 sugiere que el texto **se unió a la consulta** y rompió su sintaxis.
> **Cómo mejorarlo:** tratar ese error como la pista más importante. Revisar la consulta de `/productos`, usar parámetros y volver a probar con una comilla.

> **Concluye que no hubo incidente porque el atacante no entró.**
> **Por qué está mal:** el registro no lo demuestra. La consulta con error pudo devolver información, y un ataque contra varias partes del sistema es un incidente aunque falle. Además, solo se ve lo que se anotó.
> **Cómo mejorarlo:** declararlo **incidente en investigación**, bloquear la IP, revisar si hubo otros accesos desde ella y confirmar si la falla existe. Se cierra con pruebas.

> **Clasifica por el nivel y no por el contenido.**
> **Por qué está mal:** un `INFO` también puede ser grave. Si después de los fallos apareciera `INFO Inicio de sesion correcto` desde la misma IP, sería la línea más importante del archivo.
> **Cómo mejorarlo:** revisar **todas** las líneas de la IP sospechosa, sin importar su nivel.

### Mejoras opcionales

- Agregar un identificador de petición para unir el aviso de las 09:13:44 con su error.
- Crear una alerta automática: más de 5 inicios fallidos por minuto desde una IP.

## Conceptos para repasar

- [Investigar un registro](../../Guia%20de%20estudio%20-%20Teoria.md#10-investigar-un-registro)
- [Qué anotar](../../Guia%20de%20estudio%20-%20Teoria.md#3-qué-anotar) y [qué no](../../Guia%20de%20estudio%20-%20Teoria.md#4-qué-no-anotar)

[Volver a los trabajos](../README.md)
