// PROGRAMA: ENCENDIDO DE UN LED
// AUTOR: ALEXANDRO JESUS CERON AVILES
// GRADO Y GRUPO: 4D
// FECHA: 06/11/2024

// DECLARACION DE VARIABLES O INCLUSION DE BIBLIOTECAS
#define LED D5 // DEFINIMOS DONDE CONECTAMOS EL LED EN EL MICROCONTROLADOR


void setup() {
  // put your setup code here, to run once:
  pinMode(LED, OUTPUT); // CONFIGURAMOS EL PIN COMO SALIDA

}

void loop() {
  // put your main code here, to run repeatedly:
  digitalWrite(LED, HIGH); // ESCRIBIMOS UNA SEÑAL ALTA EN EL LED
  delay(1000);
  digitalWrite(LED, LOW); // ESCRIBIMOS UNA SEÑAL BAJA
  delay(1000);
}
