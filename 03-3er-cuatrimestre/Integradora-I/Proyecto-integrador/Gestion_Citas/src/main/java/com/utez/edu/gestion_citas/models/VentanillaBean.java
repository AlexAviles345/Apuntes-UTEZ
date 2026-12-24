package com.utez.edu.gestion_citas.models;

public class VentanillaBean {

    private int numero_ventanilla;
    private String hora_inicio_servicio;
    private String hora_fin_servicio;
    private int id_administrador;
    private String nombre_administrador;

    public VentanillaBean() {   }

    public VentanillaBean(int numero_ventanilla, String hora_inicio_servicio,
                          String hora_fin_servicio, int id_administrador, String nombre_administrador) {
        this.numero_ventanilla = numero_ventanilla;
        this.hora_inicio_servicio = hora_inicio_servicio;
        this.hora_fin_servicio = hora_fin_servicio;
        this.id_administrador = id_administrador;
        this.nombre_administrador = nombre_administrador;
    }

    public VentanillaBean(int numero_ventanilla, String hora_inicio_servicio, String hora_fin_servicio,
                          int id_administrador) {
        this.numero_ventanilla = numero_ventanilla;
        this.hora_inicio_servicio = hora_inicio_servicio;
        this.hora_fin_servicio = hora_fin_servicio;
        this.id_administrador = id_administrador;
    }

    public int getNumero_ventanilla() {
        return numero_ventanilla;
    }

    public void setNumero_ventanilla(int numero_ventanilla) {
        this.numero_ventanilla = numero_ventanilla;
    }

    public String getHora_inicio_servicio() {
        return hora_inicio_servicio;
    }

    public void setHora_inicio_servicio(String hora_inicio_servicio) {
        this.hora_inicio_servicio = hora_inicio_servicio;
    }

    public String getHora_fin_servicio() {
        return hora_fin_servicio;
    }

    public void setHora_fin_servicio(String hora_fin_servicio) {
        this.hora_fin_servicio = hora_fin_servicio;
    }

    public int getId_administrador() {
        return id_administrador;
    }

    public void setId_administrador(int id_administrador) {
        this.id_administrador = id_administrador;
    }

    public String getNombre_administrador() {
        return nombre_administrador;
    }

    public void setNombre_administrador(String nombre_administrador) {
        this.nombre_administrador = nombre_administrador;
    }
}
