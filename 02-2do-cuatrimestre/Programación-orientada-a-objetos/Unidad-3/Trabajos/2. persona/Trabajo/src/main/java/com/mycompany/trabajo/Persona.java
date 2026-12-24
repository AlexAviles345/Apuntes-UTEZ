/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajo;

/**
 *
 *
 */
public class Persona {
    private String nombre;
    private int edad;
    private double peso, estatura;
    
    public Persona(){
        nombre = "";
        edad = 0;
        peso = 0.0;
        estatura = 0.0;
    }
    
    public Persona(String nombre, int age, double peso, double estatura){
        this.nombre = nombre;
        edad = age;
        this.peso = peso;
        this.estatura = estatura;
    }
    
    public void imprimir(){
        System.out.println("Nombre: " + nombre + " Edad: " + edad + " Peso: " + peso + " Estatura: " + estatura);
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void setEstatura(double estatura) {
        this.estatura = estatura;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public double getPeso() {
        return peso;
    }

    public double getEstatura() {
        return estatura;
    }
    
    
    
    public String IMC(){
        String estado = ""; //bajo, normal y sobrepeso
        double IMC = peso / (estatura*estatura);
        
        estado = (IMC < 20)? "bajo": (IMC <= 25) ? "normal" : "sobrepeso";
        return estado;
    }
    
    public boolean mayor(int age){
        return (edad > age);
    }
    
    public boolean PersonaMenor(Persona Ob){
        return (edad < Ob.edad);
    }
}
