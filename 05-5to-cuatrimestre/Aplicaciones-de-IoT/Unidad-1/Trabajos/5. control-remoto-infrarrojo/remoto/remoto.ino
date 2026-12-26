//PROGRAMA: CONTROL DE LED MEDIANTE MANDO REMOTO IR (INFRAROJO)

#include <IRremote.h>
#define LED 6 //DEFINIMOS PIN DE CONEXION DEL LED 
#define IR 8 //DEFINIMOS PIN DE CONEXION DEL SENSOR IR RECEPTOR 

int btn_value = 0; //CREAMOS VARIABLE PARA ALMACENAR EL VALOR DEL CODIGO DEL BOTON 

IRrecv receiver(IR); //CREAMOS OBJETO DE LA BIBLIOTECA IRremote


void setup() {
  Serial.begin(9600): //INICIALIZAMOS EL MONITO SERIAL 
  receiver.enableIRIn(); //INICIALIZAMOS EL OBJETO CREASO
  pinMode(LED, OUTPUT);
}

void loop() {
  if(receiver.decode()){
    btn_value=receiver.decodedIRData.command;//Asignamos a la variable el valor del codigo del boton 
    Serial.println(btn_value);
    if(btn_value == 158 || btn_value == 104){
      analogWrite(LED, 255);
    }
    else if(btn_value==168){
        analogWrite(LED, 0);
    }
    receiver.resume();
  }
  

}
