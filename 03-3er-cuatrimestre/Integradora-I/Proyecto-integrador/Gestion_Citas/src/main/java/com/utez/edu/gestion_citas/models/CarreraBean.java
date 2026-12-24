package com.utez.edu.gestion_citas.models;

public class CarreraBean {
    private int id_carrera;
    private String nombre_carrera;
    private String tipo_carrera;

    public CarreraBean(int id_carrera, String nombre_carrera, String tipo_carrera) {
        this.id_carrera = id_carrera;
        this.nombre_carrera = nombre_carrera;
        this.tipo_carrera = tipo_carrera;
    }

    public int getId_carrera() {
        return id_carrera;
    }

    public void setId_carrera(int id_carrera) {
        this.id_carrera = id_carrera;
    }

    public String getNombre_carrera() {
        return nombre_carrera;
    }

    public void setNombre_carrera(String nombre_carrera) {
        this.nombre_carrera = nombre_carrera;
    }

    public String getTipo_carrera() {
        return tipo_carrera;
    }

    public void setTipo_carrera(String tipo_carrera) {
        this.tipo_carrera = tipo_carrera;
    }
}
