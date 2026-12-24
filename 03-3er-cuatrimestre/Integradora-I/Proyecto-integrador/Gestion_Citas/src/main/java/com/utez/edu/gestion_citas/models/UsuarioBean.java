package com.utez.edu.gestion_citas.models;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Properties;
import java.util.Random;

// Librerias necesarias para el envio de correos
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.NoSuchProviderException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;


public class UsuarioBean {
    private int id_usuario;
    private String matricula;
    private String nombre;
    private String apellido_paterno;
    private String apellido_materno;
    private String nombre_completo;
    private int id_carrera;
    private String carrera;
    private int cuatrimestre;
    private String grupo;
    private String numero_telefono;
    private String correo_electronico;
    private String contraseña;
    private int id_tipo_usuario;
    private String tipo_usuario;
    private int estado;
    private int numero_ventanilla;
    private String fecha_creacion;

    // Este dato es para en caso de el usuario sea personal
    private String hora_descanso_personal;

    // Estos datos son para el codigo de verificacion para recuperar su cuenta
    private int id_codigo_verificacion;
    private String fecha_codigo_verficacion;
    private int codigo_verificacion;

    // Datos necesarios para el envio de correos
    private static final String emailFrom = System.getenv().getOrDefault("CORREO_USUARIO", "");
    private static final String passwordFrom = System.getenv().getOrDefault("CORREO_PASSWORD", "");
    private String emailTo;
    private String subject;
    private String content;

    private Properties mProperties;
    private Session mSession;
    private MimeMessage mCorreo;

    //Formato para hora de SQL
    SimpleDateFormat formatoHora = new SimpleDateFormat("HH:mm:ss");



    public UsuarioBean(){}

    public UsuarioBean(int id_usuario, String matricula, String nombre, String apellido_paterno,
                       String apellido_materno, int id_carrera, String carrera, int cuatrimestre,
                       String grupo, String numero_telefono, String correo_electronico, String contraseña,
                       int id_tipo_usuario, String tipo_usuario, int estado, String fecha_creacion) {
        this.id_usuario = id_usuario;
        this.matricula = matricula;
        this.nombre = nombre;
        this.apellido_paterno = apellido_paterno;
        this.apellido_materno = apellido_materno;
        this.id_carrera = id_carrera;
        this.carrera = carrera;
        this.cuatrimestre = cuatrimestre;
        this.grupo = grupo;
        this.numero_telefono = numero_telefono;
        this.correo_electronico = correo_electronico;
        this.contraseña = contraseña;
        this.id_tipo_usuario = id_tipo_usuario;
        this.tipo_usuario = tipo_usuario;
        this.estado = estado;
        this.fecha_creacion = fecha_creacion;
        crearNombreCompleto();
    }

    public UsuarioBean(int id_usuario, String matricula, String nombre,
                       String apellido_paterno, String apellido_materno, String carrera,
                       int cuatrimestre, String grupo, String numero_telefono, String correo_electronico,
                       String contraseña, String tipo_usuario, int estado, String fecha_creacion) {
        this.id_usuario = id_usuario;
        this.matricula = matricula;
        this.nombre = nombre;
        this.apellido_paterno = apellido_paterno;
        this.apellido_materno = apellido_materno;
        this.carrera = carrera;
        this.cuatrimestre = cuatrimestre;
        this.grupo = grupo;
        this.numero_telefono = numero_telefono;
        this.correo_electronico = correo_electronico;
        this.contraseña = contraseña;
        this.tipo_usuario = tipo_usuario;
        this.estado = estado;
        this.fecha_creacion = fecha_creacion;
        crearNombreCompleto();
    }

