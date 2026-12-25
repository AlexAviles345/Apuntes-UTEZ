// PROGRAMA: LECTURA DIGITAL DE UN BOTON CON LED
// AUTOR: ALEXANDRO JESUS CERON AVILES
// GRADO Y GRUPO: 4D
// FECHA: 06/11/2024

// DECLARACION DE VARIABLES O INCLUSION DE BIBLIOTECAS
#define BOTON D5 // DEFINIMOS DONDE CONECTAMOS EL LED EN EL MICROCONTROLADOR
#define LED D6
int estado;

void setup() {
  // put your setup code here, to run once:
  pinMode(BOTON, INPUT_PULLUP); // CONFIGURAMOS EL PIN COMO SALIDA
  pinMode(LED, OUTPUT);
  Serial.begin(9600); // INICIAMOS EL MONITOR SERIAL DE ARDUINO

}

void loop() {
  estado = digitalRead(BOTON);
  if(estado == HIGH){
    Serial.println("ACTIVADO");
    Serial.println(estado);
    digitalWrite(LED, LOW);
  }
  else{
    Serial.println("DESACTIVADO");
    Serial.println(estado);
    digitalWrite(LED, HIGH);
  }
}
