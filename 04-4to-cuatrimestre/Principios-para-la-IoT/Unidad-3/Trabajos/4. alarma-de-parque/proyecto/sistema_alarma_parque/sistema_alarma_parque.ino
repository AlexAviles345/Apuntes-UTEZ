// PROGRAMA: SISTEMA DE ALARMA DE PARQUE
// AUTOR: ALEXANDRO JESUS CERON AVILES
// GRADO Y GRUPO: 4D
// FECHA: 15/11/2024

// VARIABLES LEDS Y BUZZER
#define LEDVERDE D2
#define LEDAMARILLO D3
#define LEDROJO D4
#define BUZZER D1

// VARIABLES SENSOR ULTRASONICO
#define TRIG D6 // PIN TRIG
#define ECHO D5 // PIN ECHO

boolean amarilloOff = false;

void setup() {
  // LEDS
  pinMode(LEDVERDE, OUTPUT);
  pinMode(LEDAMARILLO, OUTPUT);
  pinMode(LEDROJO, OUTPUT);

  //BUZEER
  pinMode(BUZZER, OUTPUT); //PIN COMO SALIDA

  //SENSOR ULTRASONICO
  pinMode(TRIG, OUTPUT); //CONFIG PIN COMO SALIDA
  pinMode(ECHO, INPUT); //CONFIG PIN COMO ENTRADA

  Serial.begin(9600); // INICIALIZAMOS EL MONITOR SERIAL
}

void loop() {
   digitalWrite(TRIG, LOW); //APAGAMOS EL TRIG
   delayMicroseconds(5); //MANTENEMOS APAGADO DURANTE 5 MICROSEG

   digitalWrite(TRIG, HIGH); //EMPEZAMOS A ENVIAR LA SEÑAL
   delayMicroseconds(10); //ENVIAMOS LA SEÑAL DURANTE 10 MICROSEG
   digitalWrite(TRIG, LOW); //DEJAMOS DE ENVIAR LA SEÑAL

   tiempo = pulseIn(ECHO, HIGH); //ALMACENAR EL TIEMPO EN MICROSEG QUE DURO LA SEÑAL EN IR Y VENIR

   distancia = tiempo * 0.0340 / 2; //APLICAMOS LA FORMULA PARA OBTENER LA DISTANCIA EN CM

   // DISTANCIA DE 1M O MAYOR
   if(distancia >= 100){
    //APAGAR LOS DEMAS LEDS
    digitalWrite(LEDAMARILLO, LOW);
    digitalWrite(LEDROJO, LOW);

    digitalWrite(LEDVERDE, HIGH); // ENCENDEMOS EL LED
    delay(500); // RETARDO DE 1/2 SEG
   }

   // DISTANCIA MENOR DE 1M Y MMAYOR DE 15 CM
   else if(distancia < 100 && distancia >= 15){
    //APAGAR LOS DEMAS LEDS
    digitalWrite(LEDAVERDE, LOW);
    digitalWrite(LEDROJO, LOW);

    digitalWrite(LEDAMARILLO, HIGH); // ENCENDEMOS EL LED
    delay(500); // RETARDO DE 1/2 SEG

    // BUZZER
    digitalWrite(BUZZER, HIGH); //ENCENDIMOS EL BUZZER
    delay(1000); //1 SEG ENCENDIDO
    digitalWrite(BUZZER, LOW); //APAGAMOS EL BUZZER
    delay(1000); //1 SEG APAGADO
   }

   // DISTANCIA MENOR A 15
   else if(distancia < 15){
    //APAGAR LOS DEMAS LEDS
    digitalWrite(LEDAVERDE, LOW);
    digitalWrite(LEDAMARILLO, LOW);

    digitalWrite(LEDAROJO, HIGH); // ENCENDEMOS EL LED
    delay(500); // RETARDO DE 1/2 SEG

    // BUZZER
    digitalWrite(BUZZER, HIGH); //ENCENDIMOS EL BUZZER
    delay(1000); //1 SEG ENCENDIDO
    digitalWrite(BUZZER, LOW); //APAGAMOS EL BUZZER
    delay(1000); //1 SEG APAGADO
   }

}
