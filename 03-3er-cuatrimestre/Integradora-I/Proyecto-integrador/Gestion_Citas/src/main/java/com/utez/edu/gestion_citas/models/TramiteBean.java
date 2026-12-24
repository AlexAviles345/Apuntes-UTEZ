package com.utez.edu.gestion_citas.models;

import java.util.ArrayList;
import java.util.List;

public class TramiteBean {
    private int id_tramite;
    private String tipo_tramite;
    private List<String> documentos_requeridos;
    private List<Integer> id_documentos_requeridos;

    public TramiteBean() {  }

    public TramiteBean(int id_tramite, String tipo_tramite, List<Integer> id_documentos_requeridos, List<String> documentos_requeridos) {
        this.id_tramite = id_tramite;
        this.tipo_tramite = tipo_tramite;
        this.documentos_requeridos = documentos_requeridos;
        this.id_documentos_requeridos = id_documentos_requeridos;
    }

    public int getId_tramite() {
        return id_tramite;
    }

    public void setId_tramite(int id_tramite) {
        this.id_tramite = id_tramite;
    }

    public String getTipo_tramite() {
        return tipo_tramite;
    }

    public void setTipo_tramite(String tipo_tramite) {
        this.tipo_tramite = tipo_tramite;
    }

    public List<Integer> getId_documentos_requeridos() {
        return id_documentos_requeridos;
    }

    public void setId_documentos_requeridos(List<Integer> id_documentos_requeridos) {
        this.id_documentos_requeridos = id_documentos_requeridos;
    }

    public List<String> getDocumentos_requeridos() {
        return documentos_requeridos;
    }

    public void setDocumentos_requeridos(List<String> documentos_requeridos) {
        this.documentos_requeridos = documentos_requeridos;
    }

    public void setDocumento_requerido(int id_documento_requerido, String documento_requerido) {
        if(this.documentos_requeridos == null || this.id_documentos_requeridos == null){
            this.id_documentos_requeridos = new ArrayList<Integer>();
            this.documentos_requeridos = new ArrayList<String>();
        }
        this.id_documentos_requeridos.add(id_documento_requerido);
        this.documentos_requeridos.add(documento_requerido);
    }

}
