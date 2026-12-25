# Unidad 3 — Usabilidad, automatización y pruebas móviles

Esta unidad evalúa sistemas completos: qué tan fáciles son de usar, cómo automatizar un navegador con Cypress, cómo medir el rendimiento con JMeter y qué cambia al probar un teléfono.

## Tabla de Contenidos

1. [Las diez heurísticas de Nielsen](#1-las-diez-heurísticas-de-nielsen)
2. [Evaluar la usabilidad](#2-evaluar-la-usabilidad)
3. [Cypress](#3-cypress)
4. [Comandos de Cypress](#4-comandos-de-cypress)
5. [Interceptar la red](#5-interceptar-la-red)
6. [Pruebas que duran](#6-pruebas-que-duran)
7. [Rendimiento con JMeter](#7-rendimiento-con-jmeter)
8. [Pruebas de aplicaciones móviles](#8-pruebas-de-aplicaciones-móviles)
9. [Appium](#9-appium)
10. [Cerrar las pruebas](#10-cerrar-las-pruebas)
11. [Preguntas de repaso](#11-preguntas-de-repaso)
12. [Para profundizar](#12-para-profundizar)

---

## 1. Las diez heurísticas de Nielsen

Una **heurística** es una regla general, basada en la experiencia. Jakob Nielsen propuso diez para revisar interfaces sin necesidad de usuarios.

| # | Heurística | Qué pide | Ejemplo |
|---|---|---|---|
| 1 | Visibilidad del estado | Informar lo que está pasando | Barra de progreso al subir un archivo |
| 2 | Relación con el mundo real | Usar palabras e imágenes conocidas | Un carrito en una tienda |
| 3 | Control y libertad | Poder deshacer y salir | Botón "Deshacer" |
| 4 | Consistencia y estándares | Que lo mismo se vea y se llame igual | La lupa siempre significa buscar |
| 5 | Prevención de errores | Evitar el problema antes de que ocurra | Pedir confirmación antes de borrar |
| 6 | Reconocer en vez de recordar | Mostrar las opciones | Lista de países en lugar de escribirlo |
| 7 | Flexibilidad y eficiencia | Dar atajos a quien ya sabe | `Ctrl + S` para guardar |
| 8 | Diseño estético y minimalista | Quitar lo que no ayuda | Un buscador con un solo campo |
| 9 | Ayudar con los errores | Explicar qué pasó y cómo resolverlo | "Falta el correo" junto al campo |
| 10 | Ayuda y documentación | Tenerla a la mano si hace falta | Preguntas frecuentes |

Son guías, no reglas rígidas.

## 2. Evaluar la usabilidad

| Forma | Quién participa | Qué encuentra |
|---|---|---|
| **Evaluación heurística** | De 3 a 5 personas revisan la interfaz con una lista | Problemas de diseño conocidos |
| **Prueba con usuarios** | Personas reales intentan hacer una tarea | Problemas que nadie imaginó |

Lo mejor es combinarlas. Una sola persona encuentra pocos problemas, y dos personas no ven lo mismo.

### Cómo hacer una evaluación heurística

1. Definir qué pantallas y tareas se revisan.
2. Evaluar cada criterio por separado, sin comentarlo con el resto.
3. Anotar dónde está el problema, qué heurística incumple y qué tan grave es.
4. Reunir los resultados y ordenar por gravedad.

| Gravedad | Significado |
|---|---|
| 0 | No es un problema |
| 1 | Solo estético |
| 2 | Menor |
| 3 | Importante: conviene corregirlo pronto |
| 4 | Crítico: impide completar la tarea |

### Una lista con puntuación

**Sirius** es un sistema que califica un sitio de 0 a 100. Cada criterio recibe un valor de 0 a 10 y un peso según el tipo de sitio:

```math
\text{Usabilidad} = \frac{\sum (\text{valor} \times \text{peso})}{\sum (10 \times \text{peso})} \times 100
```

| Criterio | Valor | Peso | Valor × peso |
|---|---|---|---|
| Lenguaje claro | 10 | 4 | 40 |
| Logotipo visible | 8 | 1 | 8 |
| Existe ayuda | 0 | 2 | 0 |

El máximo es 10 × (4 + 1 + 2) = 70, así que la usabilidad es 48 / 70 = **68.6 %**. Los criterios que no aplican se dejan fuera del cálculo.

## 3. Cypress

[Cypress](https://www.cypress.io/) automatiza pruebas de páginas web. Se escribe en JavaScript y se ejecuta dentro del navegador, por lo que se ve cada paso mientras ocurre.

| Ventaja | Qué significa |
|---|---|
| Espera automática | Reintenta hasta 4 segundos antes de fallar |
| Historial de pasos | Permite ver la página en cada momento |
| Capturas | Guarda una imagen cuando una prueba falla |
| Instalación sencilla | Se agrega al proyecto con npm |

### Instalación

```bash
npm init -y
npm install cypress --save-dev
npx cypress open
```

`npx cypress open` abre una ventana para elegir y ver las pruebas. `npx cypress run` las ejecuta todas en la terminal, útil para un servidor.

### Estructura

```text
proyecto/
├── cypress/
│   ├── e2e/           Pruebas: archivos .cy.js
│   ├── fixtures/      Datos de prueba
│   └── support/       Comandos propios
├── cypress.config.js  Configuración
└── package.json
```

### Una prueba

```javascript
describe('Formulario de ejemplo', () => {
  beforeEach(() => {
    cy.visit('https://example.cypress.io/commands/actions')
  })

  it('Guarda el texto que se escribe', () => {
    cy.get('.action-email')
      .type('persona@example.com')
      .should('have.value', 'persona@example.com')
  })
})
```

| Parte | Para qué sirve |
|---|---|
| `describe` | Agrupa pruebas relacionadas |
| `beforeEach` | Se ejecuta antes de cada prueba |
| `it` | Una prueba |
| `cy` | Da acceso a los comandos |
| `should` | La aserción: qué debe cumplirse |

## 4. Comandos de Cypress

| Comando | Qué hace |
|---|---|
| `cy.visit(url)` | Abre una página |
| `cy.get(selector)` | Busca un elemento con un selector de CSS |
| `cy.contains(texto)` | Busca un elemento por su texto |
| `.click()` | Hace clic |
| `.type(texto)` y `.clear()` | Escribe y borra |
| `.select(opcion)` | Elige en una lista |
| `.check()` y `.uncheck()` | Marca y desmarca una casilla |
| `.first()`, `.find(selector)` | Toma el primero o busca dentro |
| `.as('nombre')` | Guarda una búsqueda para usarla como `@nombre` |
| `cy.reload()` | Recarga la página |
| `cy.screenshot('nombre')` | Guarda una captura |

### Aserciones comunes

```javascript
cy.url().should('include', '/commands/actions')
cy.contains('h1', 'Actions').should('be.visible')
cy.get('.action-select').select('apples').should('have.value', 'fr-apples')
cy.get('.action-checkboxes [type="checkbox"]').first().check().should('be.checked')
```

Una prueba sin aserciones solo comprueba que los elementos existen y se pueden usar. No revisa que el resultado sea correcto.

### Los comandos no son inmediatos

Cypress forma una fila con los comandos y los ejecuta después. Por eso no se guarda el resultado en una variable:

```javascript
const boton = cy.get('button')   // Mal: no contiene el botón
cy.get('button').as('boton')     // Bien
cy.get('@boton').click()
```

## 5. Interceptar la red

`cy.intercept` observa o cambia las peticiones de la página.

**Esperar una petición real:**

```javascript
cy.intercept('GET', '**/comments/*').as('comentario')
cy.get('.network-btn').click()
cy.wait('@comentario').its('response.statusCode').should('eq', 200)
```

**Responder con datos inventados:**

```javascript
cy.intercept('GET', '**/comments/*', { body: { body: 'Comentario de prueba' } }).as('comentario')
cy.visit('https://example.cypress.io/commands/network-requests')
cy.get('.network-btn').click()
cy.wait('@comentario')
cy.get('.network-comment').should('contain', 'Comentario de prueba')
```

Con datos inventados la prueba no depende del servidor y se pueden simular errores difíciles de provocar.

## 6. Pruebas que duran

### Selectores

| Selector | Qué tan estable es |
|---|---|
| `body > div > main > form > button` | Muy poco: falla al mover cualquier elemento |
| `.btn-primary` | Poco: cambia con el diseño |
| `#guardar` | Bueno |
| `[data-cy="guardar"]` | El mejor: existe solo para las pruebas |

```html
<button data-cy="guardar">Guardar</button>
```

```javascript
cy.get('[data-cy="guardar"]').click()
```

### Esperas

`cy.wait(5000)` siempre detiene la prueba cinco segundos y aun así puede fallar en un equipo lento. Es mejor esperar **algo concreto**: un elemento con `should` o una petición con `cy.wait('@nombre')`.

### Independencia

Cada prueba debe funcionar sola y en cualquier orden. Si una borra los datos que otra necesita, el resultado depende del orden de los archivos. Se evita al preparar los datos antes de cada prueba.

### Comandos propios

Lo que se repite se guarda en `cypress/support`:

```javascript
Cypress.Commands.add('entrar', (correo, contrasena) => {
  cy.visit('/')
  cy.get('#username').type(correo)
  cy.get('#password').type(contrasena)
  cy.contains('button', 'Iniciar sesión').click()
})
```

```javascript
cy.entrar('persona@example.com', 'Ejemplo123')
```

### Errores de la página

Cypress falla si la página lanza un error de JavaScript. Se puede ignorar así:

```javascript
cy.on('uncaught:exception', () => false)
```

Conviene evitarlo: también oculta defectos reales. Si es necesario, se ignora solo el mensaje conocido.

## 7. Rendimiento con JMeter

| Prueba | Pregunta que responde |
|---|---|
| **Carga** | ¿Responde a tiempo con los usuarios esperados? |
| **Estrés** | ¿Con cuántos deja de funcionar? |
| **Resistencia** | ¿Se mantiene estable durante horas? |

[Apache JMeter](https://jmeter.apache.org/) es un programa gratuito que envía muchas peticiones a la vez. Funciona con HTTP, FTP, bases de datos y otros protocolos. Necesita Java.

| Elemento | Para qué sirve |
|---|---|
| **Test Plan** | Contiene toda la prueba |
| **Thread Group** | Los usuarios simulados |
| **Sampler** | La petición que se envía |
| **Assertion** | Comprueba la respuesta, el tiempo o el tamaño |
| **Listener** | Muestra los resultados |

### Configurar los usuarios

| Campo | Qué define | Ejemplo |
|---|---|---|
| *Number of Threads* | Cuántos usuarios | 100 |
| *Ramp-up period* | En cuántos segundos entran todos | 20 |
| *Loop Count* | Cuántas veces repite cada uno | 5 |

En ese ejemplo entran 5 usuarios por segundo y se envían 100 × 5 = 500 peticiones por cada *sampler*.

### Leer los resultados

| Medida | Qué indica |
|---|---|
| **Promedio** | Tiempo medio; un valor extremo lo altera |
| **Percentil 95** | El 95 % de las peticiones tardó eso o menos |
| **Error %** | Peticiones que fallaron |
| **Throughput** | Peticiones atendidas por segundo |

### Recomendaciones

- Usar la interfaz solo para crear el plan. Para medir, ejecutar `jmeter -n -t plan.jmx -l resultados.jtl`.
- Agregar pausas entre peticiones, como haría una persona.
- Revisar la memoria y el procesador del servidor durante la prueba.
- Recordar que JMeter no dibuja la página: mide el servidor, no lo que tarda el navegador.
- Probar solo servidores propios. Enviar miles de peticiones a otro es un ataque.

## 8. Pruebas de aplicaciones móviles

Un teléfono agrega problemas que una página no tiene: muchas pantallas y versiones, batería limitada, conexión que se pierde e interrupciones.

| Tipo | Qué se prueba |
|---|---|
| **Funcional** | Registro, navegación y funciones propias |
| **Usabilidad** | Botones claros y del tamaño de un dedo |
| **Rendimiento** | Tiempo de inicio y respuesta con mala conexión |
| **Compatibilidad** | Tamaños de pantalla, versiones, cámara y GPS |
| **Seguridad** | Datos cifrados, permisos y entradas |
| **Idioma y región** | Traducciones, fechas y monedas |
| **Instalación y actualización** | Instalar, actualizar sin perder datos y desinstalar |
| **Consumo** | Batería, memoria y almacenamiento |
| **Interrupciones** | Llamadas, notificaciones y pérdida de red |
| **Accesibilidad** | Lector de pantalla, contraste y texto grande |

### Emulador o teléfono real

| | Emulador | Teléfono real |
|---|---|---|
| Costo | Gratis | Hay que tenerlo |
| Muchos modelos | Sí | Difícil |
| Batería, cámara y llamadas | Simuladas | Reales |

Conviene usar el emulador durante el desarrollo y al menos un teléfono real antes de publicar.

## 9. Appium

[Appium](https://appium.io/) automatiza aplicaciones de Android y iOS sin modificarlas. Usa el protocolo WebDriver, el mismo de Selenium, y se puede programar en varios lenguajes.

```mermaid
flowchart LR
    P[Prueba<br>JavaScript, Java, Python…] -->|WebDriver| S[Servidor Appium]
    S --> A[Android<br>UiAutomator2]
    S --> I[iOS<br>XCUITest]
```

```bash
npm install -g appium
appium driver install uiautomator2
appium driver doctor uiautomator2
appium
```

Necesita el SDK de Android y la variable `ANDROID_HOME`. Para iOS hace falta una Mac con Xcode.

| Localizador | Cuándo usarlo |
|---|---|
| Accessibility ID | Primera opción: también ayuda a la accesibilidad |
| ID | Bueno, si es único |
| UIAutomator o Predicate String | Para búsquedas propias de cada sistema |
| Class Name | Poco preciso |
| XPath | Último recurso: es lento y frágil |

Un patrón útil es **Page Object Model**: cada pantalla tiene una clase con sus elementos y acciones. Si cambia la pantalla, se corrige un solo archivo.

## 10. Cerrar las pruebas

El **reporte final** resume lo que se probó y ayuda a decidir si se publica.

| Parte | Qué lleva |
|---|---|
| Resumen | Qué se probó y la conclusión |
| Alcance y entorno | Tipos de prueba, navegadores y versiones |
| Resultados | Cada caso con su estado |
| Métricas | Porcentaje aprobado, defectos abiertos y cobertura |
| Defectos | Descripción, gravedad y estado |
| Recomendaciones | Qué corregir antes de publicar |

```math
\text{Tasa de éxito} = \frac{\text{casos aprobados}}{\text{casos ejecutados}} \times 100
```

El porcentaje no decide por sí solo. Con 5 de 6 casos aprobados (83.33 %), si el que falla es una vulnerabilidad, el sistema no está listo.

Toda cifra debe decir **cómo se obtuvo**. Una cobertura del 85 % sin el informe que la respalde no se puede comprobar.

## 11. Preguntas de repaso

<details>
<summary>1. ¿Qué heurística cumple una ventana que pregunta "¿Seguro que quieres borrar?"?</summary>

La quinta, prevención de errores. Un botón para deshacer cumpliría la tercera, control y libertad.
</details>

<details>
<summary>2. ¿Una evaluación heurística sustituye a las pruebas con usuarios?</summary>

No. La primera encuentra problemas de diseño conocidos. Las personas reales muestran dificultades que nadie previó.
</details>

<details>
<summary>3. ¿Por qué cy.wait(5000) es mala práctica?</summary>

Porque siempre detiene la prueba ese tiempo y no garantiza que la página esté lista. Es mejor esperar un elemento o una petición.
</details>

<details>
<summary>4. Una prueba de Cypress hace clic en "Eliminar" y termina. ¿Qué le falta?</summary>

Una aserción que compruebe que el registro ya no aparece. Sin ella, la prueba pasa aunque no se borre nada.
</details>

<details>
<summary>5. ¿Qué diferencia hay entre carga y estrés?</summary>

La de carga usa la cantidad esperada de usuarios. La de estrés la aumenta hasta encontrar el límite.
</details>

<details>
<summary>6. JMeter tiene 50 usuarios, ramp-up de 10 y 4 repeticiones. ¿Cuántas peticiones envía?</summary>

50 × 4 = 200 por cada *sampler*. Entran 5 usuarios por segundo.
</details>

<details>
<summary>7. ¿Qué pruebas necesita un teléfono que una página de escritorio no?</summary>

Interrupciones, batería, instalación, permisos y pérdida de conexión, entre otras.
</details>

## 12. Para profundizar

- [Las diez heurísticas](https://www.nngroup.com/articles/ten-usability-heuristics/): explicación y ejemplos.
- [Documentación de Cypress](https://docs.cypress.io/app/get-started/why-cypress): instalación, comandos y buenas prácticas.
- [Buenas prácticas de Cypress](https://docs.cypress.io/app/core-concepts/best-practices): selectores, esperas e independencia.
- [Manual de JMeter](https://jmeter.apache.org/usermanual/get-started.html): primeros pasos.
- [Documentación de Appium](https://appium.io/docs/en/latest/): instalación y controladores.
- [Pruebas en Android](https://developer.android.com/training/testing): guía oficial.

Volver al inicio: [Unidad 1 — Fundamentos de las pruebas de software](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md)

[Trabajos de la unidad](Trabajos/README.md) · [Volver a la materia](../README.md)
