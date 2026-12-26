// PROGRAMA: Practica 1A


#define RESISTENCIA A0
#define LED D1

int valorMaximo = 1024;
int valor;
int porcentaje;

void setup() {
  Serial.begin(9600);
  pinMode(RESISTENCIA, INPUT);
  pinMode(LED, OUTPUT);
}

void loop() {
  valor = analogRead(RESISTENCIA);
  // Serial.print("Valor: " + valor);

  // Calcular porcentaje
  porcentaje = (valor * 100) / valorMaximo;
  Serial.println("   Porcentaje: " + porcentaje);

  if(porcentaje < 30){
    digitalWrite(LED, HIGH);
  }
  else{
    digitalWrite(LED, LOW);
  }
}
