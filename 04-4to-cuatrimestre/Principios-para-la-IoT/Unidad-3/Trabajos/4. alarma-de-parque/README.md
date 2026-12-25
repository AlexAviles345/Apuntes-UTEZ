# Alarma de parque

Sistema que avisa qué tan cerca está un objeto, como el sensor de reversa de un automóvil: un LED de color y un buzzer cambian según la distancia. Incluye dos programas previos para probar por separado el buzzer y el sensor.

## Objetivo

Objetivo inferido del código.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Hacer sonar un buzzer | [buzzer.ino](proyecto/buzzer/buzzer.ino#L16-L29), líneas 16 a 29 | Cumple |
| Medir distancia con el HC-SR04 | [sensor_ultrasonico.ino](proyecto/sensor_ultrasonico/sensor_ultrasonico.ino#L20-L37), líneas 20 a 37 | Cumple |
| Verde a 1 m o más | [sistema_alarma_parque.ino](proyecto/sistema_alarma_parque/sistema_alarma_parque.ino#L46-L54), líneas 46 a 54 | No cumple: el programa no compila |
| Amarillo y sonido entre 15 cm y 1 m | [sistema_alarma_parque.ino](proyecto/sistema_alarma_parque/sistema_alarma_parque.ino#L56-L70), líneas 56 a 70 | No cumple: el programa no compila |
| Rojo y sonido a menos de 15 cm | [sistema_alarma_parque.ino](proyecto/sistema_alarma_parque/sistema_alarma_parque.ino#L72-L86), líneas 72 a 86 | No cumple: el programa no compila |

## Cómo funciona

El sensor envía un sonido que no se oye y mide cuánto tarda en regresar. Como el sonido va y vuelve, se divide entre dos:

```math
\text{distancia (cm)} = \frac{\text{tiempo } (\mu s) \cdot 0.034}{2}
```

Un eco de 1000 µs corresponde a 17 cm.

```mermaid
flowchart TD
    A["Medir la distancia"] --> B{"¿1 m o más?"}
    B -->|"Sí"| V["LED verde"]
    B -->|"No"| C{"¿15 cm o más?"}
    C -->|"Sí"| M["LED amarillo y sonido"]
    C -->|"No"| R["LED rojo y sonido"]
```

| Componente | Pin |
|---|---|
| Buzzer | D1 |
| LED verde, amarillo y rojo | D2, D3 y D4 |
| TRIG y ECHO del sensor | D6 y D5 |

## Ejecución

1. Prepara el Arduino IDE como indica la [guía de la unidad 2](../../../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#11-preparar-el-arduino-ide).
2. Prueba primero [buzzer.ino](proyecto/buzzer/buzzer.ino) y [sensor_ultrasonico.ino](proyecto/sensor_ultrasonico/sensor_ultrasonico.ino): los dos compilan.
3. Para el sistema completo, usa la versión corregida de esta página. El original no se puede subir a la placa.

## Revisión del trabajo

**Resultado:** No cumple

**Comprobado con:** compilación de los tres programas para NodeMCU con el núcleo ESP8266 3.1.2. El buzzer y el sensor compilan; el sistema de alarma, no. La versión corregida de esta página compila y se simuló con varias distancias. No se probó con la placa.

```text
sistema_alarma_parque.ino:42:4: error: 'tiempo' was not declared in this scope
sistema_alarma_parque.ino:44:4: error: 'distancia' was not declared in this scope
sistema_alarma_parque.ino:59:18: error: 'LEDAVERDE' was not declared in this scope; did you mean 'LEDVERDE'?
sistema_alarma_parque.ino:75:18: error: 'LEDAVERDE' was not declared in this scope; did you mean 'LEDVERDE'?
sistema_alarma_parque.ino:78:18: error: 'LEDAROJO' was not declared in this scope; did you mean 'LEDROJO'?
```

### Lo que está bien

- Se probó cada componente por separado antes de unirlos. Es la forma correcta de armar un sistema.
- Las tres condiciones cubren todas las distancias, sin huecos ni traslapes.
- La medición sigue la secuencia que pide el sensor: 5 µs en bajo y 10 µs en alto.

### Errores y cómo corregirlos

> **Faltan dos variables.** [sistema_alarma_parque.ino](proyecto/sistema_alarma_parque/sistema_alarma_parque.ino#L42-L44), líneas 42 a 44.
>
> **Por qué está mal:** al copiar el código del sensor se trajeron las instrucciones, pero no las declaraciones `long tiempo;` y `long distancia;`. C++ no permite usar una variable sin declararla.
>
> **Cómo mejorarlo:** declárala donde se usa: `long tiempo = pulseIn(ECHO, HIGH);`.

> **Los nombres de los LED no coinciden.** [sistema_alarma_parque.ino](proyecto/sistema_alarma_parque/sistema_alarma_parque.ino#L59), línea 59, y [las líneas 75 a 78](proyecto/sistema_alarma_parque/sistema_alarma_parque.ino#L75-L78).
>
> **Por qué está mal:** arriba se definieron `LEDVERDE` y `LEDROJO`, y después se escribieron `LEDAVERDE` y `LEDAROJO`. Para el compilador son nombres nuevos que no existen.
>
> **Cómo mejorarlo:** usa los nombres definidos. El propio mensaje de error sugiere la corrección: compila seguido y lee la primera línea del error.

> **La alarma mide muy pocas veces.** [sistema_alarma_parque.ino](proyecto/sistema_alarma_parque/sistema_alarma_parque.ino#L62-L69), líneas 62 a 69.
>
> **Por qué está mal:** cada vuelta suma 2.5 segundos de `delay`. A una velocidad de estacionamiento de 1 m/s, el automóvil avanza 2.5 metros entre una medición y otra: puede pasar de "verde" al choque sin ningún aviso.
>
> **Cómo mejorarlo:** mide cada 60 ms y controla el sonido con `millis()`, como en la versión corregida.

> **Amarillo y rojo suenan igual.** [sistema_alarma_parque.ino](proyecto/sistema_alarma_parque/sistema_alarma_parque.ino#L81-L85), líneas 81 a 85.
>
> **Por qué está mal:** los dos casos usan un segundo de sonido y uno de silencio. Quien maneja no ve los LED: el sonido debería decirle qué tan cerca está.
>
> **Cómo mejorarlo:** acelera el sonido al acercarse y déjalo continuo en el rojo.

> **Si no hay eco, avisa peligro.** [sistema_alarma_parque.ino](proyecto/sistema_alarma_parque/sistema_alarma_parque.ino#L42-L73), líneas 42 a 73.
>
> **Por qué está mal:** `pulseIn` devuelve 0 cuando no recibe respuesta, por ejemplo si no hay nada enfrente. La distancia queda en 0 y el sistema enciende el rojo.
>
> **Cómo mejorarlo:** trata el 0 como "sin obstáculo a la vista" y ponle un límite de espera a `pulseIn`.

**Versión corregida:**

```cpp
const int BUZZER = D1, VERDE = D2, AMARILLO = D7, ROJO = D0;
const int TRIG = D6, ECHO = D5;   // ECHO entrega 5 V: usa un divisor de voltaje

unsigned long ultimaMedicion = 0, ultimoCambio = 0;
bool sonando = false;
float distancia = 400;

float medir() {
  digitalWrite(TRIG, LOW);
  delayMicroseconds(5);
  digitalWrite(TRIG, HIGH);
  delayMicroseconds(10);
  digitalWrite(TRIG, LOW);
  unsigned long tiempo = pulseIn(ECHO, HIGH, 25000);   // espera 25 ms como máximo
  if (tiempo == 0) return 400;                         // sin eco: nada cerca
  return tiempo * 0.034 / 2;
}

void sonar(unsigned long intervalo) {
  if (intervalo == 0) {
    sonando = true;                                    // continuo
  } else if (millis() - ultimoCambio >= intervalo) {
    sonando = !sonando;
    ultimoCambio = millis();
  }
  digitalWrite(BUZZER, sonando ? HIGH : LOW);
}

void setup() {
  pinMode(BUZZER, OUTPUT);
  pinMode(VERDE, OUTPUT);
  pinMode(AMARILLO, OUTPUT);
  pinMode(ROJO, OUTPUT);
  pinMode(TRIG, OUTPUT);
  pinMode(ECHO, INPUT);
}

void loop() {
  if (millis() - ultimaMedicion >= 60) {
    distancia = medir();
    ultimaMedicion = millis();
  }

  bool lejos = distancia >= 100;
  bool cerca = distancia < 15;
  digitalWrite(VERDE, lejos ? HIGH : LOW);
  digitalWrite(AMARILLO, !lejos && !cerca ? HIGH : LOW);
  digitalWrite(ROJO, cerca ? HIGH : LOW);

  if (lejos) {
    sonando = false;
    digitalWrite(BUZZER, LOW);
  } else if (cerca) {
    sonar(0);
  } else {
    sonar(distancia * 5);   // 500 ms a 1 m, 75 ms a 15 cm
  }
}
```

### Mejoras opcionales

- Protege el pin de ECHO: el HC-SR04 trabaja a 5 V y la placa a 3.3 V. Un divisor con 1 kΩ y 2 kΩ lo resuelve.
- Deja libres D3 y D4, que definen cómo arranca la placa.
- Quita la variable `amarilloOff`: se declara y nunca se usa.
- En [buzzer.ino](proyecto/buzzer/buzzer.ino#L22-L27), líneas 22 a 27, el buzzer pasivo quedó comentado. Para probarlo usa `tone(buzzerP, 1000);`.

## Conceptos para repasar

- [Sensor ultrasónico](../../Guia%20de%20estudio%20-%20Teoria.md#8-sensor-ultrasónico)
- [Buzzer activo y pasivo](../../Guia%20de%20estudio%20-%20Teoria.md#9-buzzer-activo-y-pasivo)
- [Esperar sin detener el programa](../../Guia%20de%20estudio%20-%20Teoria.md#5-esperar-sin-detener-el-programa)

[Volver a los trabajos](../README.md)
