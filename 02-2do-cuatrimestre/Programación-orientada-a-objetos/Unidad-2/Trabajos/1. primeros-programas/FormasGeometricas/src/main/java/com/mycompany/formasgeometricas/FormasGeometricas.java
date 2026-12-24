/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.formasgeometricas;

/**
 *
 *
 */
import java.util.Scanner;
public class FormasGeometricas {

    public static void main(String[] args) {
        // Definir variables
        Scanner leer = new Scanner(System.in);
        double perimetro = 0, area = 0, lado, base, altura, radio;
        int figura;
        String nombreFigura = "";
        
        // Pedir datos
        do{
            System.out.println("Menu");
            System.out.println("1. Cuadrado");
            System.out.println("2. Rectangulo");
            System.out.println("3. Circulo\n");
            
            
            System.out.print("Ingrese el numero de la figura: ");
            figura = leer.nextInt();
            leer.nextLine();
            
            if(figura<1 || figura>3){
                System.out.println("Numero de figura incorrecto\n");
            }

        }while(figura<1 || figura>3);
        
        // Procedimiento
        switch(figura){
            case 1:
                nombreFigura = "Cuadrado";
                System.out.print("Ingrese la medida de un lado: ");
                lado = leer.nextDouble();
                perimetro = lado * 4;
                area = lado * lado;
                break;
                
            case 2:
                nombreFigura = "Rectangulo";
                System.out.print("Ingrese la medida de la base: ");
                base = leer.nextDouble();
                System.out.print("Ingrese la medida de la altura: ");
                altura = leer.nextDouble();
                perimetro = (2 * base) + (2 * altura);
                area = base * altura;
                
            case 3:
                nombreFigura = "Circulo";
                System.out.print("Ingrese la medida del radio: ");
                radio = leer.nextDouble();
                perimetro = 2 * Math.PI * radio;
                area = Math.PI * Math.pow(radio, 2);
                break;
        }
        
        //Mostrar resultados
        System.out.println("\nNombre de la figura: " + nombreFigura);
        System.out.println("Perimetro = " + perimetro + " unidades");
        System.out.println("Area = " + area + " unidades cuadradas");
    }
}
