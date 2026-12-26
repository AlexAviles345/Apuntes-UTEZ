/*
Escritura  y lectura de una tarjeta micro sd
*/

//incluir bibliotecas
#include <SD.h> //permite el control de la tarjeta
#define chipSelect 10 // pin de conexion de selector de chip
#define potenciometro A0 //pin de potenciometro
int count=0;


void setup() {
  Serial.begin(9600); //inicializar puerto serial
  pinMode(potenciometro, INPUT);
  Serial.println("INICIALIZANDO MODULO DE TARJETA MICRO-SD");
  if(!SD.begin(chipSelect)){
    Serial.println("ERROR INICIALIZANDO LA TARJETA");
    return;
  }
  Serial.println("EL MODULO DE TARJETA SE INICIO DE MANERA EXITOSA");
}

void loop() {

File dataFile = SD.open("practica.txt",FILE_WRITE);
 int lecturapoten = analogRead(potenciometro);
  if(dataFile){
    if(count < 10){
      Serial.println("Escribiendo datos en la tarjeta SD...");
      dataFile.println(lecturapoten);
      dataFile.close();
      Serial.println("Datos guardados");
      count= count+1;
      Serial.println(count);
    }
   
  }else{
    Serial.println("ERROR CREANDO O ENCONTRANDO EL ARCHIVO");
  }
  delay(3000);

  File dataFile2 = SD.open("practica.txt", FILE_READ);

  if(dataFile2){
    Serial.println("Datos:");
    while(dataFile2.available()){
       Serial.write(dataFile2.read());
    }
   dataFile2.close();
  }else{
      Serial.println("ERROR CREANDO O ENCONTRANDO EL ARCHIVO");
  }
}
