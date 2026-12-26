// PROGRAMA: COMUNICACION SERIAL ASINCRONA DE PC A MICROCONTROLADOR

#define LED1 D2 // DEFINIMOS EL PIN DE CONEXION DEL LED1
#define LED2 D3 // DEFINIMOS EL PIN DE CONEXION DEL LED2
#define LED3 D4 // DEFINIMOS EL PIN DE CONEXION DEL LED3

char entrada; // VARIABLE PARA ALMACENAR EL CARACTER DE ENTRADA

void setup() {
  Serial.begin(9600); // Inicializamos la comunicacion serial a 9600 bits/seg
  pinMode(LED1, OUTPUT); // CONFIGURAMOS EL PIN COMO SALIDA
  pinMode(LED2, OUTPUT); // CONFIGURAMOS EL PIN COMO SALIDA
  pinMode(LED3, OUTPUT); // CONFIGURAMOS EL PIN COMO SALIDA
}

void loop() {
  if(Serial.available()){ //VERIFICAMOS SI HAY DATOS DISPONIBLES
    entrada = Serial.read(); // ASIGNAMOS EL VALOR DE ENTRADA A LA VARIABLE
    Serial.println(entrada);
    if(entrada == 'a'){
      digitalWrite(LED1, HIGH);
    }
    else if(entrada == 'b'){
      digitalWrite(LED2, HIGH);
    }
    else if(entrada == 'c'){
      digitalWrite(LED3, HIGH);
    }
    else if(entrada == 'd'){
      digitalWrite(LED1, LOW);
      digitalWrite(LED2, LOW);
      digitalWrite(LED3, LOW);
    }
  }

}
