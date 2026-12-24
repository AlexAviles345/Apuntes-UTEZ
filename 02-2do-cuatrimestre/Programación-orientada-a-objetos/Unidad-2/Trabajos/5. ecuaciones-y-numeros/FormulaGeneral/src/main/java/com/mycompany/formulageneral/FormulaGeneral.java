/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.formulageneral;

/**
 *
 *
 */
import java.util.Scanner;
public class FormulaGeneral {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        double x1, x2;
        double a, b, c;
        
        System.out.println("------Ejercicio 2---------");
        System.out.println("ax^2 + bx + c = 0\n");
        
        System.out.print("a = ");
        a = leer.nextInt();
        System.out.print("b = ");
        b = leer.nextInt();
        System.out.print("c = ");
        c = leer.nextInt();
        
        x1 = (-b + Math.sqrt((Math.pow(b,2)) - (4*a*c)))/(2*a);
        x2 = (-b - Math.sqrt((Math.pow(b,2)) - (4*a*c)))/(2*a);
        System.out.println(a + "x^2 + " + b + "x + " + c + " = 0\n");
        
        System.out.println("x1 = " + x1);
        System.out.println("x2 = " + x2);
    }
}
