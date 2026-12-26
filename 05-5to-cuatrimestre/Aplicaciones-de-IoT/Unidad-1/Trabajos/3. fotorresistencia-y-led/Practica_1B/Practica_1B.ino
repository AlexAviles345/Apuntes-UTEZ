// PROGRAMA: Practica 1b


#define RESISTENCIA A0
#define LED D2

int valorMaximo = 1024;
int valor;
int porcentajeLed;
int porcentajeResistencia;

void setup() {
  Serial.begin(9600);
  pinMode(RESISTENCIA, INPUT);
  pinMode(LED, OUTPUT);
}

void loop() {
  valor = analogRead(RESISTENCIA);

  // Calcular porcentaje
  porcentajeResistencia = (valor * 100) / valorMaximo;
  porcentajeLed = 100 - porcentajeResistencia;

  Serial.println(porcentajeResistencia);
  Serial.println(porcentajeLed);
  Serial.println();

  int valor = (porcentajeLed * 100) / 255;
  analogWrite(LED, valor);

}
