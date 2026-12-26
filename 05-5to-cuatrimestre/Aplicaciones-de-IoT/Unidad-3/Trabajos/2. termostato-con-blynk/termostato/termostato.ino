//-------------CREDENCIALES DE BLYNK-------------------------
#include "credenciales.h"
//----------BIBLIOTECAS-------------------------------------------------------------
#define BLYNK_PRINT Serial
#include <ESP8266WiFi.h>         // Biblioteca para WiFi del ESP8266
#include <BlynkSimpleEsp8266.h>  // Biblioteca para conectar con Blynk
#include <Adafruit_Sensor.h>     // Biblioteca para sensores Adafruit
#include <DHT.h>                 // Biblioteca para sensor DHT
#include <Wire.h>                // Biblioteca para comunicación I2C
#include <Adafruit_SSD1306.h>    // Biblioteca para pantalla OLED
#include <Adafruit_GFX.h>        // Biblioteca para gráficos

// Definiciones para la pantalla OLED
#define ANCHO_DISPLAY 128
#define ALTO_DISPLAY 64
#define OLED_SDA D2              // Pin SDA para la OLED (GPIO4)
#define OLED_SCL D1              // Pin SCL para la OLED (GPIO5)

// Definiciones para el sensor DHT
#define DHTPIN D4                // Pin donde está conectado el sensor DHT11 (GPIO2)
#define DHTTYPE DHT11            // Tipo de sensor DHT

// Definiciones para los LEDs y relés
#define LED_AZUL D8              // LED Azul para el aire acondicionado (GPIO15)
#define LED_ROJO D0              // LED Rojo para el calefactor (GPIO16)
#define RELAY_AC D7              // Relevador para el ventilador del aire acondicionado (GPIO13)
#define RELAY_HEAT D6            // Relevador para el ventilador del calefactor (GPIO12)

// Definiciones para los botones físicos
#define BTN_AC D3                // Botón físico para el aire acondicionado (GPIO0)
#define BTN_HEAT D5              // Botón físico para el calefactor (GPIO14)

// Credenciales de WiFi
char ssid[] = WIFI_SSID;       // Nombre de  red WiFi
char pass[] = WIFI_PASSWORD;    // Contraseña de  red WiFi

// Variables globales
float temperatura = 25.0;        // Temperatura actual (valor inicial)
float humedad = 50.0;            // Humedad actual (valor inicial)
float tempDeseada = 25.0;        // Temperatura deseada (valor inicial)
bool modoAuto = false;           // COMENZAMOS EN MODO MANUAL
bool acEncendido = false;        // Estado del aire acondicionado

bool calefactorEncendido = false; // Estado del calefactor

// Variables para botones
int currentBtnACState = HIGH;    // Estado actual del botón AC
int currentBtnHeatState = HIGH;  // Estado actual del botón calefactor
int lastBtnACState = HIGH;       // Estado anterior del botón AC
int lastBtnHeatState = HIGH;     // Estado anterior del botón calefactor
unsigned long lastDebounceTimeAC = 0;    // Tiempo para debounce de AC
unsigned long lastDebounceTimeHeat = 0;  // Tiempo para debounce de calefactor
unsigned long debounceDelay = 50;        // Tiempo de debounce en ms

unsigned long lastBlinkTime = 0;
bool blinkState = false;
bool diagnosticActive = true;

// Inicializar objetos
DHT dht(DHTPIN, DHTTYPE);
Adafruit_SSD1306 display(ANCHO_DISPLAY, ALTO_DISPLAY, &Wire, -1);
BlynkTimer timer;

// Función de prueba para parpadear LEDs
void blinkDiagnostic() {

  if (!diagnosticActive) {
    return;  // Si el diagnóstico no está activo, salir de la función
  }

  if (millis() - lastBlinkTime > 1000) {
    lastBlinkTime = millis();
    blinkState = !blinkState;

    digitalWrite(LED_AZUL, blinkState);
    digitalWrite(LED_ROJO, blinkState);

    // Desactivar el modo diagnóstico después de 10 segundos
    if (millis() > 10000) {
      diagnosticActive = false;
      digitalWrite(LED_AZUL, acEncendido ? HIGH : LOW);
      digitalWrite(LED_ROJO, calefactorEncendido ? HIGH : LOW);
    }
  }
}

