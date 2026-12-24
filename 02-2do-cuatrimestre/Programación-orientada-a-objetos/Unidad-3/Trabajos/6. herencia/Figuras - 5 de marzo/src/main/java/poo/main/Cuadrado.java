/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo.main;

/**
 *
 *
 */
public class Cuadrado extends ObjGeometrico{
    private double l;

    public Cuadrado(double l, double px, double py) {
        super(px, py);
        this.l = l;
    }
    
    public double area(){
        return l*l;
    }
    
    @Override
    public double calcularPerimetro(){
        return l*4;
    }
}
