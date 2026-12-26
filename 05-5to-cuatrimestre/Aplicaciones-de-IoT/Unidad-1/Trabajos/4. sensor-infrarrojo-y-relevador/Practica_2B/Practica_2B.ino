// PROGRAMA: Practica 2B  --  Relevador


#define RELEVADOR D5

boolean encendido;

void setup() {
  pinMode(RELEVADOR, OUTPUT);
}

void loop() {
  digitalWrite(RELEVADOR, LOW);
  delay(1000);
  digitalWrite(RELEVADOR, HIGH);
  delay(1000);
}
