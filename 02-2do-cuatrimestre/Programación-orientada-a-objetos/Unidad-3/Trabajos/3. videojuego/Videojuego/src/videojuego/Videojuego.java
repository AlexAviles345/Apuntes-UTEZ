/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package videojuego;

/**
 *
 *
 */
import java.util.Scanner;
import java.util.Random;

public class Videojuego {

    /**
     * @param args the command line arguments
     */
    static int tiempoTurno = 2000;

    public static void main(String[] args) throws InterruptedException {
        //Atributos
        Scanner leer = new Scanner(System.in);
        Random rdn = new Random();
        String nombreGuerrero, nombreHechicero;
        int opc = 0;

        System.out.print("Ingrese el nombre del guerrero: ");
        nombreGuerrero = leer.nextLine();

        System.out.print("Ingrese el nombre del hechicero: ");
        nombreHechicero = leer.nextLine();

        // Se crean los objetos de las clases guerrero, hechicero y los objetos de defensa
        Hechicero hechicero = new Hechicero(nombreHechicero);
        Guerrero guerrero = new Guerrero(nombreGuerrero);
        ObjetoDefensa gadget = new ObjetoDefensa();

        do {
            System.out.println("\n-------------------");
            System.out.println("    Opciones...");
            System.out.println("-------------------");
            System.out.println("1. Iniciar Combate");
            System.out.println("2. Ver estadisticas");
            System.out.println("3. Ver informacion");
            System.out.println("4. Salir");
            System.out.println("-------------------");
            System.out.print("Escoja una opcion: ");
            opc = leer.nextInt();

            if (opc != 4) {
                switch (opc) {
                    case 1:
                        iniciarMensajes();
                        iniciarCombate(rdn.nextInt(2), hechicero, guerrero, gadget);
                        break;
                    case 2:
                        crearEstadisticasG(guerrero);
                        crearEstadisticasH(hechicero);
                        break;
                    case 3:
                        mostrarInformacion();
                        break;
                    case 4:
                        System.out.println("Saliendo del programa...");
                        break;
                }
            }

        } while (opc != 4);
    }

    public static void iniciarMensajes() throws InterruptedException {
        Random rdn = new Random();

        // Inicio del combate
        System.out.println("\nEl combate iniciará en...");
        Thread.sleep(1000);
        System.out.print("3... ");
        Thread.sleep(1000);
        System.out.print("2... ");
        Thread.sleep(1000);
        System.out.print("1... ");
        Thread.sleep(1000);
        System.out.println("GO!!\n");
        Thread.sleep(1000);
    }

