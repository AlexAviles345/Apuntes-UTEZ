/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package factorial;

/**
 *
 *
 */
import java.util.Scanner;

public class Factorial {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Definir variables
        Scanner leer = new Scanner(System.in);
        int num, factorial = 1;
        
        // Pedir datos
        System.out.print("Ingrese un numero: ");
        num = leer.nextInt();
        
        // Procedimiento
        for(int i = 1; i<=num; i++ ){
            factorial *= i;
        }
        
        // Mostrar resultado
        System.out.println("\nEl factorial de " + num + " es: " + factorial);
    }
    
}
