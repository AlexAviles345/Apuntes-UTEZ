/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo.herencia2;

/**
 *
 *
 */
public class Auto extends Vehiculo{
    private int numPuertas;
    protected int numPlaca;
    protected double capacidadGasolina;

    public Auto() {
        super();
        this.numPuertas = 0;
    }
    
    public Auto(int numPuertas, String comodidad, String estatusSocial, String medioTransporte, int numRuedas, int numAsientos, double velocidad, int numPlaca, double capacidadGasolina) {
        super(comodidad, estatusSocial, medioTransporte, numRuedas, numAsientos, velocidad, numPlaca, capacidadGasolina);
        this.numPuertas = numPuertas;
    }
    
    
}
