package com.utez.edu.gestion_citas.models;

public class DocumentoEstudianteBean {
    private int id_documento;
    private int id_tipo_documento;
    private String nombre_documento;
    private String direccion_documento;
    private int id_cita;

    public DocumentoEstudianteBean() {  }

    public DocumentoEstudianteBean(int id_documento, int id_tipo_documento, String nombre_documento,
                                   String direccion_documento, int id_cita) {
        this.id_documento = id_documento;
        this.id_tipo_documento = id_tipo_documento;
        this.nombre_documento = nombre_documento;
        this.direccion_documento = direccion_documento;
        this.id_cita = id_cita;
    }

    public DocumentoEstudianteBean(int id_tipo_documento, String nombre_documento, String direccion_documento, int id_cita) {
        this.id_tipo_documento = id_tipo_documento;
        this.nombre_documento = nombre_documento;
        this.direccion_documento = direccion_documento;
        this.id_cita = id_cita;
    }

    public int getId_documento() {
        return id_documento;
    }

    public void setId_documento(int id_documento) {
        this.id_documento = id_documento;
    }

    public int getId_tipo_documento() {
        return id_tipo_documento;
    }

    public void setId_tipo_documento(int id_tipo_documento) {
        this.id_tipo_documento = id_tipo_documento;
    }

    public String getNombre_documento() {
        return nombre_documento;
    }

    public void setNombre_documento(String nombre_documento) {
        this.nombre_documento = nombre_documento;
    }

    public String getDireccion_documento() {
        return direccion_documento;
    }

    public void setDireccion_documento(String direccion_documento) {
        this.direccion_documento = direccion_documento;
    }

    public int getId_cita() {
        return id_cita;
    }

    public void setId_cita(int id_cita) {
        this.id_cita = id_cita;
    }

}
