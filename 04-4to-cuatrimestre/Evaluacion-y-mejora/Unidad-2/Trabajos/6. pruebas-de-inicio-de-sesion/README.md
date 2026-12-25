# Pruebas de un inicio de sesión

Un método que compara un correo y una contraseña, con cinco pruebas: un acceso válido y cuatro inválidos.

## Objetivo

Objetivo inferido del código.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Programar el método de inicio de sesión | [InicioSesion.java](InicioSersionAJCA/src/main/java/InicioSesion.java) | Cumple |
| Probar un acceso correcto | [InicioSesionTest.java](InicioSersionAJCA/src/test/java/InicioSesionTest.java#L8-L17) | Cumple |
| Probar accesos incorrectos | [InicioSesionTest.java](InicioSersionAJCA/src/test/java/InicioSesionTest.java#L19-L61) | Cumple parcialmente: faltan casos límite |
| Documentar los casos | [Casos de prueba](#casos-de-prueba) | Cumple parcialmente: cuatro repiten el nombre |

## Cómo funciona

El método devuelve `true` si coinciden los dos datos. En el correo no distingue mayúsculas; en la contraseña, sí:

```java
if(usuario.equalsIgnoreCase(email) && contraseña.equals(password)){
```

### Casos de prueba

| Caso | Correo | Contraseña | Esperado | Estado |
|---|---|---|---|---|
| TC001 | Correcto | Correcta | Entra | Pasó |
| TC002 | Correcto | Incorrecta | Se rechaza | Pasó |
| TC003 | De otra persona | Correcta | Se rechaza | Pasó |
| TC004 | Mismo nombre, otro dominio | Correcta | Se rechaza | Pasó |
| TC005 | Vacío | Vacía | Se rechaza | Pasó |

## Ejecución

Necesitas [Maven](https://maven.apache.org/download.cgi) y Java 22 o posterior. Dentro de `InicioSersionAJCA`:

```bash
mvn test
```

Con Java 17 se puede usar `mvn test -Dmaven.compiler.release=17`.

```text
TC001: Prueba numero 1 del metodo de inicio de sesion
Has iniciado sesion correctamente
TC002: Prueba numero 2 del metodo de inicio de sesion
Error de inicio de sesión
...
Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** Maven y Java 17. Pasan las cinco pruebas.

### Lo que está bien

- Prueba más accesos incorrectos que correctos, que es donde un inicio de sesión suele fallar.
- TC004 revisa un caso poco obvio: el mismo nombre con otro dominio.
- Cada prueba es independiente.

### Errores y cómo corregirlos

> **Cuatro casos documentados tienen el nombre equivocado.**
>
> **Por qué está mal:** TC002 a TC005 se titulan igual que TC001, "puede iniciar sesión correctamente", aunque esperan un rechazo. Quien lea el reporte entenderá lo contrario.
>
> **Cómo mejorarlo:** nombrar lo que revisa cada uno: "Rechaza una contraseña incorrecta", "Rechaza un correo no registrado".

> **Los pasos hablan de una ventana que no existe.**
>
> **Por qué está mal:** piden escribir en campos y presionar un botón, pero el proyecto solo tiene una clase.
>
> **Cómo mejorarlo:** describir la llamada al método, o crear la pantalla y probarla con una herramienta de interfaz.

> **Un valor nulo detiene el método.** [InicioSesion.java](InicioSersionAJCA/src/main/java/InicioSesion.java#L6), línea 6.
>
> **Por qué está mal:** `usuario.equalsIgnoreCase(...)` lanza `NullPointerException` si el correo es nulo. Lo mismo pasa con la contraseña cuando el correo sí coincide. Ninguna prueba lo revisa.
>
> **Cómo mejorarlo:** comparar al revés, porque el valor guardado nunca es nulo:
>
> ```java
> if (email.equalsIgnoreCase(usuario) && password.equals(contraseña)) {
> ```

### Mejoras opcionales

- Agregar un caso con el correo en mayúsculas: el método lo acepta y ninguna prueba lo confirma.
- Usar `assertTrue` y `assertFalse`, que se leen mejor que comparar con `true` o `false`.
- Quitar la importación `org.junit.After`, que no se usa.
- En una aplicación real, los usuarios van en una base de datos y las contraseñas se guardan con un algoritmo como BCrypt, nunca en el código.

### Configuración modificada

Los correos del código y de las pruebas se cambiaron por direcciones de ejemplo. Conservan la diferencia que revisa cada caso: otro nombre en TC003 y otro dominio en TC004.

## Conceptos para repasar

- [Pruebas unitarias](../../Guia%20de%20estudio%20-%20Teoria.md#1-pruebas-unitarias)
- [Cómo elegir los datos](../../../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#cómo-elegir-los-datos)

[Volver a los trabajos](../README.md)
