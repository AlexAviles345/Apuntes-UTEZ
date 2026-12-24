/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.mayormenoredad;

/**
 *
 *
 */
import java.util.Scanner;

public class MayorMenorEdad {

    public static void main(String[] args) {
        // Definir variables
        Scanner leer = new Scanner(System.in);
        int edad;

        // Pedir datos
        do {
            System.out.print("Ingrese su edad: ");
            edad = leer.nextInt();

            if (edad <= 0) {
                System.out.println("Edad incorrecta\n");
            }

        } while (edad <= 0);

        //Resultado final
        System.out.println((edad < 18) ? "\nUsted no puede votar" : "\nUsted puede votar");
    }
}
