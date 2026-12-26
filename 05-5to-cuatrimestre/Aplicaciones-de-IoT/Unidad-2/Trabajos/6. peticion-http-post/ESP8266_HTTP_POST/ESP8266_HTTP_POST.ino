// METODO POST ESP8266-SERVIDOR
#include <ESP8266WiFi.h> //HABILITAR LA FUNCION WIFI DEL MICROCONTROLADOR
#include <ESP8266HTTPClient.h> // PERMITE SOLICITUDES MEDIANTE HTTP
#include "credenciales.h"

// INGRESAMOS CREDENCIALES DE NUESTRA RED WIFI
const char* ssid     = WIFI_SSID;      // SSID
const char* password = WIFI_PASSWORD;      // Password

// CREAMOS 2 VARIABLES PARA LOS DATOS DE EJEMPLO DE ENVIO
String user = USUARIO;
String pass = CLAVE;

WiFiClient espClient; //CREAMOS EL OBJETO PARA SER CLIENTE DE CONEXION WIFI

void setup() {
Serial.begin(9600); //INICIAMOS MONITOR SERIE
WiFi.begin(ssid, password); //INICIAMOS CONEXION AL ACCESS POINT

Serial.print("Conectando...");
 while(WiFi.status() != WL_CONNECTED){
  delay(500);
  Serial.print("...");
}
Serial.print("Conexion a la red wifi exitosa"); 
}

void loop() {
  if(WiFi.status() == WL_CONNECTED){
  HTTPClient http;
  String datos_a_enviar ="user=" + user + "&pass=" + pass;

  http.begin(espClient, URL_SERVIDOR);
  http.addHeader("Content-Type","application/x-www-form-urlencoded");

  int codigo_respuesta = http.POST(datos_a_enviar);

  if(codigo_respuesta>0){
    Serial.println("Codigo HTTP: " + String(codigo_respuesta));
    if(codigo_respuesta == 200){
      String cuerpo_respuesta = http.getString();
      Serial.println("El servidor respondio:");
      Serial.println(cuerpo_respuesta);
    }

} else {
  Serial.print("Error enviando POST, codigo:");
  Serial.println(codigo_respuesta);
}
 http.end(); // LIBERAMOS RECURSOS
} else {
  Serial.println("Error en la conexion Wifi");
  }
delay(3000);
}
