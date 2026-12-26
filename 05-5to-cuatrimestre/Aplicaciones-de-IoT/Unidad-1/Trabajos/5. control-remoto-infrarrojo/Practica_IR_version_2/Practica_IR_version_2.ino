#include <IRremote.h>
#define LED 6 
#define IR 8  

int btn_value = 0;
int contadorLED = 0;
boolean parpadear = false;
unsigned long tiempoAnterior = 0; // Para controlar el parpadeo
bool estadoLED = false; // Estado del LED en parpadeo

IRrecv receiver(IR);

void setup() {
  Serial.begin(9600);
  receiver.enableIRIn();
  pinMode(LED, OUTPUT);
}

void loop() {
  if (receiver.decode()) {
    btn_value = receiver.decodedIRData.command;

    if (btn_value != 0) {
      Serial.println(btn_value);
    }

    switch (btn_value) {
      case 158: // OK
        analogWrite(LED, 255);
        contadorLED = 255;
        parpadear = false;
        break;

      case 168: // POWER
        analogWrite(LED, 0);
        parpadear = false;
        contadorLED = 0;
        break;

      case 156: // BAJAR
        if (contadorLED > 0) {
          contadorLED -= 51;
          analogWrite(LED, contadorLED);
        }
        break;

      case 140: // SUBIR
        if (contadorLED < 255) {
          contadorLED += 51;
          analogWrite(LED, contadorLED);
        }
        break;

      case 130: // FLIP
        parpadear = !parpadear; // Alternar estado de parpadeo
        tiempoAnterior = millis(); // Reiniciar el temporizador
        break;

      case 145: // MENU
        Serial.println("---------Menu--------");
        Serial.println("OK - Encender el led");
        Serial.println("POWER - Apagar el led");
        Serial.println("MAS - Subir brillo");
        Serial.println("MENOS - Bajar brillo");
        Serial.println("---------------------");
        break;
    }

    receiver.resume();
  }

  // Lógica de parpadeo SIN bloquear la ejecución
  if (parpadear) {
    if (millis() - tiempoAnterior >= 500) { // Cada 500 ms cambia el estado
      tiempoAnterior = millis();
      estadoLED = !estadoLED;
      analogWrite(LED, estadoLED ? 255 : 0);
    }
  }
}
