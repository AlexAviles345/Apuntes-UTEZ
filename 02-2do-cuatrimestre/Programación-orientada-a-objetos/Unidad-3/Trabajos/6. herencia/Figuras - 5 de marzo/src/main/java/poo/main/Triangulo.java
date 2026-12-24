/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo.main;

/**
 *
 *
 */
public class Triangulo extends ObjGeometrico {
    private double base;
    private double altura;
    
    public Triangulo(double base, double altura, double px, double py) {
        super(px, py);
        this.altura = altura;
        this.base = base;
    }
    
    public double area(){
        return (base * altura) / 2;
    }
    
    @Override
    public double calcularPerimetro(){
        return base*3;
    }
}
