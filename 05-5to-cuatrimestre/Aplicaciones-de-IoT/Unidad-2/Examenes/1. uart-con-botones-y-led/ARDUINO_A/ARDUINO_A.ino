//ARDUINO A
#include <SoftwareSerial.h>
SoftwareSerial MySerial(8,9); // Se define RX y TX en otros pines

#define BOTON 6  
#define LED 5

void setup()
{
  Serial.begin(9600); // Se inicializa el la comunicacion con monitor serial
  MySerial.begin(9600); // Se inicializa la comunicacion por UART
  pinMode(LED, OUTPUT); // Se define el led como OUTPUT
  pinMode(BOTON, INPUT_PULLUP); // Se define el boton como INPUT_PULLUP
}

void loop()
{
  int valor = digitalRead(BOTON); // Se lee el valor del pin del boton
 
  if(valor == 0){ // Si se presionó el boton, manda 'a' al arduino 2
      MySerial.write('a');
  }
 
  char opcion = MySerial.read(); // Se lee el valor que llega por uart
  Serial.println(opcion); // Se imprime para visualizarlo
 
  if(opcion == 'b'){
    // Si le llego una 'b' enciende el led por dos segundos y despues lo apaga
      digitalWrite(LED, HIGH);
    delay(2000);
    digitalWrite(LED, LOW);
  }
 
  delay(100); // delay para que no se traben los datos
}
