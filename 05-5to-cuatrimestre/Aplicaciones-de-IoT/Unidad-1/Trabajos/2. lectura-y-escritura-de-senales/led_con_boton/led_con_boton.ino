//PROGRAMA: EJERCICIOS DE LECTURA Y ESCRITURA DIGITAL #2


#define led 8
#define pulsador 9

void setup() {
  pinMode(led, OUTPUT);
  pinMode(pulsador, INPUT_PULLUP);
  Serial.begin(9600);
}

void loop() {
  int estadoPulsador = digitalRead(pulsador);
  if (estadoPulsador == HIGH) {
    digitalWrite(led, LOW);
  } else {
    digitalWrite(led, HIGH);
  }
  Serial.print(estadoPulsador);

  delay(100);
}
