//PROGRAMA: EJERCICIOS DE LECTURA Y ESCRITURA DIGITAL #1


void setup() {
  Serial.begin(9600);
  pinMode(2, INPUT_PULLUP);

}

void loop() {

  int sensorVal = digitalRead(2);
  Serial.println(sensorVal);

  if (sensorVal == LOW) {
      Serial.println("ACTIVO");

  } else {
      Serial.println("INACTIVO");
  }
}
