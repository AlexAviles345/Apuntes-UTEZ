// librerias DHT y OLED
#include <Adafruit_Sensor.h>
#include <DHT.h>
#include <DHT_U.h>

#include <Wire.h> // PERMITE LA COUNICACION I2C
#include <Adafruit_SSD1306.h> // DRIVER DEL MODELO DE LA PANTALLA
#include <Adafruit_GFX.h> // GRAFICOS DE LA PANTALLA

#define ALTO_DISPLAY 64 // ALTO EN PIXELES
#define ANCHO_DISPLAY 128 // ANCHO EN PIXELES

//pantalla OLED ob
Adafruit_SSD1306 display(ANCHO_DISPLAY, ALTO_DISPLAY, &Wire,-1);

//   definir DHT 
#define DHTPIN 14
#define DHTTYPE DHT11  

//  sensor DHT
DHT_Unified dht(DHTPIN, DHTTYPE);

uint32_t delayMS;  // esperar entre lecturas

void setup() {
  Serial.begin(9600);
  // iniciar el sensor DHT
  dht.begin();
  Serial.println(F("Sensor DHT11 iniciado"));

  // iniciar la pantalla OLED
   if(!display.begin(SSD1306_SWITCHCAPVCC, 0x3C)){
    Serial.println("ERROR INICIANDO LA PANTALLA OLED");  
  }
  delay(2000);

  
  display.clearDisplay();//LIMPIAMOS DISPLAY
  display.setTextSize(2); // ALTO DEL TEXTO
  display.setTextColor(WHITE);//BITS ENCENDIDOS
  display.setCursor(0, 0);// POSICIONAMOS EL CURSOR
  display.print("Iniciando...");//IMPRIMIMOS TEXTO
  display.display();// SURJAN EFECTOS LOS CAMBIOS 
  delay(2000);

  //  detalles del sensor DHT
  sensor_t sensor;
  dht.temperature().getSensor(&sensor);
  delayMS = sensor.min_delay / 1000; //delay
}
void loop() {
  delay(delayMS);

  // temperatura
  sensors_event_t event;
  dht.temperature().getEvent(&event);
  if (isnan(event.temperature)) {
    Serial.println(F("Error leyendo el sensor!"));
    display.clearDisplay();
    display.setTextSize(2);
    display.setCursor(0, 20);
    display.print("ERROR");
    display.display();
  } 
  else {
    Serial.print(F("Temperatura: "));
    Serial.print(event.temperature);
    Serial.println(F("°C"));

    display.clearDisplay();
    display.setTextSize(2);
    display.setTextColor(WHITE);
    display.setCursor(0, 0);
    display.print("Temp:");
    display.print(event.temperature);
    display.print("C");
  }

  // humedad
  dht.humidity().getEvent(&event);
  if (isnan(event.relative_humidity)) {
    Serial.println(F("Error leyendo el sensor!"));
    display.clearDisplay();
    display.setTextSize(2);
    display.setCursor(0, 20);
    display.print("ERROR");
    display.display();
  } 
  else {
    Serial.print(F("Humedad:"));
    Serial.print(event.relative_humidity);
    Serial.println(F("%"));

    display.setCursor(0, 30);
    display.print("Hum: ");
    display.print(event.relative_humidity);
    display.print(" %");

    display.display();  // Actualizar la pantalla
  }
}
