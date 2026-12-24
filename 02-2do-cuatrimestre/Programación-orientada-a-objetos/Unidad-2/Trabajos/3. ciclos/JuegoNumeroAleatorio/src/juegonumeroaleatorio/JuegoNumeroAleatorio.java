/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package juegonumeroaleatorio;

/**
 *
 *
 */
import java.util.Scanner;
import java.util.Random;

public class JuegoNumeroAleatorio {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Definir variables
        Scanner leer = new Scanner(System.in);
        Random random = new Random();
        int numero = 0, numAleatorio, intentos = 10;
        numAleatorio = random.nextInt(99) + 1;
        boolean numeroEncontrado = false;
        
        System.out.print("Adivina un numero entre 1 y 100");
        do{
            if(intentos>0){
                if(numero != numAleatorio){
                    if(intentos != 10){
                        if( numAleatorio < numero ){
                            System.out.println("\nEl numero debe ser menor");
                        }
                        else if( numAleatorio > numero ){
                            System.out.println("\nEl numero debe ser mayor");
                        }
                    }
                    System.out.println("\nNumero de intentos disponibles: " + intentos);
                    System.out.print("Ingrese un numero: ");
                    numero = leer.nextInt();
                    intentos--;
                }
                else{
                    numeroEncontrado = true;
                    System.out.println("\nHas adivinado el numero, era " + numAleatorio + "!!");
                }
            }
            else{
                System.out.println("\nHas perdido, el numero era " + numAleatorio + "");
            }
            
            
        }while( intentos>0 && numeroEncontrado == false);
        
        
    }
    
}
