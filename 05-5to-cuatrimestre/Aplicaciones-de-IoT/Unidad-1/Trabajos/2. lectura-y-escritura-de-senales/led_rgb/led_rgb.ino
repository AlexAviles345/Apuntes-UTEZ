// DECLARACION DE PINES DE LEDS
#define ROJO 9
#define VERDE 10
#define AZUL 11

// DECLARACION DE PINES DE POTENCIOMETRO
#define potRojo A0
#define potVerde A1
#define potAzul A2

// DECLARACION DE VARIABLES PARA VALORES DE POTENCIOMETROS
int valPot1;
int valPot2;
int valPot3; 

// DECLARACION DE VARIABLES PARA INTENSIDADES PARA LEDS
int valRojo;
int valVerde;
int valAzul;

void setup() {
  pinMode(ROJO, OUTPUT);
  pinMode(VERDE, OUTPUT);
  pinMode(AZUL, OUTPUT);
  Serial.begin(115200);
}

void loop() {
  valPot1 = analogRead(potRojo);
  valPot2 = analogRead(potVerde);
  valPot3 = analogRead(potAzul);

  valRojo = map(valPot1, 0, 1023, 0, 255);
  valVerde = map(valPot2, 0, 1023, 0, 255);
  valAzul = map(valPot3, 0, 1023, 0, 255);

  analogWrite(ROJO, valRojo);
  analogWrite(VERDE, valVerde);
  analogWrite(AZUL, valAzul);

  Serial.println(valRojo);
  Serial.println(valVerde);
  Serial.println(valAzul);
}
