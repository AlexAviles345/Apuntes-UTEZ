# Identificación de tipos de prueba

Análisis de tres situaciones reales del [sistema de gestión de citas](../../../../../03-3er-cuatrimestre/Integradora-I/Proyecto-integrador/README.md) para decidir qué tipo de prueba fue cada una.

## Objetivo

Objetivo inferido del contenido.

| Requisito | Estado |
|---|---|
| Dar un ejemplo de prueba unitaria | Cumple parcialmente: el ejemplo es de integración |
| Dar un ejemplo de prueba de integración | Cumple |
| Dar un ejemplo de prueba de sistema | Cumple |
| Explicar qué se encontró y qué se corrigió | Cumple parcialmente: solo en el primer ejemplo |

## Contenido

### Prueba unitaria: eliminar personal

Se probó el método que elimina a una persona del personal. Falló, porque la persona tenía citas y una ventanilla relacionadas, y la base de datos impide borrar un registro que otros usan.

Se corrigió así:

1. Quitar a la persona de la ventanilla que atendía.
2. No borrarla, sino marcarla como inactiva:

```sql
UPDATE usuario SET estado = 0 WHERE id_tipo_usuario = 2 AND id_usuario = ?
```

Así se conserva el historial de citas.

### Prueba de sistema: la aplicación publicada

La aplicación se instaló en Tomcat, dentro de un servidor de AWS. Después se abrió en computadoras y teléfonos con pantallas de distinto tamaño, para comprobar que funcionara completa.

### Prueba de integración: correo de recuperación

Se comprobó que la aplicación se conectara con un servidor de correo. Al pedir la recuperación de una cuenta, llegó un mensaje con el código de verificación.

```mermaid
sequenceDiagram
    actor P as Persona
    participant A as Aplicación
    participant C as Servidor de correo
    P->>A: Pide recuperar su cuenta
    A->>A: Genera un código
    A->>C: Envía el mensaje por SMTP
    C-->>P: Entrega el código
    P->>A: Escribe el código
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** lectura y comparación con el código publicado del sistema.

### Lo que está bien

- Usa casos reales de un proyecto propio.
- El primer ejemplo explica el fallo, la causa y la solución.
- La baja lógica conserva el historial y evita el error de la base de datos.

### Errores y cómo corregirlos

> **El ejemplo de prueba unitaria es de integración.**
>
> **Por qué está mal:** el método probado ejecuta consultas en MySQL y el fallo apareció por las relaciones entre tablas. Una prueba unitaria no usa la base de datos.
>
> **Cómo mejorarlo:** presentarlo como integración entre el código y la base de datos. Para el ejemplo unitario sirve un método sin dependencias, como el que valida el formato de un correo.

> **Los otros dos ejemplos no dicen qué se esperaba.**
>
> **Por qué está mal:** cuentan que la aplicación funcionó, pero no qué pasos se siguieron ni qué debía ocurrir. No se pueden repetir.
>
> **Cómo mejorarlo:** agregar pasos y resultado esperado: "Pedir el código con una cuenta registrada. El mensaje llega en menos de un minuto y el código permite cambiar la contraseña".

### Mejoras opcionales

- Agregar el caso contrario de cada prueba, como pedir el código con un correo no registrado.
- Anotar qué dispositivos y navegadores se usaron en la prueba de sistema.

## Conceptos para repasar

- [Niveles de prueba](../../../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#5-niveles-de-prueba)
- [Pruebas unitarias](../../Guia%20de%20estudio%20-%20Teoria.md#1-pruebas-unitarias)

[Volver a los trabajos](../README.md)
