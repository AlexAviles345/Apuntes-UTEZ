/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo.main;

/**
 *
 *
 */
abstract public class ObjGeometrico {
    protected double px,py;

    public ObjGeometrico(double px, double py) {
        this.px = px;
        this.py = py;
    }
    
    public ObjGeometrico() {
        this.px = 0;
        this.py = 0;
    }
    
    public void imprimirCentro(){
        System.out.println("(" + px + "," + py + ")");
    }
    
    // Sobrecarga de métodos
    public void escribir(int k){
        System.out.println("Metodo base, argumento entero: " + k);
    }
    
    public void escribir(String a){
        System.out.println("Metodo base, argumento String: " + a);
    }
    
    //Metodo abstracto que todas las clases heredadas deben tener
    abstract public double calcularPerimetro();
}
