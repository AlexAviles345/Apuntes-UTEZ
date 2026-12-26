//PRACTICA: ESP8266 - TELEGRAM

//BIBLIOTECAS UTILIZADAS
#include <ESP8266WiFi.h> 
#include <WiFiClientSecure.h> 
#include <UniversalTelegramBot.h>
#include <ArduinoJson.h>
#include "credenciales.h"

// Ingresamos el SSID y Password de nuestra red WI-FI
const char* ssid = WIFI_SSID;
const char* password = WIFI_PASSWORD;

// iniciamos el Bot de Telegram ingresando el Token que recibimos de Botfather
#define BOTtoken TELEGRAM_TOKEN   

// Ingresamos el ID que recibimos del Chat con IDBot
#define CHAT_ID TELEGRAM_CHAT_ID

X509List cert(TELEGRAM_CERTIFICATE_ROOT);
WiFiClientSecure client;
UniversalTelegramBot bot(BOTtoken, client);

//DEFINIMOS CONSTANTES ESP8266
const int ledVerde = D5; 
const int ledRojo = D6;    // pin del led rojo 
const int  sensor = D7;   //sensor de apertura


int i; 
const unsigned long BOT_MTBS = 250;

unsigned long bot_lasttime;
String estado = "", stadRojo= "", stadVerde= "";


void handleNewMessages(int numNewMessages){
  Serial.print("Manejar nuevo mensajes");
  Serial.println(numNewMessages);

  for (int i = 0; i < numNewMessages; i++){
    String text = bot.messages[i].text;

    String from_name = bot.messages[i].from_name;
    if(from_name == "")
    from_name = "Invitado"; 

    if (text == "/focoSalaOn"){   // encender led rojo 
      digitalWrite(ledRojo,HIGH);
      bot.sendMessage(CHAT_ID, "Luz de la sala encendida", "");
    }
    if (text == "/focoSalaOff"){   // ´pgar led rojo 
      digitalWrite(ledRojo, LOW);
      bot.sendMessage(CHAT_ID, "Luz de la sala apagada", "");
    }
    
    if (text == "/focoPatioOn"){
      digitalWrite(ledVerde,HIGH);    // encender led verde 
      bot.sendMessage(CHAT_ID, "Luz del patio encendida", "");
    }
    if (text == "/focoPatioOff"){
      digitalWrite(ledVerde, LOW);   // apagar led verde 
      bot.sendMessage(CHAT_ID, "Luz del patio apagada UwU", "");
    }
  

    if (text == "/apagarTodo"){  // apagar todo 
      digitalWrite(ledRojo, LOW);
      digitalWrite(ledVerde, LOW);
      bot.sendMessage(CHAT_ID, "Luces apagadas O.O", "");
    }

   
    
    if (text == "/report")   // reporte de estados
    {
      
      // comprobar el estado del led rojo
      if(digitalRead(ledRojo) == 1){  
        stadRojo = "Encendida";
      }
      if( digitalRead(ledRojo)  == 0){
        stadRojo  = "Apagada";
      }
      // comprobar el estado del led verde 
      if(digitalRead(ledVerde) == 1){    
        stadVerde = "Encendida";
      }
      if( digitalRead(ledVerde)  == 0){
        stadVerde = "Apagada";
      }
      
      //---------------------------------------
  
     
      String welcome = "Bienvenido a Internet de las cosas, " + from_name + ".\n";
      welcome += "Este es el reporte del dia .\n\n";
      welcome += "Luz de sala: ";
      welcome += stadRojo;
      welcome += "\n";
      welcome += "Luz de patio: ";
      welcome += stadVerde;
      bot.sendMessage(CHAT_ID, welcome, "Markdown");
    }


    // opciones disponibles 
  if( text == "help" || text == "Help"){
    String help = "Opciones disponibles \n";
    help += "/focoSalaOn";
    help += "\n";
    help += "/focoSalaOff";
    help += "\n";
    help += "/focoPatioOn";
    help += "\n";
    help += "/focoPatioOff";
    help += "\n";
    help += "/apagarTodo";
    help += "\n";
    help += "/report";
    help += "\n";
    bot.sendMessage(CHAT_ID, help, "Markdown");
  }
  }
}

void setup() {
  Serial.begin(9600);
  
  configTime(0, 0, "pool.ntp.org");      // obtenemos la Hora UTC via NTP
  client.setTrustAnchors(&cert); // Agregamos el certificado Raiz de api.telegram.org

  pinMode(2,OUTPUT);         // led del ESP8266 integrado
  pinMode(ledRojo,OUTPUT);   
  pinMode(ledVerde, OUTPUT);
  pinMode(sensor,INPUT);

  // conexion con la red WI-FI:
  Serial.print("Connecting Wifi: ");
  Serial.println(ssid);    // nombre de la red wifi

  WiFi.mode(WIFI_STA);       // modo estación 
  WiFi.begin(ssid, password);    // nombre de la red y clave 
  digitalWrite(2,HIGH);     // apaga el led  si no esta conectado 
  while (WiFi.status() != WL_CONNECTED) {     // comprueba el si ya esta conectado al wifi 
    Serial.print(".");
    delay(500);
  }

  Serial.println("");
  Serial.println("WiFi connected");
  Serial.print("IP address: ");
  Serial.println(WiFi.localIP());    // direccion IP
  digitalWrite(2,LOW);    // enciende el led si ya esta conectado 
  bot.sendMessage(CHAT_ID, "Bot iniciado!", "");
}

void loop() {
   int alarma = digitalRead(sensor);
    if (alarma == LOW) {
      bot.sendMessage(CHAT_ID, "Movimiento detectado, Revisar las camaras de seguridad!", "");
    }

 if (millis() - bot_lasttime > BOT_MTBS)
 {
   int numNewMessages = bot.getUpdates(bot.last_message_received + 1);
  
  while (numNewMessages){
    Serial.println("obtuvo respuesta");
    handleNewMessages(numNewMessages);
    numNewMessages = bot.getUpdates(bot.last_message_received +1);
  }
  bot_lasttime = millis();
 }
}
