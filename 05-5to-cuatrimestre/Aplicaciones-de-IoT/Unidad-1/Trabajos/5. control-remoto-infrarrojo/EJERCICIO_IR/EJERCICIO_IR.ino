#include <IRremote.h>
#define LED 6 //DEFINIMOS PIN DE CONEXION DEL LED 
#define IR 8 //DEFINIMOS PIN DE CONEXION DEL SENSOR IR RECEPTOR 

int btn_value = 0; //CREAMOS VARIABLE PARA ALMACENAR EL VALOR DEL CODIGO DEL BOTON 
int contadorLED = 0; 
boolean parpadear=false;

IRrecv receiver(IR); //CREAMOS OBJETO DE LA BIBLIOTECA IRremote

void setup() {
  Serial.begin(9600); //INICIALIZAMOS EL MONITO SERIAL 
  receiver.enableIRIn(); //INICIALIZAMOS EL OBJETO CREASO
  pinMode(LED, OUTPUT);
}

void loop() {
  if(receiver.decode()){
      btn_value=receiver.decodedIRData.command;//Asignamos a la variable el valor del codigo del boton 
      //Codigos del control
      if(btn_value == 158){ // OK
        analogWrite(LED, 255);
        contadorLED = 255;
      }
      else if(btn_value==168){ //POWER
        analogWrite(LED,0);
        contadorLED = 0;
        parpadear = false;
        }
        else if(btn_value==156 && parpadear == false){//bajar
          if(contadorLED > 0){
            contadorLED = contadorLED - 51;
            analogWrite(LED,contadorLED);
          }
        }
        else if(btn_value==140 && parpadear == false){//subir
          if(contadorLED < 255){
            contadorLED = contadorLED + 51;
            analogWrite(LED,contadorLED);
          }
        }
        else if(btn_value == 130 && parpadear == false){//Flip
          parpadear = true;
        }
        else if(btn_value == 145){ //MENU
          Serial.println("---------Menu--------");
          Serial.println("OK - Encender el led");
          Serial.println("POWER - Apagar el led");
          Serial.println("MAS - Subir brillo");
          Serial.println("MENOS - Bajar brillo");
          Serial.println("---------------------");
          }
        }

        // Bucle para hacer parpadear el foco
        if(parpadear == true){
          analogWrite(LED,255);
          delay(500);
          analogWrite(LED,0);
          delay(500);
        }
      receiver.resume(); //Permite cerrar la funcion del control
}
