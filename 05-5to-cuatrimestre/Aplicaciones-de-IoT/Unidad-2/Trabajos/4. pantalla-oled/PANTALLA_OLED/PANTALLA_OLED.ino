// PROGRAMANDO UNA PANTALLA OLED (I2C)

#include <Wire.h> // PERMITE LA COUNICACION I2C
#include <Adafruit_SSD1306.h> // DRIVER DEL MODELO DE LA PANTALLA
#include <Adafruit_GFX.h> // GRAFICOS DE LA PANTALLA

#define ALTO_DISPLAY 64 // ALTO EN PIXELES
#define ANCHO_DISPLAY 128 // ANCHO EN PIXELES

Adafruit_SSD1306 display(ANCHO_DISPLAY, ALTO_DISPLAY, &Wire,-1);

void setup() {
  Serial.begin(9600); // INICIAOS MONITOR SERIAL
  if(!display.begin(SSD1306_SWITCHCAPVCC, 0x3C)){
    Serial.println("ERROR INICIANDO LA PANTALLA OLED");  
  }
  delay(2000);

  display.clearDisplay(); //LIMPIAMOS DISPLAY
  /*display.setTextSize(4); // ALTO DEL TEXTO
  display.setTextColor(WHITE); //BITS ENCENDIDOS
  display.setCursor(0, 0); // POSICIONAMOS EL CURSOR
  display.print("HOLA"); //IMPRIMIMOS TEXTO
  display.startscrollleft(0x00, 0x0F); // SCROLL DISPLAY
  display.display(); // SURJAN EFECTOS LOS CAMBIOS */
}

void loop() {
  // put your main code here, to run repeatedly:

}