// Función para leer los sensores y actualizar Blynk
void leerSensores() {
  // Leer temperatura y humedad
  float tempLeida = dht.readTemperature();
  float humLeida = dht.readHumidity();

  // Verificar si la lectura fue exitosa
  if (!isnan(tempLeida) && !isnan(humLeida)) {
    temperatura = tempLeida;
    humedad = humLeida;
  }

  // Mostrar en el monitor serial - DIAGNÓSTICO
  Serial.print("Modo: ");
  Serial.print(modoAuto ? "AUTOMATICO" : "MANUAL");
  Serial.print(" | Temp: ");
  Serial.print(temperatura);
  Serial.print("°C | Hum: ");
  Serial.print(humedad);
  Serial.print("% | AC: ");
  Serial.print(acEncendido ? "ON" : "OFF");
  Serial.print(" | Calefactor: ");
  Serial.println(calefactorEncendido ? "ON" : "OFF");

  // Enviar datos a Blynk
  Blynk.virtualWrite(V0, temperatura);
  Blynk.virtualWrite(V1, humedad);

  // Actualizar la pantalla OLED
  actualizarOLED();

  // Controlar los dispositivos si está en modo automático
  if (modoAuto) {
    controlarDispositivos();
  }
}

// Función para actualizar la pantalla OLED
void actualizarOLED() {
  display.clearDisplay();
  display.setTextSize(1);
  display.setTextColor(WHITE);

  // Mostrar temperatura actual
  display.setCursor(0, 10);
  display.print("Temp: ");
  display.print(temperatura);
  display.println(" C");

  // Mostrar humedad actual
  //display.setCursor(0, 10);
  //display.print("Hum: ");
  //display.print(humedad);

  //display.println(" %");

  // Mostrar temperatura deseada
  display.setCursor(0, 20);
  display.print("Temp Deseada: ");
  display.print(tempDeseada);
  display.println(" C");

  // Mostrar modo
  display.setCursor(0, 30);
  display.print("Modo: ");
  display.println(modoAuto ? "Automatico" : "MANUAL");

  // Mostrar estado de los dispositivos
  display.setCursor(0, 40);
  display.print("AC: ");
  display.println(acEncendido ? "ON" : "OFF");

  display.setCursor(0, 50);
  display.print("Calefactor: ");
  display.println(calefactorEncendido ? "ON" : "OFF");

  display.display();
}

// Función para controlar los dispositivos (aire acondicionado y calefactor)
void controlarDispositivos() {
  // Si la temperatura actual es mayor que la deseada , encender AC(AIRE CONDICIONADO)
  if (temperatura > tempDeseada ) {
    encenderAC();
    apagarCalefactor();
  }
  // Si la temperatura actual es menor que la deseada , encender calefactor
   else if (temperatura < tempDeseada ) {
    apagarAC();
    encenderCalefactor();
  }
  // Si la temperatura está dentro del rango  de la deseada, apagar ambos
   else if(temperatura == tempDeseada) {
    apagarAC();
    delay(100);  // DEKAY PARA QUE SE EJECUTE BIEN
    apagarCalefactor();
    delay(100);

    //  asegurar que ambos estén apagados
    digitalWrite(RELAY_AC, HIGH);

    digitalWrite(RELAY_HEAT, HIGH);
    digitalWrite(LED_AZUL, LOW);
    digitalWrite(LED_ROJO, LOW);

    // Actualizar las variables de estado
    acEncendido = false;
    calefactorEncendido = false;

    // Actualizar estado en Blynk
    Blynk.virtualWrite(V2, 0);
    Blynk.virtualWrite(V3, 0);

    Serial.println("----> Ambos dispositivos APAGADOS (temperatura en rango deseado)");
  }
}

// Funciones para controlar el aire acondicionado
void encenderAC() {
  if (!diagnosticActive) {
    digitalWrite(LED_AZUL, HIGH);
  }
  digitalWrite(RELAY_AC, LOW);
  acEncendido = true;
  Blynk.virtualWrite(V2, 1);  // Actualizar estado en Blynk
  Serial.println("----> Aire acondicionado ENCENDIDO");
}

void apagarAC() {
  if (!diagnosticActive) {
    digitalWrite(LED_AZUL, LOW);
  }
  digitalWrite(RELAY_AC, HIGH);
  acEncendido = false;
  Blynk.virtualWrite(V2, 0);  // Actualizar estado en Blynk
  Serial.println("----> Aire acondicionado APAGADO");
}

// Funciones para controlar el calefactor
void encenderCalefactor() {
  if (!diagnosticActive) {
    digitalWrite(LED_ROJO, HIGH);
  }
  digitalWrite(RELAY_HEAT, LOW);
  calefactorEncendido = true;
  Blynk.virtualWrite(V3, 1);  // Actualizar estado en Blynk
  Serial.println("----> Calefactor ENCENDIDO");
}

