// PROGRAMA: Practica 2A  -- Infrarojo


#define LED D2
#define INFRAROJO D1

boolean valor;

void setup() {
  Serial.begin(9600);
  pinMode(LED, OUTPUT);
  pinMode(INFRAROJO, INPUT);
}

void loop() {
  
  valor = digitalRead(INFRAROJO);

  // false es que hay un objeto detectado por el sensor
  if(valor == false){
    digitalWrite(LED, HIGH);
    Serial.println("Objeto detectado");
  }
  else{
    digitalWrite(LED, LOW);
    Serial.println("Sin detectar");
  }
}
