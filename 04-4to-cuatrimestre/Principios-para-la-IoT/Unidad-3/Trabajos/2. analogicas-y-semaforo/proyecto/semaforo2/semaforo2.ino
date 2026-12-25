
// PROGRAMA: SEMAFORO
// AUTOR: ALEXANDRO JESUS CERON AVILES
// GRADO Y GRUPO: 4D
// FECHA: 08/11/2024

// DECLARACION DE VARIABLES E INCLUSION DE BIBLIOTECAS
#define LEDROJO D1 //PIN PARA EL LED
#define LEDAMARILLO D2 //PIN PARA EL LED
#define LEDVERDE D3 //PIN PARA EL LED
#define BOTON D6 //PIN PARA EL BOTON
boolean estado; //VARIABLE PARA ALMACENAR ESTADO

void setup() {
  Serial.begin(9600); //INICIALIZAMOS EL MONITOR SERIE
  pinMode(BOTON, INPUT_PULLUP); //CONFIGURAMOS PIN COMO ENTRADA
  pinMode(LEDROJO, OUTPUT); //CONFIGURAMOS LED COMO SALIDA
  pinMode(LEDAMARILLO, OUTPUT); //CONFIGURAMOS LED COMO SALIDA
  pinMode(LEDVERDE, OUTPUT); //CONFIGURAMOS LED COMO SALIDA
}

void loop() {
  estado = digitalRead(BOTON);

  if(estado == true){
    digitalWrite(LEDROJO, LOW);
    digitalWrite(LEDAMARILLO, LOW);
    digitalWrite(LEDVERDE, LOW);
  }
  else{
    estado = digitalRead(BOTON);
    if(estado == false){
    digitalWrite(LEDVERDE, HIGH);
    delay(5000);
    } else {
      digitalWrite(LEDROJO, LOW);
    digitalWrite(LEDAMARILLO, LOW);
    digitalWrite(LEDVERDE, LOW);
      }
      estado = digitalRead(BOTON);
    if(estado == false){
    digitalWrite(LEDVERDE, LOW);
    delay(500);
    }  else {
      digitalWrite(LEDROJO, LOW);
    digitalWrite(LEDAMARILLO, LOW);
    digitalWrite(LEDVERDE, LOW);
      }
      estado = digitalRead(BOTON);
    if(estado == false){
    digitalWrite(LEDVERDE, HIGH);
    delay(500);
    }
     else {
      digitalWrite(LEDROJO, LOW);
    digitalWrite(LEDAMARILLO, LOW);
    digitalWrite(LEDVERDE, LOW);
      }
      estado = digitalRead(BOTON);
    if(estado == false){
    digitalWrite(LEDVERDE, LOW);
    delay(500);
    }  else {
      digitalWrite(LEDROJO, LOW);
    digitalWrite(LEDAMARILLO, LOW);
    digitalWrite(LEDVERDE, LOW);
      }
      estado = digitalRead(BOTON);
    if(estado == false){
    digitalWrite(LEDVERDE, HIGH);
    delay(500);
    }  else {
      digitalWrite(LEDROJO, LOW);
    digitalWrite(LEDAMARILLO, LOW);
    digitalWrite(LEDVERDE, LOW);
      }
      estado = digitalRead(BOTON);
    if(estado == false){
    digitalWrite(LEDVERDE, LOW);
    delay(500);
    }  else {
      digitalWrite(LEDROJO, LOW);
    digitalWrite(LEDAMARILLO, LOW);
    digitalWrite(LEDVERDE, LOW);
      }
      estado = digitalRead(BOTON);
    if(estado == false){
    digitalWrite(LEDVERDE, HIGH);
    delay(500);
    }  else {
      digitalWrite(LEDROJO, LOW);
    digitalWrite(LEDAMARILLO, LOW);
    digitalWrite(LEDVERDE, LOW);
      }
      estado = digitalRead(BOTON);
    if(estado == false){
    digitalWrite(LEDVERDE, LOW);
    delay(500);
    }  else {
      digitalWrite(LEDROJO, LOW);
    digitalWrite(LEDAMARILLO, LOW);
    digitalWrite(LEDVERDE, LOW);
      }

    if(estado == false){
    digitalWrite(LEDAMARILLO, HIGH);
    delay(2000);
    }  else {
      digitalWrite(LEDROJO, LOW);
    digitalWrite(LEDAMARILLO, LOW);
    digitalWrite(LEDVERDE, LOW);
      }
      estado = digitalRead(BOTON);
    if(estado == false){
    digitalWrite(LEDAMARILLO, LOW);
    delay(1000);
    }  else {
      digitalWrite(LEDROJO, LOW);
    digitalWrite(LEDAMARILLO, LOW);
    digitalWrite(LEDVERDE, LOW);
      }
      estado = digitalRead(BOTON);
    if(estado == false){
    digitalWrite(LEDROJO, HIGH);
    delay(5000);
    }  else {
      digitalWrite(LEDROJO, LOW);
    digitalWrite(LEDAMARILLO, LOW);
    digitalWrite(LEDVERDE, LOW);
      }
      estado = digitalRead(BOTON);
    if(estado == false){
    digitalWrite(LEDROJO, LOW);
    delay(1000);
    }  else {
      digitalWrite(LEDROJO, LOW);
    digitalWrite(LEDAMARILLO, LOW);
    digitalWrite(LEDVERDE, LOW);
      }
  }
  /*
  analogWrite(LED, 0); // LED APAGADO
  delay(2000); // 2 SEG APAGADO
  analogWrite(LED, 127); // MITAD DE BRILLO
  delay(2000); // 2 SEG A MITAD DE BRILLO
  analogWrite(LED, 255); // LED TOTALMENTE ENCENDIDO
  delay(2000); // 2 SEG ENCENDIDO
  */
}
