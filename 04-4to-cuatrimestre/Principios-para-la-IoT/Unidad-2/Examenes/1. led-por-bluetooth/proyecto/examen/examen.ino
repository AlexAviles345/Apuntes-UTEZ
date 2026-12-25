//Programa: APP DE SISTEMA DE CONTROL
//Autor: equipo de 2
//Grado: 4 Grupo: D
//Fecha: 25-10-24

#include <SoftwareSerial.h> // esta bilioteca permite usar RX Y TX en otros pines
SoftwareSerial mybluetooth (D1, D2); // RX Y TX

// DECLARACION DE VARIABLES
int LEDROJO = D5;
int LEDAMARILLO = D6;
int LEDAZUL = D7;

// DECLARACION DE VARIABLE PARA CONTENER LOS DATOS RECIBIDOS POR BLUETOOTH
char val;


void setup() {
  // Inicializar objeto con begin (velocidad de transmision)
  mybluetooth.begin(9600); // SE ESTABLECE LA VELOCIDAD DE TRANSMISION DE BITS

  // ESTABLECEMOS LA CONFIGURACION DE LOS PINES PARA LOS LEDS
  pinMode(LEDROJO, OUTPUT); // Establece si el pin es de entrada o salida (PIN, ESTADO)
  pinMode(LEDAMARILLO, OUTPUT);
  pinMode(LEDAZUL, OUTPUT);

}

void loop() {
  if(mybluetooth.available()) // VERIFICAMOS SI HAY DATOS DISPONIBLES
  val = mybluetooth.read(); // LEEMOS LOS DATOS DISPONIBLES

  // CONDICIONAMOS LOS VALORES PARA ENCENDER Y APAGAR LEDS
  if(val == 'A')
  {
    digitalWrite(LEDROJO, HIGH);
  }

  if(val == 'B')
  {
    digitalWrite(LEDROJO, LOW);
  }

  if(val == 'C')
  {
    digitalWrite(LEDAMARILLO, HIGH);
  }

  if(val == 'D')
  {
    digitalWrite(LEDAMARILLO, LOW);
  }

  if(val == 'E')
  {
    digitalWrite(LEDAZUL, HIGH);
  }

  if(val == 'F')
  {
    digitalWrite(LEDAZUL, LOW);
  }

}
