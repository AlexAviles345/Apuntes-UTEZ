#define LED 6
#define BOTON 8
#define POT A0

int valor; //VARIABLE PARA ALMACENAR EL VAOR DEL BOTON
int valorPot; // Variable para almacenar el valor del POT

void setup() {
  pinMode(LED, OUTPUT);
  pinMode(BOTON, INPUT_PULLUP);
  //pinMode(POT, INPUT);
  Serial.begin(9600);
}

void loop() {
  valorPot = analogRead(POT);
  int intensidad = valorPot / 4;  // map(valorPot, 0, 1023, 0, 255);
  analogWrite(LED, intensidad);
  Serial.println(intensidad);
}
