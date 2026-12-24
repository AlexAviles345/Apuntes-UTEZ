package com.utez.edu.pruebaejemplo.models;

public class UsuarioBean {
    private int idusuario;
    private String nombre;
    private int edad;

    public UsuarioBean(){}

    public UsuarioBean(int idusuario, String nombre, int edad) {
        this.idusuario = idusuario;
        this.nombre = nombre;
        this.edad = edad;
    }

    public int getIdusuario() {
        return idusuario;
    }

    public void setIdusuario(int idusuario) {
        this.idusuario = idusuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
}
