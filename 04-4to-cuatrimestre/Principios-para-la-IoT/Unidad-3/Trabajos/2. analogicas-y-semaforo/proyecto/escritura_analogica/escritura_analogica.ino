
// PROGRAMA: ESCRITURA "ANALOGICA"
// AUTOR: ALEXANDRO JESUS CERON AVILES
// GRADO Y GRUPO: 4D
// FECHA: 08/11/2024

// DECLARACION DE VARIABLES E INCLUSION DE BIBLIOTECAS
#define LED D5 //PIN PARA EL LED
#define BOTON D6 //PIN PARA EL BOTON
boolean estado; //VARIABLE PARA ALMACENAR ESTADO

void setup() {
  Serial.begin(9600); //INICIALIZAMOS EL MONITOR SERIE
  pinMode(BOTON, INPUT_PULLUP); //CONFIGURAMOS PIN COMO ENTRADA
  pinMode(LED, OUTPUT); //CONFIGURAMOS LED COMO SALIDA
}

void loop() {
  estado = digitalRead(BOTON);

  if(estado == true){
    digitalWrite(LED, LOW);
  }
  else{
    //digitalWrite(LED, HIGH);
    analogWrite(LED, 0); // LED APAGADO
  delay(2000); // 2 SEG APAGADO
  analogWrite(LED, 127); // MITAD DE BRILLO
  delay(2000); // 2 SEG A MITAD DE BRILLO
  analogWrite(LED, 255); // LED TOTALMENTE ENCENDIDO
  delay(2000); // 2 SEG ENCENDIDO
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