    public UsuarioBean(String matricula, String nombre,
                       String apellido_paterno, String apellido_materno, int carrera,
                       int cuatrimestre, String grupo, String correo_electronico,
                       String contraseña, String tipo_usuario) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.apellido_paterno = apellido_paterno;
        this.apellido_materno = apellido_materno;
        this.id_carrera = carrera;
        this.cuatrimestre = cuatrimestre;
        this.grupo = grupo;
        this.correo_electronico = correo_electronico;
        this.contraseña = contraseña;
        this.tipo_usuario = tipo_usuario;
        crearNombreCompleto();
    }

    // Este constructor se utiliza cuando se construye la lista con todos los empleados
    public UsuarioBean(int id_usuario, String nombre, String apellido_paterno,
                       String apellido_materno, int numero_ventanilla) {
        this.id_usuario = id_usuario;
        this.nombre = nombre;
        this.apellido_paterno = apellido_paterno;
        this.apellido_materno = apellido_materno;
        this.numero_ventanilla = numero_ventanilla;
        crearNombreCompleto();
    }

    public UsuarioBean(int id_usuario, String nombre, String apellido_paterno, String apellido_materno,
                       String matricula, int cuatrimestre, String grupo, String correo_electronico,
                       int estado, String carrera) {
        this.id_usuario = id_usuario;
        this.nombre = nombre;
        this.apellido_paterno = apellido_paterno;
        this.apellido_materno = apellido_materno;
        this.matricula = matricula;
        this.cuatrimestre = cuatrimestre;
        this.grupo = grupo;
        this.correo_electronico = correo_electronico;
        this.estado = estado;
        this.carrera = carrera;
        crearNombreCompleto();
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido_paterno() {
        return apellido_paterno;
    }

    public void setApellido_paterno(String apellido_paterno) {
        this.apellido_paterno = apellido_paterno;
    }

    public String getApellido_materno() {
        return apellido_materno;
    }

    public void setApellido_materno(String apellido_materno) {
        this.apellido_materno = apellido_materno;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public int getCuatrimestre() {
        return cuatrimestre;
    }

    public void setCuatrimestre(int cuatrimestre) {
        this.cuatrimestre = cuatrimestre;
    }

    public String getGrupo() {
        return grupo;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }

    public String getNumero_telefono() {
        return numero_telefono;
    }

    public void setNumero_telefono(String numero_telefono) {
        this.numero_telefono = numero_telefono;
    }

    public String getCorreo_electronico() {
        return correo_electronico;
    }

    public void setCorreo_electronico(String correo_electronico) {
        this.correo_electronico = correo_electronico;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public String getTipo_usuario() {
        return tipo_usuario;
    }

    public void setTipo_usuario(String tipo_usuario) {
        this.tipo_usuario = tipo_usuario;
    }

    public int getId_carrera() {
        return id_carrera;
    }

    public void setId_carrera(int id_carrera) {
        this.id_carrera = id_carrera;
    }

    public int getId_tipo_usuario() {
        return id_tipo_usuario;
    }

    public void setId_tipo_usuario(int id_tipo_usuario) {
        this.id_tipo_usuario = id_tipo_usuario;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public int getNumero_Ventanilla() {
        return numero_ventanilla;
    }

    public void setNumero_Ventanilla(int numero_ventanilla) {
        this.numero_ventanilla = numero_ventanilla;
    }

    public int getId_codigo_verificacion() {
        return id_codigo_verificacion;
    }

    public void setId_codigo_verificacion(int id_codigo_verificacion) {
        this.id_codigo_verificacion = id_codigo_verificacion;
    }

    public String getFecha_codigo_verficacion() {
        return fecha_codigo_verficacion;
    }

    public void setFecha_codigo_verficacion(String fecha_codigo_verficacion) {
        this.fecha_codigo_verficacion = fecha_codigo_verficacion;
    }

    public String getFecha_creacion() {
        return fecha_creacion;
    }

    public void setFecha_creacion(String fecha_creacion) {
        this.fecha_creacion = fecha_creacion;
    }

    public int getCodigo_verificacion() {
        return codigo_verificacion;
    }

    public void setCodigo_verificacion(int codigo_verificacion) {
        this.codigo_verificacion = codigo_verificacion;
    }

    public String getHora_descanso_personal() {
        return hora_descanso_personal;
    }

    public void setHora_descanso_personal(String hora_descanso_personal) {
        this.hora_descanso_personal = hora_descanso_personal;
    }

    public void crearNombreCompleto(){
        this.nombre_completo = this.nombre + " " + this.apellido_paterno;
        if(this.apellido_materno != null){
            if(!this.apellido_materno.equals("")){
                this.nombre_completo += " " + this.apellido_materno;
            }
        }
    }

    public static String crearNombreCompletoEst(String nombre, String apellido_paterno, String apellido_materno){
        String nombreCompleto = nombre + " " + apellido_paterno;
        if(apellido_materno != null){
            if(!apellido_materno.equals("")){
                nombreCompleto += " " + apellido_materno;
            }
        }
        return nombreCompleto;
    }

    public String getNombreCompleto() {
        return nombre_completo;
    }

    //Convierte la hora al formato correspondiente y la devuelve como sql
    public java.sql.Time getHora_descanso_personalSQL() throws ParseException {
        java.util.Date horaFormato = formatoHora.parse(this.hora_descanso_personal);
        java.sql.Time horaSQL = new java.sql.Time(horaFormato.getTime());
        return horaSQL;
    }

    public boolean compararContraseñas(String contraseñaNormal){

        boolean validada = false;

        String contraseñaEcriptada = convertirSHA256(contraseñaNormal);

        if(contraseñaEcriptada.equalsIgnoreCase(this.contraseña)){
            validada = true;
        }

        return validada;
    }

    public String convertirSHA256(String texto){
        String textoEncriptado;
        try {
            //Se especifica el formato en el cual estara encriptado el texto
            MessageDigest sha256 = MessageDigest.getInstance("SHA-256");

            //  Se almacenan los bytes de la cadena de texto
            byte [] digest = sha256.digest(texto.getBytes());

            StringBuilder hexString = new StringBuilder();

            // Se va recorriendo todo el arreglo para convertirlo en una cadena cifrada
            for(byte b : digest){
                hexString.append(String.format("%02X", b));
            }

            //Se termina de encriptar el texto
            textoEncriptado = hexString.toString().toLowerCase();

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }

        return textoEncriptado;
    }

    public int generarCodigoVerficacion(){
        Random rand = new Random();

        //Genera un numero de 6 digitos entre 100,000 y 999,999
        int numRandom = rand.nextInt(900000) + 100000;

        return numRandom;
    }

    public void createEmail( String asuntoCorreo, String contenido  ) {
        emailTo = getCorreo_electronico();
        subject = asuntoCorreo;
        content = contenido;

        // Simple mail transfer protocol
        mProperties = new Properties();
        mProperties.put("mail.smtp.host", "smtp.gmail.com");
        mProperties.put("mail.smtp.ssl.trust", "smtp.gmail.com");
        mProperties.setProperty("mail.smtp.starttls.enable", "true");
        mProperties.setProperty("mail.smtp.port", "587");
        mProperties.setProperty("mail.smtp.user",emailFrom);
        mProperties.setProperty("mail.smtp.ssl.protocols", "TLSv1.2");
        mProperties.setProperty("mail.smtp.auth", "true");

        mSession = Session.getDefaultInstance(mProperties);


        try {
            mCorreo = new MimeMessage(mSession);
            mCorreo.setFrom(new InternetAddress(emailFrom));
            mCorreo.setRecipient(Message.RecipientType.TO, new InternetAddress(emailTo));
            mCorreo.setSubject(subject);
            mCorreo.setText(content, "ISO-8859-1", "html");


        } catch (AddressException ex) {
            Logger.getLogger(UsuarioBean.class.getName()).log(Level.SEVERE, null, ex);
        } catch (MessagingException ex) {
            Logger.getLogger(UsuarioBean.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void sendEmail() {
        try {
            Transport mTransport = mSession.getTransport("smtp");
            mTransport.connect(emailFrom, passwordFrom);
            mTransport.sendMessage(mCorreo, mCorreo.getRecipients(Message.RecipientType.TO));
            mTransport.close();

        } catch (NoSuchProviderException ex) {
            Logger.getLogger(UsuarioBean.class.getName()).log(Level.SEVERE, null, ex);
        } catch (MessagingException ex) {
            Logger.getLogger(UsuarioBean.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public String generarTextoCorreo(List<String> informacion, String rutaArchivo){
        // Se extrae la información del txt seleccionado
        String correo = "";
        File archivoTexto = new File(rutaArchivo);

        try (BufferedReader docTxt = new BufferedReader(new FileReader(archivoTexto))) {

            String line;
            int numInfo = 0;
            while ((line = docTxt.readLine()) != null) {

                // Por cada linea que se recorra, se agrega al string
                while(line.indexOf("${parametro}") > 0){
                    line = line.replace("${parametro}", informacion.get(numInfo));
                    numInfo++;
                }
                correo += line + "\n";

            }

        } catch (IOException ex) {
            Logger.getLogger(UsuarioBean.class.getName()).log(Level.SEVERE, null, ex);
        }

        return correo;
    }


}