void apagarCalefactor() {
  if (!diagnosticActive) {
    digitalWrite(LED_ROJO, LOW);
  }
  digitalWrite(RELAY_HEAT, HIGH);
  calefactorEncendido = false;
  Blynk.virtualWrite(V3, 0);  // Actualizar estado en Blynk
  Serial.println("----> Calefactor APAGADO");
}

// Función  para leer los botones físicos
void leerBotones() {
  // Leer los estados actuales de los botones
  currentBtnACState = digitalRead(BTN_AC);
  currentBtnHeatState = digitalRead(BTN_HEAT);

  if (currentBtnACState == LOW) {
    Serial.println("BOTÓN AC PRESIONADO");
  }

  if (currentBtnHeatState == LOW) {
    Serial.println("BOTÓN CALEFACTOR PRESIONADO");
  }

  // Debounce para botón AC
  if ((millis() - lastDebounceTimeAC) > debounceDelay) {
    // Si hay un cambio de estado
    if (lastBtnACState == HIGH && currentBtnACState == LOW) {
      Serial.println("**  BOTÓN AC DETECTADO **");

      if (!modoAuto) {  // Solo en modo manual
        Serial.println("** CAMBIO DE ESTADO AC (modo manual) **");
        // Cambiar estado del AC
        if (acEncendido) {
          apagarAC();
        } else {
          encenderAC();
          apagarCalefactor();  // Apagar calefactor si se enciende el AC
        }
      }
    }
    lastDebounceTimeAC = millis();
  }
  lastBtnACState = currentBtnACState;

  // Debounce para botón CALEFACTOR
  if ((millis() - lastDebounceTimeHeat) > debounceDelay) {
    // Si hay un cambio de estado (presionar el botón)

    if (lastBtnHeatState == HIGH && currentBtnHeatState == LOW) {
      Serial.println("** EVENTO BOTÓN CALEFACTOR DETECTADO **");

      if (!modoAuto) {  // Solo en modo manual
        Serial.println("** CAMBIO DE ESTADO CALEFACTOR (modo manual) **");
        // Cambiar estado del calefactor
        if (calefactorEncendido) {
          apagarCalefactor();
        } else {
          encenderCalefactor();
          apagarAC();  // Apagar AC si se enciende el calefactor
        }
      }
    }
    lastDebounceTimeHeat = millis();
  }
  lastBtnHeatState = currentBtnHeatState;
}

// Manejadores para eventos de Blynk
BLYNK_WRITE(V4) {  // V4 para cambiar el modo
  int nuevoModo = param.asInt();

  Serial.print("Cambio de modo recibido de Blynk: ");
  Serial.println(nuevoModo);

  if (nuevoModo == 0) {
    modoAuto = false;
    Serial.println("***** CAMBIO A MODO MANUAL *****");
  } else {
    modoAuto = true;
    Serial.println("***** CAMBIO A MODO AUTOMÁTICO *****");
    controlarDispositivos();  // Aplicar control automático inmediatamente
  }

  // Indicar cambio de modo con LEDs
  if (modoAuto) {
    digitalWrite(LED_AZUL, LOW);
    digitalWrite(LED_ROJO, HIGH);
    delay(500);
    digitalWrite(LED_ROJO, LOW);
  } else {
    digitalWrite(LED_ROJO, LOW);
    digitalWrite(LED_AZUL, HIGH);
    delay(500);
    digitalWrite(LED_AZUL, LOW);
  }
}

BLYNK_WRITE(V5) {  // V5 para cambiar la temperatura deseada
  tempDeseada = param.asFloat();
  Serial.print("Nueva temperatura deseada: ");
  Serial.println(tempDeseada);

  if (modoAuto) {
    controlarDispositivos();
  }
}

BLYNK_WRITE(V2) {  // V2 para control manual del aire acondicionado
  int estadoAC = param.asInt();
  Serial.print("Control AC desde Blynk: ");
  Serial.println(estadoAC);

  if (!modoAuto) {  // Solo funciona en modo manual
    if (estadoAC == 1) {
      encenderAC();
      apagarCalefactor();
    } else {
      apagarAC();
    }
  } else {
    // Revertir estado en Blynk si estamos en modo auto
    Blynk.virtualWrite(V2, acEncendido ? 1 : 0);
    Serial.println("Control AC ignorado (modo auto)");
  }
}

