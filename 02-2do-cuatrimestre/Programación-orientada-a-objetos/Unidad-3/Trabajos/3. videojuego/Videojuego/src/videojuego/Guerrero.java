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

public class Guerrero{
    // Otros atributos
    Random rdn = new Random();
    
    // Caracteristicas generales
    String nombre = "";
    int nivel = 1;
    static int vidaBase = 500;
    int vida = 500, vidaCombate;
    String[] ataquesNombres = {"Espadazo", "Embestida", "Golpe"};
    int[] dañoAtaques = {100, 75, 40};
    
    // Poderes especiales
    int fortalecido = 0; // Cuenta turnos va estar fortalecido
    int furioso = 0; //  Cuenta turnos va estar furioso
    int debilidad= 0;
    int escudo = 0;
    int veneno = 0;
    int venenoDaño = 0;
    int espejo = 0;
    
    public Guerrero(String nombre) {
        this.nombre = "(G) " + nombre;
	vidaCombate = vida;
    }
    
    public void recibirDaño( int daño, String nombreHechicero ){
        int dañoFinal, vidaInicioTurno = vidaCombate;
        //Se verifica que el guerrero no tenga escudo
        if( escudo == 0 ){
            // Se calcula el daño recibido cuando el personaje está fortalecido
            if(fortalecido != 0){
                daño = (int)(daño * 0.5);
            }
            
            if(debilidad != 0){
                daño = (int)(daño * 1.5);
            }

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
            if(nombreHechicero.equals(nombre)){
                System.out.println( nombre + " ha desviado el ataque de su propio ataque reflejado con ayuda de su escudo\n");
            }
            else{
                System.out.println( nombre + " ha desviado el ataque de " + nombreHechicero + " con ayuda de su escudo\n");
            }
        }
        
    }
    
    public void recibirDañoVeneno(){
        int dañoFinal = 0, vidaInicioTurno = vidaCombate;;
        if ( vidaCombate - venenoDaño < 0 ){
            dañoFinal = vidaCombate;
            vidaCombate = 0;
        }
        else{
            dañoFinal = venenoDaño;
            vidaCombate -= venenoDaño;
        }

        System.out.println( nombre + " ha recibido " + dañoFinal + " puntos de daño a causa del veneno   " +
                vidaInicioTurno + "/" + vida + " --> " + vidaCombate + "/" + vida + "\n");
    }
    
    public int lanzarAtaque( int numAtaque ){
        int ataque = dañoAtaques[numAtaque];
        
        // Se calcula el daño que inflinge el guerrero cuando el personaje está furioso
        if(furioso != 0){
            ataque = (int)(ataque * 1.3);
        }
        
        System.out.println(nombre + " ha lanzado el ataque " + ataquesNombres[numAtaque]);
        
        //contarTurnos(); // Ejecutar este método cuenta como turno
        
        return ataque;
    }
    
    // Habilidad para hacer que el personaje reciba menos daño
    public void fortalecer(){
        int probabilidad = rdn.nextInt(100)+1;
        String cadena;
        
        // Se define la probabilidad de obtener los turnos que durará el efecto fortalecer
        if(probabilidad >= 1 && probabilidad < 61){
            fortalecido += 1;
        }
        else if(probabilidad >= 61 && probabilidad <= 100){
            fortalecido += 2;
        }
        
        cadena = nombre + " se ha fortalecido durante " + fortalecido;
        if( fortalecido == 1 ){
            cadena += " turno";
        }
        else if( fortalecido == 2){
            cadena += " turnos";
        }
        
        if(veneno == 0){
            cadena += "\n";
        }
        
        fortalecido++;// Se le agrega + 1 porque cuando aplique fortalecido se le va a restar uno por el turno
        
        System.out.println(cadena);
    }
    
    // Habilidad para hacer que el personaje haga mas daño
    public void furia(){
        int probabilidad = rdn.nextInt(100)+1;
        String cadena;
        
        // Se define la probabilidad de obtener los turnos que durará el efecto furia
        if(probabilidad >= 1 && probabilidad < 55){
            furioso += 1;
        }
        else if(probabilidad >= 55 && probabilidad < 90){
            furioso += 2;
        }
        else if(probabilidad >= 90 && probabilidad <= 100){
            furioso += 3;
        }
        
        cadena = nombre + " se ha puesto furioso durante " + furioso;
        if( furioso == 1 ){
            cadena += " turno\n";
        }
        else{
            cadena += " turnos\n";
        }
        furioso++;// Se le agrega + 1 porque cuando aplique furia se le va a restar uno por el turno
        
        System.out.println(cadena);
    }
        
    // Otros metodos
    
    // Cuenta los turnos que durará un poder especial
    public void contarTurnos(){
        if(fortalecido - 1 >= 0){
            fortalecido--;
            if(fortalecido == 0){
                System.out.println("El efecto fortalecido de " + nombre + " ha desaparecido");
            }
        }
        if(furioso - 1 >= 0){
            furioso--;
            if(furioso == 0){
                System.out.println("El efecto furioso de " + nombre + " ha desaparecido");
            }
        }
        if(debilidad - 1 >= 0){
            debilidad--;
            if(debilidad == 0){
                System.out.println("El hechizo de debilidad en " + nombre + " ha desaparecido");
            }
        }
        if(escudo - 1 >= 0){
            escudo--;
            if(escudo == 0){
                System.out.println("El escudo de " + nombre + " ha desaparecido");
            }
        }
        if( veneno > 0 ){
            recibirDañoVeneno();
        }
        if(veneno - 1 >= 0){
            veneno--;
            if(veneno == 0){
                System.out.println("El veneno en " + nombre + " ha desaparecido");
                venenoDaño = 0;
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
    
    public void reestablecerGuerrero(){
        vidaCombate = vida;
        fortalecido = 0; 
        furioso = 0; 
        debilidad = 0;
        escudo = 0;
        veneno = 0;
        venenoDaño = 0;
        espejo = 0;
    }
    
    public boolean guerreroVivo( String ganador ){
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
