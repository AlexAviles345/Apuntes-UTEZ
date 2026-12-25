#include <ThingsBoard.h> // Librería para conexión con ThingsBoard
#include <DHT.h>         // Librería para el sensor de temperatura y humedad
#include <ESP8266WiFi.h> // Librería para el módulo WiFi

// Parámetros de la red WiFi
#define WIFI_AP "NOMBRE_DE_TU_RED"
#define WIFI_PASSWORD "CLAVE_DE_TU_RED"

// Token de acceso de ThingsBoard
#define TOKEN "TOKEN_DEL_DISPOSITIVO"

// Nombre del servidor
char thingsboardServer[] = "demo.thingsboard.io";

// Crear objeto de la librería WiFi
WiFiClient espClient;

// Variable para el uso de millis como control de tiempo de envío
long lastSend = 0;

// Crear objeto de la biblioteca ThingsBoard
ThingsBoard tb(espClient);

// Variable para almacenar el estatus de la conexión WiFi
int status = WL_IDLE_STATUS;

// Pines del sensor ultrasónico
#define TRIG D0
#define ECHO D3

// Pin del buzzer
#define buzzerA D8

// Pines de los LEDs
#define led2 D1
#define led3 D2
#define led5 D4
#define led6 D5
#define led8 D7
#define led9 D9

// Valor máximo de distancia (tanque vacío)
const long distanciaMaxima = 25;

// Declaraciones de funciones
void initWifi();
void reconnected();
void enviarDistancia();
void medirDistancia(long &distancia);

void setup() {
  Serial.begin(9600);

  // Configurar WiFi y sensores
  WiFi.begin(WIFI_AP, WIFI_PASSWORD);
  initWifi();

  // Configuración de pines
  pinMode(buzzerA, OUTPUT);
  pinMode(TRIG, OUTPUT);
  pinMode(ECHO, INPUT);

  pinMode(led2, OUTPUT);
  pinMode(led3, OUTPUT);
  pinMode(led5, OUTPUT);
  pinMode(led6, OUTPUT);
  pinMode(led8, OUTPUT);
  pinMode(led9, OUTPUT);
}

void loop() {
  // Verificar conexión WiFi
  status = WiFi.status();
  if (status != WL_CONNECTED) {
    while (status != WL_CONNECTED) {
      Serial.println("INTENTANDO CONECTAR A LA RED WIFI...");
      WiFi.begin(WIFI_AP, WIFI_PASSWORD);
      delay(500);
      status = WiFi.status();
    }
    Serial.println("CONEXIÓN EXITOSA");
  }

  // Verificar conexión a ThingsBoard
  if (!tb.connected()) {
    reconnected();
  }

  // Enviar datos cada 1 segundo
  if (millis() - lastSend > 1000) {
    enviarDistancia();
    lastSend = millis();
  }

  tb.loop();
}

void initWifi() {
  Serial.println("INTENTANDO CONEXIÓN A LA RED WIFI...");
  WiFi.begin(WIFI_AP, WIFI_PASSWORD);
  while (WiFi.status() != WL_CONNECTED) {
    Serial.print(".");
    delay(500);
  }
  Serial.println("\nCONEXIÓN EXITOSA");
}

void reconnected() {
  while (!tb.connected()) {
    Serial.println("INTENTANDO CONEXIÓN AL SERVIDOR THINGSBOARD...");
    if (tb.connect(thingsboardServer, TOKEN)) {
      Serial.println("CONECTADO A THINGSBOARD");
    } else {
      Serial.println("FALLO EN LA CONEXIÓN. REINTENTANDO EN 5 SEGUNDOS...");
      delay(5000);
    }
  }
}

void medirDistancia(long &distancia) {
  // Medir la distancia usando el sensor ultrasónico
  digitalWrite(TRIG, LOW);
  delayMicroseconds(5);
  digitalWrite(TRIG, HIGH);
  delayMicroseconds(10);
  digitalWrite(TRIG, LOW);

  long tiempo = pulseIn(ECHO, HIGH);
  distancia = tiempo * 0.0340 / 2;

  Serial.print("Distancia medida: ");
  Serial.print(distancia);
  Serial.println(" cm");
}

void enviarDistancia() {
  long distancia = 0;
  medirDistancia(distancia);

  // Invertir la distancia para que 0 sea lleno y 25 sea vacío
  long distanciaInvertida = distanciaMaxima - distancia;
  if (distanciaInvertida < 0) distanciaInvertida = 0; // Limitar valores negativos

  Serial.print("Distancia invertida: ");
  Serial.println(distanciaInvertida);

  // Enviar la distancia invertida a ThingsBoard
  tb.sendTelemetryFloat("nivel_tanque", distanciaInvertida);

   // Controlar LEDs según la distancia
  digitalWrite(led2, HIGH);
  digitalWrite(led3, LOW);
  digitalWrite(led5, LOW);
  digitalWrite(led6, LOW);
  digitalWrite(led8, LOW);
  digitalWrite(led9, LOW);
  digitalWrite(buzzerA, LOW);

  if (distancia > 25) {
    // Todos apagados
  } else if (distancia > 20) {
    digitalWrite(led2, HIGH);
  } else if (distancia > 17) {
    digitalWrite(led2, HIGH);
    digitalWrite(led3, HIGH);
  } else if (distancia > 13) {
    digitalWrite(led2, HIGH);
    digitalWrite(led3, HIGH);
    digitalWrite(led5, HIGH);
  } else if (distancia > 10) {
    digitalWrite(led2, HIGH);
    digitalWrite(led3, HIGH);
    digitalWrite(led5, HIGH);
    digitalWrite(led6, HIGH);
  } else if (distancia > 7) {
    digitalWrite(led2, HIGH);
    digitalWrite(led3, HIGH);
    digitalWrite(led5, HIGH);
    digitalWrite(led6, HIGH);
    digitalWrite(led8, HIGH);
  } else {
    // Muy cerca: encender todos los LEDs y el buzzer
    digitalWrite(led2, HIGH);
    digitalWrite(led3, HIGH);
    digitalWrite(led5, HIGH);
    digitalWrite(led6, HIGH);
    digitalWrite(led8, HIGH);
    digitalWrite(led9, HIGH);
    digitalWrite(buzzerA, HIGH);
  }

}