    public static void iniciarCombate(int numPersonaje, Hechicero hechicero, Guerrero guerrero, ObjetoDefensa gadget) throws InterruptedException {
        Random rdn = new Random();

        boolean combateTerminado = false;
        int daño, numAtaque, numObjetoHabilidad;

        do {
            // Turno del hechicero de realizar un ataque
            numAtaque = rdn.nextInt(4);
            if (numPersonaje == 0 && combateTerminado == false) {
                if (numAtaque >= 0 && numAtaque <= 2) {
                    daño = hechicero.lanzarAtaque(numAtaque);
                    if (guerrero.espejo == 0) { // En caso de que el contrincante tenga el usarEspejo activado
                        guerrero.recibirDaño(daño, hechicero.nombre);
                        hechicero.contarTurnos();
                        Thread.sleep(tiempoTurno);
                    } else {
                        System.out.println(guerrero.nombre + " ha reflejado " + hechicero.ataquesNombres[numAtaque] + " de " + hechicero.nombre);
                        hechicero.recibirDaño(daño, hechicero.nombre);
                        guerrero.espejo--;
                        hechicero.contarTurnos();
                        // Revisa que el hechicero no se haya muerto despues de recibir el ataque reflejado
                        if (terminarCombate(hechicero, guerrero, 0)) { 
                            combateTerminado = true;
                        }
                        Thread.sleep(tiempoTurno);
                    }
                } else { // Si elige usar un objeto o habilidad
                    numObjetoHabilidad = rdn.nextInt(5);
                    switch (numObjetoHabilidad) {
                        case 0: // En caso de que elija usar veneno
                            guerrero.veneno += hechicero.lanzarHechizo(0, guerrero.nombre);
                            guerrero.venenoDaño = hechicero.asignarVeneno();
                            hechicero.contarTurnos();
                            Thread.sleep(tiempoTurno);
                            break;
                        case 1: // En caso de que elija usar hechizo de debilidad
                            guerrero.debilidad += hechicero.lanzarHechizo(1, guerrero.nombre);
                            hechicero.contarTurnos();
                            Thread.sleep(tiempoTurno);
                            break;
                        case 2: // En caso de que elija usar Escudo
                            hechicero.escudo += gadget.usarEscudo(hechicero.nombre);
                            hechicero.contarTurnos();
                            Thread.sleep(tiempoTurno);
                            break;
                        case 3: // En caso de que elija usar Curacion
                            hechicero.vidaCombate += gadget.usarCuracion(hechicero.nombre, hechicero.vidaCombate, hechicero.vida);
                            hechicero.contarTurnos();
                            Thread.sleep(tiempoTurno);
                            break;
                        case 4: // En caso de que elija usar Espejo
                            hechicero.espejo += gadget.usarEspejo(hechicero.nombre, guerrero.nombre);
                            hechicero.contarTurnos();
                            Thread.sleep(tiempoTurno);
                            break;
                    }

                }
                //Revisa si el guerrero murio
                if (terminarCombate(hechicero, guerrero, 1)) {
                    combateTerminado = true;
                } else {
                    numPersonaje = 1; // Le da el turno al siguiente personaje
                }
            }

            // Turno del guerrero de realizar un ataque
            numAtaque = rdn.nextInt(4);
            if (numPersonaje == 1 && combateTerminado == false) {
                if (numAtaque >= 0 && numAtaque <= 2) {
                    daño = guerrero.lanzarAtaque(numAtaque);
                    if (hechicero.espejo == 0) { // En caso de que el contrincante tenga el usarEspejo activado
                        hechicero.recibirDaño(daño, guerrero.nombre);
                        guerrero.contarTurnos();
                        Thread.sleep(tiempoTurno);
                    } else {
                        System.out.println(hechicero.nombre + " ha reflejado " + guerrero.ataquesNombres[numAtaque] + " de " + guerrero.nombre);
                        guerrero.recibirDaño(daño, hechicero.nombre);
                        hechicero.espejo--;
                        guerrero.contarTurnos();
                        // Revisa que el guerrero no se haya muerto despues de recibir el ataque reflejado
                        if (terminarCombate(hechicero, guerrero, 1)) {
                            combateTerminado = true;
                        }
                        Thread.sleep(tiempoTurno);
                    }
                } else { // Si elige usar un objeto o habilidad
                    numObjetoHabilidad = rdn.nextInt(5);
                    switch (numObjetoHabilidad) {
                        case 0: // En caso de que elija usar fortalecer
                            guerrero.fortalecer();
                            guerrero.contarTurnos();
                            Thread.sleep(tiempoTurno);
                            break;
                        case 1: // En caso de que elija usar furia
                            guerrero.furia();
                            guerrero.contarTurnos();
                            Thread.sleep(tiempoTurno);
                            break;
                        case 2: // En caso de que elija usar Escudo
                            guerrero.escudo += gadget.usarEscudo(guerrero.nombre);
                            guerrero.contarTurnos();
                            Thread.sleep(tiempoTurno);
                            break;
                        case 3: // En caso de que elija usar Curacion
                            guerrero.vidaCombate += gadget.usarCuracion(guerrero.nombre, guerrero.vidaCombate, guerrero.vida);
                            guerrero.contarTurnos();
                            Thread.sleep(tiempoTurno);
                            break;
                        case 4: // En caso de que elija usar Espejo
                            guerrero.espejo += gadget.usarEspejo(guerrero.nombre, hechicero.nombre);
                            guerrero.contarTurnos();
                            Thread.sleep(tiempoTurno);
                            break;
                    }

                }
                //Revisa si el hechicero murio
                if (terminarCombate(hechicero, guerrero, 0)) {
                    combateTerminado = true;
                } else {
                    numPersonaje = 0; // Le da el turno al siguiente personaje
                }
            }

        } while (combateTerminado == false);
        hechicero.reestablecerHechicero();
        guerrero.reestablecerGuerrero();
    }

    public static void crearEstadisticasG(Guerrero guerrero) {
        String cadena = "\n    Guerrero   |    Nivel 1    |     Nivel " + guerrero.nivel + "    |\n";
        cadena += "     vida     |      " + Guerrero.devolverVidaBase() + "      |      " + guerrero.vida + "\n";
        System.out.println(cadena);
    }

    public static void crearEstadisticasH(Hechicero hechicero) {
        String cadena = "    Hechicero   |    Nivel 1    |     Nivel " + hechicero.nivel + "    |\n";
        cadena += "       vida      |   " + Hechicero.devolverVidaBase() + "      |       " + hechicero.vida + "\n";
        System.out.println(cadena);
    }

    public static void mostrarInformacion() {
        String cadena = "\n\n    Ataques especiales \n"
                + "-------------------\n    Guerrero   \n"
                + "Furia: Aumenta un 30% del daño base \n"
                + "Fortalecer: Dismunuye en un 50% el daño recibido \n"
                + "-------------------\n\n"
                + "-------------------\n    Hechicero  \n"
                + "Hechizo de debilidad: Aumenta el daño recido al oponente en un 50%\n"
                + "Veneno: Aplica " + Hechicero.ataqueVeneno + " puntos de daño por cada turno definido\n"
                + "-------------------\n\n";

        cadena += "----------------------\n    Objetos especiales \n "
                + "Curacion: Aumenta " + ObjetoDefensa.cura + " puntos de salud \n"
                + "Escudo: Bloquea ataques recibidos por cada turno definido \n"
                + "Espejo: Devuelve el ataque recibido al oponente durante un turno \n"
                + "-----------------------\n\n";

        System.out.println(cadena);
    }

    public static boolean terminarCombate(Hechicero hechicero, Guerrero guerrero, int numRevisarMuerto) {
        boolean combateTerminado = false;
        if (numRevisarMuerto == 0) {
            // Revisa si el hechicero mirio
            if (hechicero.hechiceroVivo(guerrero.nombre) == false) {
                combateTerminado = true;
                guerrero.subirNivel();
            }
        } else {
            //Revisa si el guerrero murio
            if (guerrero.guerreroVivo(hechicero.nombre) == false) {
                combateTerminado = true;
                hechicero.subirNivel();
            }
        }
        return combateTerminado;
    }
}
