/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.siststemaecuaciones;

/**
 *
 *
 */
import java.util.Random;
public class SiststemaEcuaciones {

    public static void main(String[] args) {
        // Definir variables
        Random random = new Random();
        int limiteI = 1, limiteS = 10;
        int a, b, c, d, e, f;
        double x, y;
        
        System.out.println("------Ejercicio 1---------");
        System.out.println("Systema de ecuacion lineal");
        System.out.println("ax + by = c");
        System.out.println("dx + ey = f\n");
        
        a = random.nextInt(limiteI, limiteS);
        b = random.nextInt(limiteI, limiteS);
        c = random.nextInt(limiteI, limiteS); 
        d = random.nextInt(limiteI, limiteS);
        e = random.nextInt(limiteI, limiteS);
        f = random.nextInt(limiteI, limiteS);
        
        System.out.println(a + "x + " + b + "y = " + c);
        System.out.println(d + "x + " + e + "y = " + f + "\n");
        
        x = ((c*e) - (b*f))/((a*e) - (b*d));
        y = ((a*f) - (c*d))/((a*e) - (b*d));
       
        
        System.out.println("x = " + x);
        System.out.println("y = " + y + "\n");
        
        
        // Ejercicio 2
        double x1, x2;
        
        System.out.println("------Ejercicio 2---------");
        System.out.println("ax^2 + bx + c = 0\n");
        
        x1 = (-b + Math.sqrt((Math.pow(b,2)) - (4*a*c)))/(2*a);
        x2 = (-b - Math.sqrt((Math.pow(b,2)) - (4*a*c)))/(2*a);
        System.out.println(a + "x^2 + " + b + "x + " + c + " = 0\n");
        
        System.out.println("x1 = " + x1);
        System.out.println("x2 = " + x2);
        
    }
}
