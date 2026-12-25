# Unidad 1 — Fundamentos de las pruebas de software

Probar un programa es comparar lo que hace con lo que debería hacer. Esta unidad explica por qué se prueba, qué tipos de prueba existen, cómo se escribe un caso y qué lleva un plan de pruebas.

## Tabla de Contenidos

1. [Por qué se prueba](#1-por-qué-se-prueba)
2. [Cuándo se prueba](#2-cuándo-se-prueba)
3. [Los siete principios](#3-los-siete-principios)
4. [El proceso de pruebas](#4-el-proceso-de-pruebas)
5. [Niveles de prueba](#5-niveles-de-prueba)
6. [Otros tipos de prueba](#6-otros-tipos-de-prueba)
7. [El caso de prueba](#7-el-caso-de-prueba)
8. [Cómo redactar un caso](#8-cómo-redactar-un-caso)
9. [El plan de pruebas](#9-el-plan-de-pruebas)
10. [Preguntas de repaso](#10-preguntas-de-repaso)
11. [Para profundizar](#11-para-profundizar)

---

## 1. Por qué se prueba

Una **prueba de software** evalúa un sistema, o una parte de él, para encontrar diferencias entre el resultado esperado y el real.

Sirve para:

- Encontrar defectos antes de entregar.
- Comprobar que se cumplen los requisitos.
- Revisar que el sistema sea fácil de usar y responda a tiempo.
- Dar información para decidir si se puede publicar.

Conviene distinguir tres palabras:

| Palabra | Qué es | Ejemplo |
|---|---|---|
| **Error** | La equivocación de una persona | Alguien escribe `>` en vez de `>=` |
| **Defecto** | El problema que queda en el código | La condición `edad > 18` |
| **Fallo** | Lo que se ve al ejecutar | Una persona de 18 años no puede registrarse |

Probar poco puede costar dinero, clientes, datos y tiempo de corrección.

### Un caso real: Ariane 5

En 1996, el cohete Ariane 5 se destruyó unos 40 segundos después de despegar. El programa intentó guardar un número decimal de 64 bits en un entero de 16 bits, que solo llega a 32 767. El valor no cupo y la excepción no se atendió. La pérdida fue de unos 370 millones de dólares.

Esa parte del programa venía del Ariane 4, donde el valor nunca crecía tanto. Se reutilizó sin probarla con los datos del cohete nuevo.

En Java, la conversión ni siquiera avisa:

```java
double velocidad = 40000.0;
short guardado = (short) velocidad;
System.out.println(guardado);
```

```text
-25536
```

## 2. Cuándo se prueba

| Forma de trabajo | Cuándo se prueba | Consecuencia |
|---|---|---|
| **Cascada** | En una fase, después de programar | Un problema de los requisitos se descubre tarde |
| **Ágil** | En cada iteración, de forma continua | Los problemas aparecen cuando el cambio es reciente |

```mermaid
flowchart LR
    subgraph Cascada
        R[Requisitos] --> D[Diseño] --> I[Implementación] --> V[Verificación] --> M[Mantenimiento]
    end
```

```mermaid
flowchart LR
    P[Planear] --> C[Programar] --> T[Probar] --> E[Entregar] --> P
```

En los equipos ágiles es común la **integración continua**: cada vez que alguien sube código, un servidor lo compila y ejecuta las pruebas.

## 3. Los siete principios

| # | Principio | Qué significa |
|---|---|---|
| 1 | Las pruebas muestran defectos, no su ausencia | Un programa que pasa 1000 pruebas puede fallar en la 1001 |
| 2 | Probarlo todo es imposible | Cinco datos de sí o no ya dan 2⁵ = 32 combinaciones; con textos y números son demasiadas |
| 3 | Conviene probar temprano | Corregir un requisito en papel es más barato que corregirlo en producción |
| 4 | Los defectos se agrupan | Pocos módulos suelen concentrar la mayoría de los problemas |
| 5 | Las pruebas se desgastan | Repetir siempre las mismas deja de encontrar defectos nuevos. También se llama *paradoja del pesticida* |
| 6 | Las pruebas dependen del contexto | Un juego y un banco no se prueban igual |
| 7 | No tener errores no basta | Un sistema sin fallos que no resuelve lo que la persona necesita sigue siendo un mal sistema |

Como no se puede probar todo, se eligen los casos según el **riesgo**: qué tan probable es que algo falle y cuánto daño haría.

## 4. El proceso de pruebas

```mermaid
flowchart LR
    A[Planificación<br>y control] --> B[Análisis<br>y diseño] --> C[Implementación<br>y ejecución] --> D[Evaluación<br>y reporte] --> E[Cierre]
    D -. faltan casos .-> B
```

| Fase | Qué se hace |
|---|---|
| **Planificación y control** | Definir objetivos, alcance, recursos, calendario, criterios de entrada y salida |
| **Análisis y diseño** | Revisar los requisitos, decidir qué probar y con qué datos |
| **Implementación y ejecución** | Preparar el entorno, ejecutar los casos y comparar resultados |
| **Evaluación y reporte** | Clasificar los defectos y escribir los informes |
| **Cierre** | Comprobar que todo se entregó, guardar el material y anotar lo aprendido |

## 5. Niveles de prueba

Van de lo más pequeño a lo más grande.

| Nivel | Qué prueba | Quién suele hacerla | Ejemplo |
|---|---|---|---|
| **Unitaria** | Una función o clase, aislada | Quien programa | Que `calcularIva(100)` devuelva 16 |
| **Integración** | Que varias partes trabajen juntas | Quien programa o prueba | Que el servicio guarde un registro en la base de datos |
| **Sistema** | El programa completo, en un entorno parecido al real | Equipo de pruebas | Una compra de principio a fin |
| **Aceptación** | Que resuelva lo que pidió el cliente | Cliente o usuarios | Que la nómina calcule bien los salarios |

### Formas de integrar

| Forma | Cómo se hace | Qué hace falta |
|---|---|---|
| **Ascendente** | Se empieza por los módulos de abajo | Programas que los llamen (*drivers*) |
| **Descendente** | Se empieza por los de arriba | Sustitutos de los que faltan (*stubs*) |
| **Big bang** | Se une todo a la vez | Nada extra, pero es difícil saber dónde está el fallo |

Dos sustitutos comunes:

- **Stub:** devuelve una respuesta fija.
- **Mock:** además permite comprobar si se le llamó y con qué datos.

### Tipos de aceptación

- **Alfa:** la hacen personas de la organización, antes de publicar.
- **Beta:** la hacen usuarios reales, en sus propios equipos.

## 6. Otros tipos de prueba

Las pruebas **funcionales** revisan *qué* hace el sistema. Las **no funcionales** revisan *cómo* lo hace.

| Tipo | Pregunta que responde |
|---|---|
| **Rendimiento** | ¿Responde a tiempo con la carga esperada? |
| **Seguridad** | ¿Protege los datos y rechaza ataques? |
| **Usabilidad** | ¿Se entiende y se usa con facilidad? |
| **Compatibilidad** | ¿Funciona en otros navegadores, sistemas y pantallas? |
| **Regresión** | ¿Un cambio dañó algo que ya funcionaba? |

La **regresión** no revisa una característica distinta: es volver a ejecutar pruebas que ya existían. Por eso es la que más gana al automatizarse.

## 7. El caso de prueba

Un caso de prueba describe una situación concreta y su resultado esperado. Cualquier persona debe poder repetirlo.

| Elemento | Qué lleva |
|---|---|
| **ID** | Un código único, como `TC001_Login` |
| **Descripción** | Qué se comprueba |
| **Precondiciones** | Lo que debe existir antes de empezar |
| **Pasos** | Las acciones, numeradas |
| **Datos** | Los valores que se escriben |
| **Resultado esperado** | Lo que debe pasar según los requisitos |
| **Resultado actual** | Lo que pasó al ejecutarlo |
| **Estado** | Pasó, falló o bloqueado |
| **Trazabilidad** | El requisito que comprueba |

El resultado esperado se escribe **antes** de ejecutar. Si se escribe después, solo describe lo que el programa ya hace.

### Ejemplo

| Campo | Valor |
|---|---|
| ID | TC002_Login |
| Descripción | Rechazar el acceso con una contraseña incorrecta |
| Precondiciones | 1. Existe la cuenta `persona@example.com`. 2. No hay una sesión abierta |
| Pasos | 1. Escribir `<CORREO>` en "Correo". 2. Escribir `<CONTRASEÑA>` en "Contraseña". 3. Clic en "Iniciar sesión" |
| Datos | CORREO: `persona@example.com` · CONTRASEÑA: `incorrecta` |
| Resultado esperado | La aplicación muestra "Correo o contraseña incorrectos" y permanece en la misma pantalla |
| Trazabilidad | RF-01 Inicio de sesión |

### Cómo elegir los datos

| Técnica | En qué consiste | Ejemplo: edad de 18 a 65 |
|---|---|---|
| **Clases de equivalencia** | Un dato por cada grupo que se comporta igual | 10, 30 y 80 |
| **Valores límite** | Los bordes, donde se concentran los errores | 17, 18, 65 y 66 |
| **Casos especiales** | Lo que nadie espera | Vacío, texto y negativos |

## 8. Cómo redactar un caso

| Regla | En vez de | Mejor |
|---|---|---|
| Empezar cada paso con un verbo | "El usuario debería entrar al menú" | "Entrar al menú" |
| Describir lo que se ve | "Debe funcionar" | "La aplicación muestra el mensaje 'Guardado'" |
| Poner entre comillas los nombres de la pantalla | Clic en guardar | Clic en "Guardar" |
| Separar los menús con `>` | Ir a archivo y luego a nuevo | Archivo > Nuevo |
| Escribir las teclas entre corchetes | Presionar control x | Presionar `[Ctrl + X]` |
| Dejar "verificar" para los puntos de comprobación | "Verificar el botón y hacer clic" | "Clic en el botón" |
| Separar los datos de los pasos | Escribir 2 | Escribir `<CANTIDAD>` |

Un paso, una acción. Si algo falla, se sabe en cuál.

## 9. El plan de pruebas

El plan responde qué se prueba, cómo, con quién y cuándo se termina. Este ejemplo resume el de una aplicación web de tareas:

| Sección | Qué lleva | Ejemplo |
|---|---|---|
| **Introducción** | Propósito y alcance | Pruebas funcionales, de usabilidad y rendimiento de la web. No incluye la aplicación móvil |
| **Estrategia** | Tipos de prueba y herramientas | JUnit, Selenium y JMeter |
| **Criterios de entrada** | Qué debe estar listo para empezar | Código revisado, entorno funcionando y casos escritos |
| **Criterios de salida** | Cuándo se puede terminar | Todas las pruebas funcionales ejecutadas y ningún defecto crítico abierto |
| **Recursos** | Personas, equipos y programas | Una persona líder, dos de pruebas y un servidor |
| **Cronograma** | Fechas de cada tipo de prueba | Unitarias la primera quincena, integración la segunda |
| **Casos de prueba** | La lista de casos | TC001 a TC040 |
| **Riesgos** | Qué puede salir mal y qué se hará | Retraso del desarrollo: probar primero lo crítico |
| **Criterios de aceptación** | Números que deben cumplirse | Respuesta promedio menor a 2 segundos |
| **Gestión de defectos** | Cómo se atienden | Reportar > Asignar > Resolver > Verificar > Cerrar |
| **Entregables** | Documentos que se producen | Plan, casos, informes y reporte final |

Decir qué **no** se probará es tan importante como decir qué sí.

### Herramientas para organizar casos

- [TestRail](https://www.testrail.com/): casos, ejecuciones y reportes.
- **Zephyr:** se integra con Jira.
- **qTest:** gestión de pruebas para equipos grandes.

## 10. Preguntas de repaso

<details>
<summary>1. ¿Qué diferencia hay entre un defecto y un fallo?</summary>

El defecto está en el código. El fallo es lo que se observa cuando ese código se ejecuta. Un defecto puede existir mucho tiempo sin producir un fallo.
</details>

<details>
<summary>2. Un sistema pasó todas sus pruebas. ¿Está libre de defectos?</summary>

No. Las pruebas muestran que hay defectos, no que no los hay. Solo se sabe que esos casos funcionan.
</details>

<details>
<summary>3. ¿Por qué el Ariane 5 falló con código que ya funcionaba?</summary>

Porque funcionaba con los datos del Ariane 4. En el cohete nuevo el valor fue mayor, no cupo en 16 bits y la excepción no se atendió.
</details>

<details>
<summary>4. ¿Qué diferencia hay entre una prueba unitaria y una de integración?</summary>

La unitaria revisa una parte aislada. La de integración revisa que varias trabajen juntas. Si la prueba usa la base de datos real, ya es de integración.
</details>

<details>
<summary>5. Un campo acepta de 1 a 100. ¿Qué valores límite se prueban?</summary>

0, 1, 100 y 101. También conviene probar el campo vacío y un texto.
</details>

<details>
<summary>6. ¿Qué es una prueba de regresión?</summary>

Volver a ejecutar pruebas existentes después de un cambio, para comprobar que no dañó lo que ya funcionaba.
</details>

<details>
<summary>7. ¿Para qué sirven los criterios de salida?</summary>

Para decidir con datos cuándo terminar, en lugar de hacerlo cuando se acaba el tiempo.
</details>

## 11. Para profundizar

- [Programa de estudios básico de ISTQB](https://istqb.org/certifications/certified-tester-foundation-level-ctfl-v4-0/): principios, niveles y técnicas.
- [Informe del fallo del Ariane 5](https://www.esa.int/Newsroom/Press_Releases/Ariane_501_-_Presentation_of_Inquiry_Board_report): conclusiones de la investigación.
- [La pirámide de pruebas](https://martinfowler.com/articles/practical-test-pyramid.html): cuántas pruebas escribir de cada nivel.

Siguiente tema: [Unidad 2 — Pruebas unitarias y de seguridad](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md)

[Trabajos de la unidad](Trabajos/README.md) · [Volver a la materia](../README.md)
