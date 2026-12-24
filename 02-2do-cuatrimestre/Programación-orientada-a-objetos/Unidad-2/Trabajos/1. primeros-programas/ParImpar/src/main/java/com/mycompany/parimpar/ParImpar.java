/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.parimpar;

import java.util.Scanner;

/**
 *
 *
 */
import java.util.Scanner;
public class ParImpar {

    public static void main(String []args){
        //Definir veriables
        Scanner leer = new Scanner(System.in);
        int num;
        
        //Pedir datos
        System.out.print("Ingrese el numero: ");
        num = leer.nextInt();
        
        if(num%2 == 0){
            System.out.println("El numero " + num + " es par");
        }
        else {
            System.out.println("El numero " + num + " es impar");
        }
    }
}
