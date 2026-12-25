# Evaluación y mejora para el desarrollo de software

La materia enseña a probar un sistema: elegir qué revisar, escribir los casos, automatizarlos y presentar los resultados. Incluye pruebas unitarias, de páginas web, de aplicaciones móviles, de seguridad y de usabilidad.

**Cuatrimestre:** 4to
**Tecnologías:** Java, JUnit, Maven, JavaScript y Cypress

## Contenido

| Unidad | Tema | Material |
|---|---|---|
| 1 | Fundamentos de las pruebas de software | [Teoría](Unidad-1/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-1/Trabajos/README.md) |
| 2 | Pruebas unitarias y de seguridad | [Teoría](Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-2/Trabajos/README.md) |
| 3 | Usabilidad, automatización y pruebas móviles | [Teoría](Unidad-3/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-3/Trabajos/README.md) |
| 1 a 3 | Proyecto integrador | [Pruebas de dos aplicaciones](Proyecto-integrador/README.md) |

## Trabajos

| Unidad | Trabajo | Qué se practica | Resultado |
|---|---|---|---|
| 1 | [Elección del tipo de prueba](Unidad-1/Trabajos/1.%20eleccion-de-pruebas/README.md) | Decidir qué probar según el sistema | Cumple |
| 2 | [Pruebas unitarias con JUnit](Unidad-2/Trabajos/1.%20pruebas-con-junit/README.md) | Proyecto Maven, casos y aserciones | Cumple parcialmente |
| 2 | [Pruebas automatizadas y manuales](Unidad-2/Trabajos/2.%20automatizadas-y-manuales/README.md) | Ventajas y límites de cada una | Cumple |
| 2 | [Identificación de tipos de prueba](Unidad-2/Trabajos/3.%20identificacion-de-pruebas/README.md) | Reconocer pruebas hechas en un proyecto | Cumple parcialmente |
| 2 | [Mapa de tipos de prueba](Unidad-2/Trabajos/4.%20mapa-de-tipos-de-prueba/README.md) | Clasificar niveles y tipos | Cumple parcialmente |
| 2 | [OWASP Top Ten](Unidad-2/Trabajos/5.%20owasp-top-ten/README.md) | Riesgos de seguridad y cómo prevenirlos | Cumple parcialmente |
| 2 | [Pruebas de un inicio de sesión](Unidad-2/Trabajos/6.%20pruebas-de-inicio-de-sesion/README.md) | Casos válidos e inválidos | Cumple parcialmente |
| 3 | [Primeras prácticas con Cypress](Unidad-3/Trabajos/1.%20primeras-practicas-cypress/README.md) | Abrir páginas, navegar, escribir y hacer clic | Cumple |
| 3 | [Ejercicios con Cypress](Unidad-3/Trabajos/2.%20ejercicios-cypress/README.md) | Listas, casillas, aserciones, recarga y red | Cumple parcialmente |
| 3 | [Compra en BlazeDemo](Unidad-3/Trabajos/3.%20compra-en-blazedemo/README.md) | Un flujo completo de varias páginas | Cumple parcialmente |
| 3 | [Evaluación de la gestión de citas](Unidad-3/Trabajos/4.%20evaluacion-gestion-de-citas/README.md) | Cypress y heurísticas en un proyecto propio | Cumple parcialmente |
| 3 | [Pruebas móviles y de usabilidad](Unidad-3/Trabajos/5.%20pruebas-moviles-y-usabilidad/README.md) | Casos para una app de Android y lista Sirius | Cumple parcialmente |
| 1 a 3 | [Pruebas de dos aplicaciones](Proyecto-integrador/README.md) | Plan, casos, automatización y reporte | Cumple parcialmente |

## Cómo ejecutar los programas

| Tipo | Qué necesitas | Cómo se inicia |
|---|---|---|
| Pruebas con JUnit | [Java](https://adoptium.net/) y [Maven](https://maven.apache.org/download.cgi) | `mvn test` en la carpeta del proyecto |
| Pruebas con Cypress | [Node.js](https://nodejs.org/) 18 o posterior e internet | `npm install` y `npx cypress run` |

Para ver las pruebas de Cypress paso a paso: `npx cypress open`.
