/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo.main;

/**
 *
 *
 */
public class Circulo extends ObjGeometrico {
    private double radio;
    private final double PI = 3.1416;

    public Circulo(double x, double y, double r) {
        super(x, y);
        this.radio = r;
    }
    
    public double area(){
        return PI*radio*radio;
    }
    
    public void escribir(String a, int n){
        System.out.println("Metodo derivada, dos argumentos: " + a + " " + n);
    }
     
    @Override
    public double calcularPerimetro(){
        return 2 * PI * radio;
    }
}