BLYNK_WRITE(V3) {  // V3 para control manual del calefactor
  int estadoCalefactor = param.asInt();
  Serial.print("Control Calefactor desde Blynk: ");
  Serial.println(estadoCalefactor);

  if (!modoAuto) {  // Solo funciona en modo manual
    if (estadoCalefactor == 1) {
      encenderCalefactor();
      apagarAC();
    } else {
      apagarCalefactor();
    }
  } else {
    // Revertir estado en Blynk si estamos en modo auto
    Blynk.virtualWrite(V3, calefactorEncendido ? 1 : 0);
    Serial.println("Control Calefactor ignorado (modo auto)");
  }
}

void setup() {
  // Iniciar comunicación serial a 9600
  Serial.begin(9600);
  delay(500);
  Serial.println("\n\n=== INICIANDO SISTEMA VENTILADOR CON MODO DE DIAGNÓSTICO ===");

  // Configurar los pines I2C para la pantalla OLED
  Wire.begin(OLED_SDA, OLED_SCL);

  // Configurar los pines
  pinMode(LED_AZUL, OUTPUT);
  pinMode(LED_ROJO, OUTPUT);
  pinMode(RELAY_AC, OUTPUT);
  pinMode(RELAY_HEAT, OUTPUT);
  pinMode(BTN_AC, INPUT_PULLUP);
  pinMode(BTN_HEAT, INPUT_PULLUP);

  // Test  de LEDs
  digitalWrite(LED_AZUL, HIGH);
  digitalWrite(LED_ROJO, HIGH);
  delay(1000);
  digitalWrite(LED_AZUL, LOW);
  digitalWrite(LED_ROJO, LOW);

  // Asegurar que relés esten apagados
  digitalWrite(RELAY_AC, HIGH);
  digitalWrite(RELAY_HEAT, HIGH);

  // Inicializar sensor DHT
  dht.begin();
  Serial.println("Sensor DHT iniciado");

  // Inicializar pantalla OLED
  if (!display.begin(SSD1306_SWITCHCAPVCC, 0x3C)) {
    Serial.println("ERROR: No se pudo iniciar la pantalla OLED");
  } else {
    Serial.println("Pantalla OLED iniciada correctamente");
    display.clearDisplay();
    display.setTextSize(1);
    display.setTextColor(WHITE);
    display.setCursor(0, 0);
    display.println("Sistema VENTILADOR");
    display.setCursor(0, 10);
    display.println("Modo diagnostico");
    display.setCursor(0, 20);

    display.println("Iniciando...");
    display.display();
  }

  // Mostrar el estado inicial del sistema
  Serial.println("\n--- ESTADO INICIAL DEL SISTEMA ---");
  Serial.print("Modo: ");
  Serial.println(modoAuto ? "AUTOMATICO" : "MANUAL");
  Serial.print("Temperatura: ");
  Serial.print(temperatura);
  Serial.println(" C");
  Serial.print("Temperatura deseada: ");
  Serial.print(tempDeseada);
  Serial.println(" C");
  Serial.print("AC: ");
  Serial.println(acEncendido ? "ON" : "OFF");
  Serial.print("Calefactor: ");
  Serial.println(calefactorEncendido ? "ON" : "OFF");

  // Conectar a Blynk
  Serial.println("\nConectando a WiFi y Blynk...");
  Blynk.begin(BLYNK_AUTH_TOKEN, ssid, pass);

  //  estado inicial con la app
  Serial.println("Sincronizando estado con Blynk...");
  Blynk.virtualWrite(V0, temperatura);
  Blynk.virtualWrite(V1, humedad);
  Blynk.virtualWrite(V2, acEncendido ? 1 : 0);
  Blynk.virtualWrite(V3, calefactorEncendido ? 1 : 0);
  Blynk.virtualWrite(V4, modoAuto ? 1 : 0);  // Sincronizar modo (0=manual, 1=auto)
  Blynk.virtualWrite(V5, tempDeseada);

  // Configurar temporizadores
  timer.setInterval(2000L, leerSensores);   // Leer sensores cada 2 segundos
  timer.setInterval(100L, leerBotones);     // Leer botones cada 0.1 segundos
  timer.setInterval(500L, blinkDiagnostic); // Parpadeo de comprobacion

  // Activar modo diagnóstico
  diagnosticActive = true;

  Serial.println("\n=== SISTEMA INICIADO CORRECTAMENTE ===");
  Serial.println("Iniciando en MODO MANUAL");
  Serial.println("====================================\n");
}
void loop() {
  Blynk.run();  // Mantener la conexión con Blynk
  timer.run();  // Ejecutar los temporizadores
}
