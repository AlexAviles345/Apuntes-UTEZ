/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject1;

import java.util.Random;

/**
 *
 *
 */
import java.util.Scanner;
import java.util.Random;

public class Mavenproject1 {

    public static void main(String[] args) {
        // Ejercicio 1
        Scanner leer = new Scanner(System.in);
        Random random = new Random();
        int limiteI = 1, limiteS = 10;
        int a, b, c, d, e, f;
        double x, y;
        
        System.out.println("------Ejercicio 1---------");
        System.out.println("Systema de ecuacion lineal");
        System.out.println("ax + by = c");
        System.out.println("dx + ey = f\n");
        
        System.out.print("a = ");
        a = leer.nextInt();
        System.out.print("b = ");
        b = leer.nextInt();
        System.out.print("c = ");
        c = leer.nextInt();
        System.out.print("d = ");
        d = leer.nextInt();
        System.out.print("e = ");
        e = leer.nextInt();
        System.out.print("f = ");
        f = leer.nextInt();
        
        System.out.println(a + "x + " + b + "y = " + c);
        System.out.println(d + "x + " + e + "y = " + f + "\n");
        
        x = ((c*e) - (b*f))/((a*e) - (b*d));
        y = ((a*f) - (c*d))/((a*e) - (b*d));
       
        
        System.out.println("x = " + x);
        System.out.println("y = " + y + "\n");
        
    }
}
