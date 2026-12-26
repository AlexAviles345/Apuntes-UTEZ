//PRUEBA MQTT
//#include <WiFi.h> //----ESP32
#include <ESP8266WiFi.h>
#include <PubSubClient.h>
#include "credenciales.h"

#define ledpin D1
//#define pinRele D1
#define fotopin A0

WiFiClient esp82Client;
PubSubClient mqttClient(esp82Client);

// CREDENCIALES DE LA RED WIFI
const char* ssid     = WIFI_SSID;
const char* password = WIFI_PASSWORD;

char *server = MQTT_SERVIDOR;
int port = 1883;

int var = 0;
int ledval = 0;
int fotoval = 0;
char datos[40];
String resultS = "";

void wifiInit() {
    Serial.print("Conectándose a ");
    Serial.println(ssid);

    WiFi.begin(ssid, password);

    while (WiFi.status() != WL_CONNECTED) {
      Serial.print(".");
        delay(500);  
    }
    Serial.println("");
    Serial.println("Conectado a WiFi");
    Serial.println("Dirección IP: ");
    Serial.println(WiFi.localIP());
  }

void callback(char* topic, byte* payload, unsigned int length) {
  Serial.print("Mensaje recibido [");
  Serial.print(topic);
  Serial.print("] ");

  char payload_string[length + 1];
  
  int resultI;

  memcpy(payload_string, payload, length);
  payload_string[length] = '\0';
  resultI = atoi(payload_string);
  
  var = resultI;

  resultS = "";
  
  for (int i=0;i<length;i++) {
    resultS= resultS + (char)payload[i];
  }
  Serial.println();
}


void reconnect() {
  while (!mqttClient.connected()) {
    Serial.print("Intentando conectarse MQTT...");

    if (mqttClient.connect("")) {
      Serial.println("Conectado");

      mqttClient.subscribe("utez/cecadec");
      
    } else {
      Serial.print("Fallo, rc=");
      Serial.print(mqttClient.state());
      Serial.println(" intentar de nuevo en 5 segundos");
      // Wait 5 seconds before retrying
      delay(5000);
    }
  }
}

void setup()
{
  pinMode(ledpin,OUTPUT);
  Serial.begin(9600);
  delay(10);
  wifiInit();
  mqttClient.setServer(server, port);
  mqttClient.setCallback(callback);
}

void loop()
{
   if (!mqttClient.connected()) {
    reconnect();
  }
  mqttClient.loop();

  Serial.print("String: ");
  Serial.println(resultS);

  if(var == 0)
  {
  digitalWrite(ledpin,LOW);
  }
  else if (var == 1)
  {
  digitalWrite(ledpin,HIGH);
  }

  //fotoval = analogRead(fotopin);
   fotoval = analogRead(fotopin);
   fotoval = 21;
  Serial.print("Foto: ");
  Serial.println(fotoval);

  sprintf(datos, "Humedad: %d ", fotoval);
  mqttClient.publish("utez/docencia6",datos);
  
  delay(5000);
  
  
}
