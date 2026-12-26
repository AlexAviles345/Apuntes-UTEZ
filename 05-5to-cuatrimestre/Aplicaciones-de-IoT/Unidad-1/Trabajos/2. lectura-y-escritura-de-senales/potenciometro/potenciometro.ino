//PROGRAMA: EJERCICIOS DE LECTURA Y ESCRITURA ANALOGICA #3


void setup() {
  Serial.begin(9600);
}

void loop() {
  int value = analogRead(A0);
  Serial.println(value);
}
