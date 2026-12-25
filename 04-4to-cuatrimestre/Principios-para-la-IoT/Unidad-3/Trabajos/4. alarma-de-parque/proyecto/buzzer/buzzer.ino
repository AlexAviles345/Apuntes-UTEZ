// PROGRAMA: BUZZER
// AUTOR: ALEXANDRO JESUS CERON AVILES
// GRADO Y GRUPO: 4D
// FECHA: 15/11/2024

// DEFINIMOS PINES Y DECLARAMOS VARIABLES
#define buzzerA D1 //PIN PARA BUZZER ACTIVO
#define buzzerP D6 //PIN PARA BUZZER PASIVO

void setup() {
  pinMode(buzzerA, OUTPUT); //PIN COMO SALIDA
  pinMode(buzzerP, OUTPUT); //PIN COMO SALIDA

}

void loop() {
  digitalWrite(buzzerA, HIGH); //ENCENDIMOS EL BUZZER
  delay(1000); //1 SEG ENCENDIDO
  digitalWrite(buzzerA, LOW); //APAGAMOS EL BUZZER
  delay(1000); //1 SEG APAGADO

  /*
  analogWrite(buzzerP,16);
  delay(200);
  analogWrite(buzzerP,0);
  delay(200);
  */

}
