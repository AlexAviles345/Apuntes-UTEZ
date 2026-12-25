# Evaluación de la gestión de citas

Pruebas con Cypress y revisión de usabilidad del [sistema de gestión de citas](../../../../../03-3er-cuatrimestre/Integradora-I/Proyecto-integrador/README.md), el proyecto integrador del cuatrimestre anterior. La evaluación se hizo en equipo; las pruebas y la lista que aparecen aquí son la parte individual.

## Objetivo

Objetivo inferido del código y de la lista.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Probar el inicio y el cierre de sesión | [InicioSesion.cy.js](pruebas/cypress/e2e/InicioSesion.cy.js) y [CerrarSesion.cy.js](pruebas/cypress/e2e/CerrarSesion.cy.js) | Cumple |
| Probar el registro de personal | [RegistroUsuario.cy.js](pruebas/cypress/e2e/RegistroUsuario.cy.js) | Cumple parcialmente: solo funciona una vez |
| Probar la modificación | [ModificarUsuario.cy.js](pruebas/cypress/e2e/ModificarUsuario.cy.js) | Cumple parcialmente: solo funciona una vez |
| Probar la eliminación | [EliminarUsuario.cy.js](pruebas/cypress/e2e/EliminarUsuario.cy.js) | No cumple: no comprueba el resultado |
| Evaluar la usabilidad con una lista | [Revisión de usabilidad](#revisión-de-usabilidad) | Cumple |

## Cómo funciona

### Pruebas automáticas

| Prueba | Pasos | Qué comprueba |
|---|---|---|
| Inicio de sesión | Entra como personal | El título dice "Perfil" |
| Cierre de sesión | Entra, abre el menú y sale | Regresa a "Inicio de sesión" |
| Registro | Entra como administrador y llena el formulario | La persona aparece en la lista |
| Modificación | Agrega un segundo nombre a la primera persona | La lista muestra el nombre nuevo |
| Eliminación | Elimina a la primera persona | Nada |

![Lista de personal después de la prueba de modificación](imagenes/personal-modificado.webp)

### Revisión de usabilidad

Se usó la lista **Sirius**, que califica cada criterio de 0 a 10 y le da un peso. Se evaluaron 80 criterios en el navegador Brave.

| Apartado | Resultado |
|---|---|
| Aspectos generales | 68.8 % |
| Identidad e información | 15.3 % |
| Estructura y navegación | 86.1 % |
| Rotulado | 90.0 % |
| Diseño de la página | 70.8 % |
| Facilidad de entender | 93.8 % |
| Control y respuesta al usuario | 82.8 % |
| Elementos multimedia | 92.3 % |
| Búsqueda | 75.3 % |
| Ayuda | 0.0 % |
| **Total** | **71.45 %** |

Problemas anotados:

- Al eliminar a una persona no aparece ningún mensaje de confirmación.
- El perfil tiene demasiado espacio vacío, y en otras pantallas hay botones amontonados.
- La versión impresa no se parece a la pantalla.
- No se informa quién hizo el sitio, cómo contactarlo ni qué se hace con los datos.
- No hay ayuda contextual ni preguntas frecuentes.
- Las opciones del menú no siguen un orden claro.

## Ejecución

1. Instala y abre el [sistema de gestión de citas](../../../../../03-3er-cuatrimestre/Integradora-I/Proyecto-integrador/README.md#configuración-y-ejecución) con sus datos de ejemplo. Debe responder en `http://localhost:8080/Gestion_Citas_war/`.
2. Dentro de `pruebas`:

```bash
npm install
npx cypress run
```

Antes de repetirlas hay que volver a cargar los datos de ejemplo.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** Cypress 13.16 contra el sistema publicado, en Tomcat 10.1 y MySQL 8.0. También se volvió a calcular el porcentaje de usabilidad.

| Ejecución | Resultado |
|---|---|
| Las cinco, con datos nuevos | 4 pasan y falla el inicio de sesión |
| Registro y modificación, por segunda vez | Fallan las dos |
| Eliminación corregida | Pasa y sí comprueba el resultado |

### Lo que está bien

- Prueba un proyecto propio, con dos roles distintos.
- Cubre crear, modificar y eliminar.
- La lista de usabilidad incluye comentarios que explican varias calificaciones bajas.

### Errores y cómo corregirlos

> **Una prueba daña a otra.** [EliminarUsuario.cy.js](pruebas/cypress/e2e/EliminarUsuario.cy.js#L12), línea 12, e [InicioSesion.cy.js](pruebas/cypress/e2e/InicioSesion.cy.js#L4), línea 4.
>
> **Por qué está mal:** la eliminación toma a la primera persona de la lista, que es la misma con la que después se inicia sesión. Cypress ejecuta los archivos en orden alfabético, así que la cuenta ya está dada de baja y el acceso se rechaza.
>
> ![El inicio de sesión falla porque la cuenta fue eliminada por otra prueba](imagenes/inicio-fallido.webp)
>
> **Cómo mejorarlo:** elegir a una persona concreta que ninguna otra prueba use.

> **La eliminación no comprueba nada.** [EliminarUsuario.cy.js](pruebas/cypress/e2e/EliminarUsuario.cy.js#L12-L19), líneas 12 a 19.
>
> **Por qué está mal:** hace clic, guarda dos capturas y termina. Pasaría aunque el botón no hiciera nada. Además, `window:confirm` se configura después del clic; funciona solo porque Cypress acepta esas ventanas por su cuenta.
>
> **Cómo mejorarlo:** esta versión se probó y funciona:
>
> ```javascript
> const persona = 'Marta Nava Ortiz'
> cy.contains('form.datos', persona).contains('Eliminar').click()
> cy.contains('form.datos', persona).should('not.exist')
> ```

> **Dos pruebas solo funcionan la primera vez.** [ModificarUsuario.cy.js](pruebas/cypress/e2e/ModificarUsuario.cy.js#L17-L20), líneas 17 a 20, y [RegistroUsuario.cy.js](pruebas/cypress/e2e/RegistroUsuario.cy.js#L17-L19), líneas 17 a 19.
>
> **Por qué está mal:** la modificación agrega " Fabian" al nombre que ya existe; la segunda vez queda "Antonio Fabian Fabian". El registro usa siempre la ventanilla 3 y el mismo correo, que ya están ocupados.
>
> **Cómo mejorarlo:** limpiar el campo con `.clear()` antes de escribir, y crear un correo distinto en cada ejecución:
>
> ```javascript
> const correo = `personal${Date.now()}@example.com`
> ```
>
> Lo más seguro es restaurar la base de datos antes de cada ejecución.

> **Varios criterios que no aplican tienen calificación de cero.**
>
> **Por qué está mal:** un sistema interno no necesita un eslogan, varios idiomas ni sonido. Se calificaron con 0 en lugar de "no aplica" y bajan el total.
>
> **Cómo mejorarlo:** usar "no aplica" cuando el criterio no corresponde al tipo de sitio, y explicar por qué.

### Mejoras opcionales

- Pasar el inicio de sesión, que se repite en las cinco, a un [comando propio](../../Guia%20de%20estudio%20-%20Teoria.md#comandos-propios).
- Cambiar los selectores como `body > main > form > div:nth-child(8) > div:nth-child(2) > button` por el texto del botón.
- Quitar las pausas fijas. Suman 26 segundos.
- Agregar casos que deben fallar: contraseña incorrecta, correo repetido y campos vacíos.

### Configuración modificada

Los correos y las contraseñas se cambiaron por las cuentas de ejemplo del sistema publicado. Así las pruebas se pueden ejecutar tal como están.

## Conceptos para repasar

- [Las diez heurísticas de Nielsen](../../Guia%20de%20estudio%20-%20Teoria.md#1-las-diez-heurísticas-de-nielsen)
- [Una lista con puntuación](../../Guia%20de%20estudio%20-%20Teoria.md#una-lista-con-puntuación)
- [Independencia de las pruebas](../../Guia%20de%20estudio%20-%20Teoria.md#independencia)

[Volver a los trabajos](../README.md)
