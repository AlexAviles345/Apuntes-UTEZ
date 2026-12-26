// EJEMPLO DE COMUNICACION SERIAL SINCRONA (I2C)

// DSIPOSITIVO MAESCRO
#include <Wire.h> // BIBLIOTECA QUE PERMITE LA COMUNICACION MEDIANTE I2C

// ENVIO DE DATOS ENTRE ARDUINOS MEDIANTE UART (COMUNICACION ASINCRONA)

void setup()
{
  Serial.begin(9600); //INICIAMOS COMUNICACION SERIAL AL MONITOR
  Wire.begin(); //INICIAMOS COMUNICACION I2C
}

void loop()
{
  // PARA MANDAR AL ESCLAVO
  Wire.beginTransmission(0x27); //INICIAMOS LA COMUNICACION AL ESCLAVO 0x27
  Wire.write('a'); // ENVIAMOS UN CARACTER AL ESCLAVO
  Wire.endTransmission();
  
  // PARA RECIBIR DEL ESCLAVO
  Wire.requestFrom(0x27,1);
  while(Wire.available()){
    char entrada = Wire.read();
    Serial.println(entrada);
  }
}
