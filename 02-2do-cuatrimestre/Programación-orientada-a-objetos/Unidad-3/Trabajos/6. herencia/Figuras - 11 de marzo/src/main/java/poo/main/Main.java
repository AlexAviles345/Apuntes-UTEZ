/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package poo.main;

/**
 *
 *
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        Circulo C = new Circulo(2.0,2.5, 20);
        Cuadrado cd = new Cuadrado(23,3.0,3.5);
        System.out.println("Centro del triangulo");
        C.imprimirCentro();
        System.out.println("Centro del cuadrado");
        cd.imprimirCentro();
        
        System.out.println("Area del circulo: " + C.area());
        System.out.println("Area del cuadrado: " + cd.area());
        
        C.escribir("ana", 3);
        C.escribir(45);
        C.escribir("hola");
    }
}
