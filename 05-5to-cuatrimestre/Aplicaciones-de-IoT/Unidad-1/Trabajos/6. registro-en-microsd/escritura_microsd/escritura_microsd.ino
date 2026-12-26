//PROGRAMA DE ESCRITURA DE UNA TARJETA MICRO SD

//INCLUIMOS BIBLIOTECAS
#include <SD.h> //BIBLLIOTECA QUE PERMITE EL CONTROL DE LA TARJETA 
#define chipSelect 10 // DEFINIMOS CONEXION DEL SELECTOR DE CHIP


void setup() {
  Serial.begin(9600); //INICIALIZAMOS EL PUERTO SERIAL
  Serial.println("INICIALIZANDO EL MODULO DE TARJETA MICRO-SD");
  if(!SD.begin(chipSelect)){
    Serial.println("ERROR INICIALIZANDO LA TARJETA");
    return;
  }
  Serial.println("EL MODULO DE TARJETA SE INICIO DE MANERA EXITOSA");
}

void loop() {
  File dataFile = SD.open("practica.txt", FILE_WRITE);

  if(dataFile){
    Serial.println("Escribiendo datos en la tarjeta micro SD");
    dataFile.println("DATOS DE PRUEBA");
    dataFile.println("HOLA MUNDO");
    dataFile.println("HOLA WORLD");
    dataFile.close(); // Se cierra y guarda los datos en el archivo
    Serial.println("DATOS GUARDADOS");
  }
  else{
    Serial.println("ERROR CREANDO O ENCONTRANDO EL ARCHIVO");
  }
  delay(5000);

  /*
  SD.remove("practica.txt");
  delay(5000);
  File dataFile2 = SD.open("practica.txt", FILE_READ);
  if(dataFile2){
    Serial.println("NO SE ENCONTRO EL ARCHIVO");
  }
  */

  // AQUI SE LEE EL ARCHIVO CREADO
  File dataFile2 = SD.open("practica.txt", FILE_READ);
  if(dataFile2){
    while(dataFile2.available()){
      Serial.write(dataFile2.read());
    }
    dataFile2.close();
  }
  else{
    Serial.print("ERROR ENCONTRANDO EL ARCHIVO");
  }
  delay(5000);
}
