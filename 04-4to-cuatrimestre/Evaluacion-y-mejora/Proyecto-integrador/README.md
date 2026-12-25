# Pruebas de dos aplicaciones

Proyecto en equipo que prueba dos sistemas: **Almacenes**, una aplicación web para administrar artículos, y un **registro de usuario** para Android. Incluye un plan para cada uno, once casos, cinco pruebas automáticas y un reporte final.

Aquí están las pruebas y los resultados. El código de Almacenes no se incluye.

## Objetivo

Objetivo inferido de los documentos.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Escribir un plan de pruebas por aplicación | [Plan de pruebas](#plan-de-pruebas) | Cumple parcialmente: sus criterios no se aplicaron al cerrar |
| Diseñar y ejecutar casos | [Casos de prueba](#casos-de-prueba) | Cumple |
| Automatizar pruebas con Cypress | [pruebas](pruebas/cypress/e2e) | Cumple parcialmente: una no comprueba nada |
| Revisar la compatibilidad y la usabilidad | [CP006](#almacenes) | Cumple |
| Presentar un reporte final | [Reporte final](#reporte-final) | Cumple parcialmente: tiene cifras sin respaldo |

## Cómo funciona

![Pantalla de artículos de Almacenes](imagenes/articulos.webp)

### Plan de pruebas

| Sección | Almacenes | Registro de usuario |
|---|---|---|
| **Propósito** | Revisar la administración de artículos y de sus encargados | Revisar que el registro sea seguro y fácil de usar |
| **Tipos de prueba** | Unitarias, integración, funcionales, usabilidad, aceptación, navegación y rendimiento | Unitarias, integración, funcionales, usabilidad y aceptación |
| **Herramientas** | JUnit, JMeter y Cypress | Sin indicar |
| **Criterios de entrada** | Entorno listo, casos revisados y código disponible | Registro disponible y casos revisados |
| **Criterios de salida** | Pruebas ejecutadas, sin defectos críticos y cobertura de 50 % o más | Pruebas ejecutadas, sin defectos críticos y satisfacción mayor a 80 % |
| **Criterios de aceptación** | 85 % de pruebas funcionales aprobadas y respuesta menor a 3 segundos | 100 % aprobadas y respuesta menor a 3 segundos |
| **Defectos** | Reportar > Asignar > Resolver > Verificar > Cerrar | Igual |

| Riesgo | Impacto | Probabilidad | Qué se haría |
|---|---|---|---|
| Retraso del desarrollo | Alto | Media | Fijar fechas de entrega por módulo |
| Falta de recursos | Alto | Media | Buscar herramientas gratuitas |
| Poca comunicación | Medio | Alta | Actividades de integración |
| Falta de compromiso | Alto | Alta | Hablar con el equipo y definir consecuencias |
| La base de datos no responde | Alto | Media | Comprobarla antes de probar |

### Casos de prueba

#### Almacenes

| Caso | Qué se prueba | Resultado esperado | Estado |
|---|---|---|---|
| CP001 | Registrar un artículo | Se guarda y aparece en la tabla | Pasó |
| CP002 | Tiempo del registro | 3 segundos o menos | Pasó |
| CP003 | Cambiar entre las cuatro pantallas | 2 segundos o menos, sin errores | Pasó |
| CP004 | Inyección SQL en el inicio de sesión: `' OR '1'='1` | Se rechaza | Pasó |
| CP005 | Inyección de JavaScript en el nombre: `<script>alert('XSS');</script>` | Se rechaza | **Falló:** se guardó |
| CP006 | Usarla en varios navegadores | Funciona igual en todos | Pasó |

#### Registro de usuario

| Caso | Qué se prueba | Mensaje esperado | Estado |
|---|---|---|---|
| CPM-001 | Contraseña de 4 caracteres | "La contraseña debe tener al menos 6 caracteres" | Pasó |
| CPM-002 | Todos los datos correctos | "Registro exitoso" | Pasó |
| CPM-003 | No aceptar los términos | "Debes aceptar los términos y condiciones" | Pasó |
| CPM-004 | Nombre vacío | "El nombre no puede estar vacío" | Pasó |
| CPM-005 | Correo vacío | "Por favor, ingresa un correo electrónico válido" | Pasó |

### Pruebas automáticas

| Prueba | Pasos | Qué comprueba |
|---|---|---|
| [inicioSesion.cy.js](pruebas/cypress/e2e/inicioSesion.cy.js) | Entra como administrador | El título dice "Gestión de articulos" |
| [registroProducto.cy.js](pruebas/cypress/e2e/registroProducto.cy.js) | Registra un teléfono | Su nombre aparece en la página |
| [editarProducto.cy.js](pruebas/cypress/e2e/editarProducto.cy.js) | Cambia el primer artículo | El nombre nuevo aparece |
| [eliminarProducto.cy.js](pruebas/cypress/e2e/eliminarProducto.cy.js) | Elimina el primer artículo | Nada |
| [registroUsuario.cy.js](pruebas/cypress/e2e/registroUsuario.cy.js) | Registra a un encargado | Su nombre aparece en la página |

### Reporte final

| | Almacenes | Registro de usuario |
|---|---|---|
| Casos ejecutados | 6 | 5 |
| Aprobados | 5 | 5 |
| Fallidos | 1 | 0 |
| Tasa de éxito | 83.33 % | 100 % |

**Conclusión del equipo:** el registro puede publicarse con ajustes menores. Almacenes necesita corregir la inyección de JavaScript antes de pasar a producción.

Propuestas de mejora:

- **Almacenes:** reforzar la seguridad contra XSS e inyección SQL, y contra la saturación de peticiones.
- **Registro:** agregar más funciones, porque la aplicación solo se usa una vez.

## Ejecución

Las pruebas necesitan Almacenes en `http://127.0.0.1:5500/` y su API en el puerto 8080. Sin ese sistema no pasan de la primera instrucción, pero sirven como ejemplo.

Con un sistema equivalente:

1. Cambia `usuario_prueba` y `cambia_esta_contrasena` por una cuenta de prueba.
2. Dentro de `pruebas`, ejecuta:

```bash
npm install
npx cypress run
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** lectura de los planes, los casos, el reporte, las capturas y el código de las pruebas. No se volvieron a ejecutar porque falta el sistema. Las capturas originales muestran que las cinco pasaron.

### Lo que está bien

- Combina pruebas funcionales, de rendimiento, seguridad, navegación y compatibilidad.
- Encontró una vulnerabilidad real y la reportó como fallo.
- Los casos tienen precondiciones, pasos, datos y resultado esperado.
- El plan define criterios con números, como el tiempo de respuesta.

### Errores y cómo corregirlos

> **Almacenes no cumple sus propios criterios y el reporte no lo dice.**
>
> **Por qué está mal:** el plan pide 85 % de pruebas aprobadas y ningún defecto crítico abierto. Se obtuvo 83.33 % y quedó una vulnerabilidad. El reporte recomienda corregirla, pero presenta los criterios de salida sin indicar que no se cumplieron.
>
> **Cómo mejorarlo:** agregar una tabla con cada criterio, su resultado y si se cumplió. Debe terminar con una decisión: "No se aprueba la publicación".

> **La seguridad aparece con 100 % de éxito.**
>
> **Por qué está mal:** el resumen por área cuenta la inyección SQL en "Seguridad" y la de JavaScript en "Gestión de artículos". Así, el área donde se encontró el problema grave parece perfecta.
>
> **Cómo mejorarlo:** contar CP005 en seguridad. El resultado real es 1 de 2: **50 %**.

> **El reporte tiene cifras sin respaldo.**
>
> **Por qué está mal:** indica 85 % de cobertura, 100 usuarios a la vez y 10 % de defectos reabiertos. No hay informe de cobertura ni plan de JMeter, y solo se registró un defecto. No se pueden comprobar.
>
> **Cómo mejorarlo:** incluir solo lo que se midió, con la herramienta y el archivo. Lo demás se escribe como "no medido".

> **Una prueba automática no comprueba el resultado.** [eliminarProducto.cy.js](pruebas/cypress/e2e/eliminarProducto.cy.js#L17-L22), líneas 17 a 22.
>
> **Por qué está mal:** después de eliminar solo guarda una captura. Además le pone el nombre `registroProducto`, igual que la prueba de registro, y las evidencias se confunden.
>
> **Cómo mejorarlo:** guardar el nombre antes de borrar y comprobar que ya no está:
>
> ```javascript
> cy.get('#tbody > tr:nth-child(1) > td:nth-child(2)').invoke('text').then((nombre) => {
>   cy.get('#tbody > tr:nth-child(1) .btn-outline-danger').click()
>   cy.get('#deleteModal .btn-outline-danger').click()
>   cy.contains('#tbody td', nombre).should('not.exist')
> })
> ```

> **Se ocultan los errores de la página.** [editarProducto.cy.js](pruebas/cypress/e2e/editarProducto.cy.js#L4-L7), líneas 4 a 7. Se repite en las otras cuatro.
>
> **Por qué está mal:** las capturas muestran muchas veces `TypeError: Cannot read properties of null (reading 'document')`. Es un defecto del sistema que nadie reportó, porque las pruebas lo ignoran.
>
> **Cómo mejorarlo:** reportarlo como defecto y quitar esa instrucción cuando se corrija.

> **Faltan casos con datos vacíos o incorrectos.**
>
> **Por qué está mal:** en las capturas de Almacenes hay un artículo sin nombre ni descripción, y dos personas cuyo correo es la palabra "prueba". El sistema los aceptó y ningún caso lo revisa. En la app falta el caso sin país: en la [versión publicada](../../Diseno-de-apps/Unidad-1/Trabajos/4.%20layouts-y-formulario/README.md) esa validación no funciona.
>
> **Cómo mejorarlo:** agregar un caso por cada campo obligatorio y otro por cada formato.

### Mejoras opcionales

- Corregir el título de [registroUsuario.cy.js](pruebas/cypress/e2e/registroUsuario.cy.js#L1-L2): dice "registro de producto".
- Solucionar CP005 mostrando los datos con `textContent` en lugar de `innerHTML`.
- Escribir la gravedad y los pasos del defecto encontrado. Sus notas dicen "Ninguna".
- Usar la misma lista de navegadores: el plan dice Chrome, Firefox y Opera, y el caso CP006 menciona Safari y Edge.
- Revisar las fechas del cronograma: una dice 4/13/2024, con el mes y el día invertidos.
- Restaurar los datos antes de cada ejecución, porque editar y eliminar siempre toman el primer artículo.

### Configuración modificada

El usuario, la contraseña y el correo de las pruebas se cambiaron por valores de ejemplo.

## Conceptos para repasar

- [El plan de pruebas](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#9-el-plan-de-pruebas)
- [Pruebas de seguridad y OWASP](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#11-pruebas-de-seguridad-y-owasp)
- [Cerrar las pruebas](../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#10-cerrar-las-pruebas)

[Volver a la materia](../README.md)
