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

public class Hechicero {
    // Otros atributos
    Random rdn = new Random();

    // Caracteristicas generales
    String nombre = "";
    int nivel = 1;
    static int vidaBase = 350;
    int vida = 350, vidaCombate;
    String[] ataquesNombres = {"Rayo electrico", "Lanzallamas", "Terremoto"};
    int[] dañoAtaques = {130, 105, 40};
    
    //Poderes especiales
    static int ataqueVeneno = 30;
    int escudo = 0;
    int espejo = 0;
    
    public Hechicero( String nombre ) {
        this.nombre = "(H) " + nombre;
	vidaCombate = vida;
    }
    
    public void recibirDaño( int daño, String nombreGuerrero){
        int dañoFinal, vidaInicioTurno = vidaCombate;
        //Se verifica que el hechicero no tenga escudo
        if( escudo == 0 ){
            // Calcula el daño recibido
            if ( vidaCombate - daño < 0 ){
                dañoFinal = vidaCombate;
                vidaCombate = 0;
            }
            else{
                dañoFinal = daño;
                vidaCombate -= daño;
            }

            System.out.println( nombre + " ha recibido " + dañoFinal + " puntos de daño   " +
                    vidaInicioTurno + "/" + vida + " --> " + vidaCombate + "/" + vida + "\n");
        }
        else{
            if(nombreGuerrero.equals(nombre)){
                System.out.println( nombre + " ha desviado el ataque de su propio ataque reflejado con ayuda de su escudo\n");
            }
            else{
                System.out.println( nombre + " ha desviado el ataque de " + nombreGuerrero + " con ayuda de su escudo\n");
            }
        }
        
    }
    
    public int lanzarAtaque( int numAtaque ){
        int ataque = dañoAtaques[numAtaque];
        
        System.out.println(nombre + " ha lanzado el ataque " + ataquesNombres[numAtaque]);
        
        //contarTurnos(); // Ejecutar este método cuenta como turno
        
        return ataque;
    }
    
    public int lanzarHechizo(int numHechizo, String personajeHechizado){
        int probabilidad = rdn.nextInt(100)+1;
        int numVeces = 0;
        String nombreHechizo, cadena;
        
        // Determinar la probabilidad que durara el hechizo
        if(probabilidad >= 1 && probabilidad < 45){
            numVeces = 1;
        }
        else if(probabilidad >= 45 && probabilidad < 80){
            numVeces = 2;
        }
        else if(probabilidad >= 80 && probabilidad <= 100){
            numVeces = 3;
        }
        
        //Determina mensaje del tipo de hechizo
        if(numHechizo == 0){
            nombreHechizo = "Veneno";
        }
        else{
            nombreHechizo = "Hechizo de Debilidad";
        }
        
        if( numVeces == 1 ){
            cadena = " turno\n";
        }
        else{
            cadena = " turnos\n";
        }
        
        System.out.println(nombre + " ha aplicado " + nombreHechizo + " sobre " + personajeHechizado +  
                " durante " + numVeces + cadena );
        
        return numVeces;
    }
    
    public int asignarVeneno(){
        return ataqueVeneno;
    }


    // Otros metodos
    
    public void contarTurnos(){
        if(escudo - 1 >= 0){
            escudo--;
            if(escudo == 0){
                System.out.println("El escudo de " + nombre + " ha desaparecido");
            }
        }
    }
    
    
    public void subirNivel(){
        nivel++;
        System.out.println(nombre + " ha subido a nivel " + nivel + "\n");
        vida += 10;
        dañoAtaques[0] += 5;
        dañoAtaques[1] += 5;
        dañoAtaques[2] += 5;
    }
    
    public void reestablecerHechicero(){
        vidaCombate = vida;
        escudo = 0;
        espejo = 0;
    }

    public boolean hechiceroVivo( String ganador ){
        boolean vivo = true;
        if( vidaCombate == 0 ){
            System.out.println( nombre + " ha sido derrotado!!" );
            System.out.println( ganador + " es el ganador..." );
            vivo = false;
        }
        return vivo;
    }
    
    public static int devolverVidaBase(){
       return vidaBase;
    }
}
