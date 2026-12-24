package com.utez.edu.gestion_citas.models;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class CitaBean {

    private int id_cita;
    private int id_usuario;
    private String fecha_creacion_cita;
    private int numero_ventanilla;
    private String fecha_cita;
    private String hora_cita;
    private int id_tipo_tramite;
    private String tipo_tramite;
    private int id_estatus_cita;
    private String estatus_cita;
    private int id_estatus_documentos;
    private String estatus_documentos;
    private String observacion;
    private int id_pago_cita;
    private String estatus_pago_cita;

    //Estos datos solo se ocupan cuanto se va a construir el calendario
    private String hora_inicio_servicio;
    private String hora_fin_servicio;

    // Este dato solo se ocupa cuando se va a ver los detalles de la cita
    private String nombreEstudiante;
    private String matriculaEstudiante;

    //Formatos para las fechas
    SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyy-MM-dd");
    SimpleDateFormat formatoHora = new SimpleDateFormat("HH:mm");

    public CitaBean() {    }

    public CitaBean(int id_cita, int id_usuario, int numero_ventanilla,
                    String fecha_creacion_cita, String fecha_cita, String hora_cita,
                    int id_tipo_tramite, String tipo_tramite, String estatus_documento,
                    int id_estatus_cita, String estatus_cita, String estatus_pago) {
        this.id_cita = id_cita;
        this.id_usuario = id_usuario;
        this.numero_ventanilla = numero_ventanilla;
        this.fecha_creacion_cita = fecha_creacion_cita;
        this.fecha_cita = fecha_cita;
        this.hora_cita = hora_cita;
        this.id_tipo_tramite = id_tipo_tramite;
        this.tipo_tramite = tipo_tramite;
        this.estatus_documentos = estatus_documento;
        this.id_estatus_cita = id_estatus_cita;
        this.estatus_cita = estatus_cita;
        this.estatus_pago_cita = transformarEstadoDocumentos(estatus_pago);
    }

    // Este es el constructor que se ocupa para crear el calendario que se le mostrara al usuario
    public CitaBean(int id_cita, String fecha_cita, String hora_cita, int numero_ventanilla, String hora_inicio_servicio, String hora_fin_servicio, int id_estatus_cita, String estatus_cita) {
        this.id_cita = id_cita;
        this.fecha_cita = fecha_cita;
        this.hora_cita = hora_cita;
        this.numero_ventanilla = numero_ventanilla;
        this.hora_inicio_servicio = hora_inicio_servicio;
        this.hora_fin_servicio = hora_fin_servicio;
        this.id_estatus_cita = id_estatus_cita;
        this.estatus_cita = estatus_cita;
    }

    // Es constructor se usa cuando se crea una cita a la vez que se le cargan documentos
    public CitaBean(int id_tipo_tramite, int id_usuario,
                    int numero_ventanilla, String fecha_cita, String hora_cita) {
        this.id_tipo_tramite = id_tipo_tramite;
        this.id_usuario = id_usuario;
        this.numero_ventanilla = numero_ventanilla;
        this.fecha_cita = fecha_cita;
        this.hora_cita = hora_cita;
    }

    // Este constructor se ocupa cuando se va a crear el historial de citas
    public CitaBean(String fecha_cita, String hora_cita,
                    String tipo_tramite, String estatus_cita) {
        this.fecha_cita = fecha_cita;
        this.hora_cita = hora_cita;
        this.tipo_tramite = tipo_tramite;
        this.estatus_cita = estatus_cita;
    }

    public CitaBean(int id_cita, String fecha_cita, String hora_cita, String tipo_tramite,
                    String estatus_cita, int id_pago_cita, String estatus_documentos, String estatus_pago_cita) {
        this.id_cita = id_cita;
        this.fecha_cita = fecha_cita;
        this.hora_cita = hora_cita;
        this.tipo_tramite = tipo_tramite;
        this.estatus_cita = estatus_cita;
        this.id_pago_cita = id_pago_cita;
        this.estatus_documentos = estatus_documentos;
        this.estatus_pago_cita = transformarEstadoDocumentos(estatus_pago_cita);
    }

    public int getId_cita() {
        return id_cita;
    }

    public void setId_cita(int id_cita) {
        this.id_cita = id_cita;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getFecha_cita() {
        return fecha_cita;
    }

    public void setFecha_cita(String fecha_cita) {
        this.fecha_cita = fecha_cita;
    }

    public String getHora_cita() {
        return hora_cita;
    }

    public void setHora_cita(String hora_cita) {
        this.hora_cita = hora_cita;
    }

    public int getId_tipo_tramite() {
        return id_tipo_tramite;
    }

    public void setId_tipo_tramite(int id_tipo_tramite) {
        this.id_tipo_tramite = id_tipo_tramite;
    }

    public String getTipo_tramite() {
        return tipo_tramite;
    }

    public void setTipo_tramite(String tipo_tramite) {
        this.tipo_tramite = tipo_tramite;
    }

    public int getId_estatus_cita() {
        return id_estatus_cita;
    }

    public void setId_estatus_cita(int id_estatus_cita) {
        this.id_estatus_cita= id_estatus_cita;
    }

    public void setEstatus_cita(String estatus_cita) {
        this.estatus_cita = estatus_cita;
    }

    public String getEstatus_cita() {
        return estatus_cita;
    }

    public String getFecha_creacion_cita() {
        return fecha_creacion_cita;
    }

    public void setFecha_creacion_cita(String fecha_creacion_cita) {
        this.fecha_creacion_cita = fecha_creacion_cita;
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

    public int getId_estatus_documentos() {
        return id_estatus_documentos;
    }

    public void setId_estatus_documentos(int id_estatus_documentos) {
        this.id_estatus_documentos = id_estatus_documentos;
    }

    public String getEstatus_documentos() {
        return estatus_documentos;
    }

    public void setEstatus_documentos(String estatus_documentos) {
        this.estatus_documentos = estatus_documentos;
    }

    public int getId_Pago_cita() {
        return id_pago_cita;
    }

    public void setId_Pago_cita(int pago_cita) {
        this.id_pago_cita = pago_cita;
    }

    public String getEstatus_pago_cita() {
        return estatus_pago_cita;
    }

    public void setEstatus_pago_cita(String estatus_pago_cita) {
        this.estatus_pago_cita = transformarEstadoDocumentos(estatus_pago_cita);
    }

    public String transformarEstadoDocumentos(String estado){
        if (estado.length() > 0) { // Asegúrate de que la cadena no esté vacía
            if(!estado.equalsIgnoreCase("Por revisar")){
                estado = estado.substring(0, estado.length() - 1);
            }
        }
        return estado;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

    public String getMatriculaEstudiante() {
        return matriculaEstudiante;
    }

    public void setMatriculaEstudiante(String matriculaEstudiante) {
        this.matriculaEstudiante = matriculaEstudiante;
    }

    //Convierte la fecha al formato correspondiente y la devuelve como sql
    public java.sql.Date getFecha_citaSQL() throws ParseException {
        java.util.Date fechaFormato = formatoFecha.parse(fecha_cita);
        java.sql.Date fechaSQL = new java.sql.Date(fechaFormato.getTime());
        return fechaSQL;
    }


    //Convierte la hora al formato correspondiente y la devuelve como sql
    public java.sql.Time getHora_citaSQL() throws ParseException {
        java.util.Date horaFormato = formatoHora.parse(this.hora_cita);
        java.sql.Time horaSQL = new java.sql.Time(horaFormato.getTime());
        return horaSQL;
    }
}
