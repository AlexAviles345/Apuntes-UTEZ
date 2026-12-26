// DISPOSITIVO ESCLAVO

#include <Wire.h>

void setup()
{
  Serial.begin(9600); //INICIAMOS MONITOR SERIAL
  Wire.begin(0x27); //INICIAMOS BUS I2C EN LA DIRECCION DEL ESCLAVO
  Wire.onRequest(peticion);
  Wire.onReceive(recepcion);
}

void loop()
{
  
}

void peticion()
{
  Wire.write('b'); // ESCLAVO ENVIA AL MAESTRO
}

void recepcion(int x) // RECIBIMOS DEL MAESTRO
{
  while(Wire.available()){
    char entrada = Wire.read();
    Serial.println(entrada);
  }
}
