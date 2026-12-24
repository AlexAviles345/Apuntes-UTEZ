/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package videojuego;

/**
 *
 *
 */
import java.util.Random;

public class ObjetoDefensa{
    // Atributos
    Random rdn = new Random();
    static int cura = 50;
    static int espejo = 1;
    
    
    public ObjetoDefensa() {    
    }
    
    // Se encarga de evadir completamente un ataque recibido
    public int usarEscudo( String personaje ){
        String cadena;
        int numVeces;
        
        numVeces = rdn.nextInt(100)+1;
        
        // Se define la probabilidad de obtener las veces que podrá evadir un ataque
        if(numVeces >= 1 && numVeces < 45){
            numVeces = 0;
        }
        else if(numVeces >= 45 && numVeces < 80){
            numVeces = 1;
        }
        else if(numVeces >= 80 && numVeces <= 100){
            numVeces = 2;
        }
        
        //Construir mensaje para usuario
        cadena = personaje + " se va a aplicar escudo durante " + numVeces;
        if( numVeces == 1 ){
            cadena += " turno\n";
            numVeces++;// Se le agrega + 1 porque cuando aplique usarEscudo se le va a restar uno
        }
        else if( numVeces == 2){
            cadena += " turnos\n";
            numVeces++;
        }
        else{
            cadena = personaje + " intenta obtener escudo pero no puede\n";
        }
        
        System.out.println(cadena);
        
        return numVeces;
    }
    
    // Se encarga de subirle vida a los personajes
    public int usarCuracion( String nombre, int vidaActual, int vidaMaxima ){
        int vidaFinal;
        int curaFinal = 0;
        
        // Se determina cuanto será de cura sin pasarse del limite de vida
        if( vidaActual + cura > vidaMaxima ){
            curaFinal = vidaMaxima - vidaActual;
        }
        else{
            curaFinal = cura;
        }
        
        vidaFinal = vidaActual + curaFinal;
        
        if( curaFinal != 0){
            System.out.println(nombre + " se ha curado " + curaFinal + " puntos de vida   " +
            vidaActual + "/" + vidaMaxima + " --> " + vidaFinal + "/" + vidaMaxima + "\n");
        }
        else{
            System.out.println(nombre + " se intenta curar pero tiene su vida completa   " +
            vidaActual + "/" + vidaMaxima + "\n");
        }
        return curaFinal;
    }
    
    public static int usarEspejo( String personaje1, String personaje2 ){
        System.out.println( personaje1 + " reflejara el siguiente ataque de " + personaje2 + "\n");
        return espejo;
    }
    
}
