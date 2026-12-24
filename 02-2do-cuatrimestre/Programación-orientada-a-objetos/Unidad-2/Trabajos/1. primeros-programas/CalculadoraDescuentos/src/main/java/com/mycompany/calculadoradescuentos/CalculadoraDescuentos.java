/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculadoradescuentos;

/**
 *
 *
 */
import java.util.Scanner;
public class CalculadoraDescuentos {

    public static void main(String[] args) {
        // Definir variables
        Scanner leer = new Scanner(System.in);
        double precio, descuento, precioFinal;
        
        do{
            // Pedir datos
            System.out.print("Ingrese el precio del articulo: ");
            precio = leer.nextDouble();
            leer.nextLine();
        
            System.out.print("Ingrese el valor del descuento: ");
            descuento = leer.nextDouble();
            
            if(descuento>100||precio<0)
                System.out.println("Valor incorrecto\n");
        
        }while(descuento>100 || precio<0);
        
        // Procedimiento
        precioFinal = (100 - descuento)/100 * precio;
        
        //Mostrar datos
        System.out.println("\nPrecio inicial: $" + precio);
        System.out.println("Descuento: " + descuento + "%");
        System.out.println("Precio final: $" + precioFinal);
        
    }
}
