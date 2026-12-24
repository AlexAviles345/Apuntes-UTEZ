/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.historia;

/**
 *
 *
 */
import java.util.Scanner;

public class Historia {

    public static void main(String[] args) {
        //Definir variables
        Scanner leer = new Scanner(System.in);
        int opc = 0;
        
        // Hacer historia
        opc = realizarOpcion("Te lanzas de un avion y decides aterrizar en...", "El desierto", "La selva", "");
        
        if(opc == 1){
            opc = realizarOpcion("Lo primero que buscas es...", "Comida", "Agua", "Refugio");
            System.out.println("Lo primero que buscas es...");
            System.out.println("1. Comida");
            System.out.println("2. Agua");
            System.out.println("2. Refugio\n");
            System.out.println("opc: ");
            opc = leer.nextInt();
            
            if(opc == 1){
                System.out.println("Oh no, ahora está lloviendo, que es lo siguiente que harás?...");
                System.out.println("1. Comida");
                System.out.println("2. Buscar agua");
                System.out.println("2. Refugio\n");
                System.out.println("opc: ");
                opc = leer.nextInt();
            }
        }
        else if(opc == 2){
            
            System.out.println("Lo primero que buscas es...");
            System.out.println("1. Comida");
            System.out.println("2. Agua");
            System.out.println("2. Refugio\n");
            System.out.println("opc: ");
            opc = leer.nextInt();
            
            if(opc == 1){
                System.out.println("Oh no, ahora está lloviendo, que es lo siguiente que harás?...");
                System.out.println("1. Comida");
                System.out.println("2. Buscar agua");
                System.out.println("2. Refugio\n");
                System.out.println("opc: ");
                opc = leer.nextInt();
            }
            
        }
        
    }
    
    public static int realizarOpcion(String mensaje, String opc1, String opc2, String opc3){
        int opc;
        
        System.out.println(mensaje);
        System.out.println("1. " + opc1);
        System.out.println("2. " + opc2);
        
        if(!opc3.equals(""))
            System.out.println("3. " + opc2);
        
        System.out.print("\n¿Que opcion eliges?: ");
        opc = leer.nextInt();
        return opc;
    }
    
}
