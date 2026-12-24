/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.imc;

/**
 *
 *
 */
import java.util.Scanner;
public class IMC {

    public static void main(String[] args) {
        // Definir variables
        Scanner leer = new Scanner(System.in);
        double peso, altura, imc;
        String categoria = "";
        
        // Pedir datos
        do{
            System.out.print("Ingrese su peso en kg: ");
            peso = leer.nextDouble();
            leer.nextLine();
            
            if(peso < 0){
                System.out.println("Peso incorrecto\n");
            }
        }while(peso < 0);
        
        do{
            System.out.print("Ingrese su altura en metros: ");
            altura = leer.nextDouble();
            leer.nextLine();
            
            if(altura < 0){
                System.out.println("Altura incorrecta\n");
            }
        }while(altura < 0);
        
        // Procedimiento
        imc = calcularIMC( peso, altura );
        categoria = definirCategoria(imc);
        
        // Mostrar resultados
        System.out.println("\nPeso: " + peso + " kg");
        System.out.println("Altura: " + altura + " m");
        System.out.println("Indice de masa corporal (IMC): " + imc + " kg/m^2");
        System.out.println("Categoria: " + categoria);
    }
    
    public static double calcularIMC( double peso, double altura ){
        double imc = peso / (Math.pow(altura,2));
        return imc;
    }
    
    public static String definirCategoria( double imc ){
        String categoria = "";
        if(imc < 18.5){
            categoria = "Peso bajo";
        }
        else if(imc >= 18.5 && imc < 25){
            categoria = "Peso normal";
        }
        else if(imc >= 25 && imc < 30){
            categoria = "Sobrepeso";
        }
        else if(imc >= 30){
            categoria = "Obesidad";
        }
        return categoria;
    }
}
