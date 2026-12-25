//PROGRAMA: EJEMPLO DEL CICLO FOR, WHILE, SWITCH
//AUTOR: ALEXANDRO JESUS CERON AVILES
//GRADO Y GRUPO: 4D
//FECHA: 13/11/2024

//DEFINIR PINES DE CONEXION Y VARIABLES
#define LED D1 // DEFINIMOS PIN DE CONEXION P/ EL LED
char valor; // DECLARAMOS LA VARIABLE SWITCH...CASE

void setup() {
  pinMode(LED, OUTPUT); //CONFIGURAMOS EL PIN 9 COMO SALIDA
  Serial.begin(9600); // INICIALIZAMOS EL MONITOR SERIE
}

void loop() {
  valor = Serial.read(); // LEER DATOS DESDE EL MONITOR SERIE

  switch(valor){
    case 'A':
      digitalWrite(LED, HIGH); // ENCENDEMOS EL LED CON LETRA A
      break;
    case 'B':
      digitalWrite(LED, LOW); // APAGAMOS EL LED CON LETRA B
      break;
    default:
      Serial.println("EN ESPERA DE RECIBIR VALORES");
      break;
  }
}
