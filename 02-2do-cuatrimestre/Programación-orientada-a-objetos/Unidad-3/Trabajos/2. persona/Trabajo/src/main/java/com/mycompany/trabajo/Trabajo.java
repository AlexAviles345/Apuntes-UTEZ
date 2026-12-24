/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.trabajo;

/**
 *
 *
 */
public class Trabajo {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        Persona Ob1 = new Persona();
        Persona Ob2 = new Persona("Juanito", 10, 65, 1.90);
        Persona Ob3 = new Persona("Valeria", 10, 82, 1.50);
        
        Ob1.imprimir();
        Ob2.imprimir();
        Ob3.imprimir();
        Ob1.setEdad(56);
        Ob1.imprimir();
        
        System.out.println(Ob2.getNombre());
        
        System.out.println(Ob2.IMC());
        System.out.println("La persona tiene " + Ob3.IMC());
        
        boolean m;
        m = Ob3.mayor(18);
        System.out.println(m);
        
        System.out.println(Ob2.PersonaMenor(Ob3));
    }
}
