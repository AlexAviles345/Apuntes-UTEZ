// ENVIO DE DATOS ENTRE ARDUINOS MEDIANTE UART (COMUNICACION ASINCRONA)

#include <SoftwareSerial.h>
SoftwareSerial mySerial(D1,D2); // RX TX

#define LED1 D3 // DEFINIMOS EL PIN DE CONEXION DEL LED1
#define LED2 D4 // DEFINIMOS EL PIN DE CONEXION DEL LED1
#define LED3 D5 // DEFINIMOS EL PIN DE CONEXION DEL LED1

char valor; //ALMACENA LOS VALORES RECIBIDOS POR LA COMUNICACION SERIAL

void setup() {
  Serial.begin(9600); // INICIALIZAMOS EL MONITOR SERIE A 9600 BITS/SEG (A LA COMPU)
  mySerial.begin(115200); //ESTA ES LA VELOCIDAD DE TRANSMISION AL OTRO MICROCONTROLADOR

  pinMode(LED1, OUTPUT);
  pinMode(LED2, OUTPUT);
  pinMode(LED3, OUTPUT);
}

void loop() {
  
  //LECTURA SERIAL
  valor = mySerial.read(); // COMANDO PARA LEER LO QUE MANDA EL OTRO MICROCONTROLADOR

  if(valor == '1'){
    digitalWrite(LED1, HIGH);
    
  }
  else if(valor == '2'){
    digitalWrite(LED2, HIGH);
  }
  else if(valor == '3'){
    digitalWrite(LED3, HIGH);
  }
  else if(valor == '7'){
    digitalWrite(LED1, LOW);
    digitalWrite(LED2, LOW);
    digitalWrite(LED3, LOW);
  }

  Serial.println(valor);


  //ESCRITURA
  mySerial.write('4'); // COMANDO PARA MANDAR DATOS AL OTRO MICROCONTROLADOR
  delay(2000);
  mySerial.write('5');
  delay(2000);
  mySerial.write('6');
  delay(2000);
  mySerial.write('0');
  delay(2000);

  /*
  if( mySerial.read() != null ){
     valor = mySerial.read(); // COMANDO PARA LEER LO QUE MANDA EL OTRO MICROCONTROLADOR

    if(valor == '1'){
      digitalWrite(LED1, HIGH);
    }
    else if(valor == '2'){
      digitalWrite(LED2, HIGH);
    }
    else if(valor == '3'){
      digitalWrite(LED3, HIGH);

      millis(2000);
      // Apago todos mis leds
      digitalWrite(LED1, LOW);
      digitalWrite(LED2, LOW);
      digitalWrite(LED3, LOW);
    }

    mySerial.write(4); // COMANDO PARA MANDAR DATOS AL OTRO MICROCONTROLADOR
    millis(2000);
    mySerial.write(5);
    millis(2000);
    mySerial.write(6);
    millis(2000);
    
  }

  if(){
      
  }
  */
}
