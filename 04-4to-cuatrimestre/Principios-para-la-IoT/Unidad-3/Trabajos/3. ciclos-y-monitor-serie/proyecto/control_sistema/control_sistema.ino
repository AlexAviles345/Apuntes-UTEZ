//PROGRAMA: CONTROL DESDE MONITOR SERIE
//AUTOR: ALEXANDRO JESUS CERON AVILES
//GRADO Y GRUPO: 4D
//FECHA: 13/11/2024

//DEFINIR PINES DE CONEXION Y VARIABLES
#define LED1 D1 // DEFINIMOS PIN DE CONEXION P/ EL LED
#define LED2 D2
#define LED3 D3

char valor; // DECLARAMOS LA VARIABLE SWITCH...CASE
int x=0; // VARIABLE PARA EL CICLO

void setup() {
  pinMode(LED1, OUTPUT); //CONFIGURAMOS EL PIN D1 COMO SALIDA
  pinMode(LED2, OUTPUT); //CONFIGURAMOS EL PIN D2 COMO SALIDA
  pinMode(LED3, OUTPUT); //CONFIGURAMOS EL PIN D3 COMO SALIDA

  Serial.begin(9600); // INICIALIZAMOS EL MONITOR SERIE
}

void loop() {
  valor = Serial.read(); // LEER DATOS DESDE EL MONITOR SERIE

  switch(valor){
    case 'x':
    case 'X':
      digitalWrite(LED1, HIGH); // ENCENDEMOS EL LED1 CON LETRA X
      digitalWrite(LED2, LOW); // APAGAMOS EL LED2 CON LETRA Z
      digitalWrite(LED3, LOW);
      break;
    case 'y':
    case 'Y':
      digitalWrite(LED2, HIGH); // ENCENDEMOS EL LED2 CON LETRA Y
      digitalWrite(LED1, LOW); // APAGAMOS EL LED1 CON LETRA Y
       digitalWrite(LED3, LOW);
      break;
    case 'z':
    case 'Z':
      digitalWrite(LED3, HIGH); // ENCENDEMOS EL LED3 CON LETRA Z
      digitalWrite(LED1, LOW); // APAGAMOS EL LED1 CON LETRA Z
      digitalWrite(LED2, LOW); // APAGAMOS EL LED2 CON LETRA Z
      break;
    case 't':
    case 'T':
      digitalWrite(LED1, LOW); // APAGAMOS TODOS LOS LEDS
      digitalWrite(LED2, LOW);
      digitalWrite(LED3, LOW);

      for(x;x<10;x++){
        digitalWrite(LED1, HIGH); // PRENDEMOS LED1
        digitalWrite(LED2, HIGH); // PRENDEMOS LED2
        digitalWrite(LED3, HIGH); // PRENDEMOS LED3
        delay(500); // RETARDO DE 1/2 SEG
        digitalWrite(LED1, LOW); // APAGAMOS LED1
        digitalWrite(LED2, LOW); // APAGAMOS LED2
        digitalWrite(LED3, LOW); // APAGAMOS LED3
        delay(500); // RETARDO DE 1/2 SEG
      }
      x=0;
      break;
    default:
      Serial.println("EN ESPERA DE RECIBIR VALORES");
      break;
  }
}
