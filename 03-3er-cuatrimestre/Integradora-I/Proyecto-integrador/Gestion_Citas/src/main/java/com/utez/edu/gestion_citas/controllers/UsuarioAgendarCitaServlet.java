package com.utez.edu.gestion_citas.controllers;

import com.mysql.cj.x.protobuf.MysqlxCrud;
import com.utez.edu.gestion_citas.dao.CitaDAO;
import com.utez.edu.gestion_citas.dao.DocumentoEstudianteDAO;
import com.utez.edu.gestion_citas.dao.TramiteDAO;
import com.utez.edu.gestion_citas.models.CitaBean;
import com.utez.edu.gestion_citas.models.DocumentoEstudianteBean;
import com.utez.edu.gestion_citas.models.TramiteBean;
import com.utez.edu.gestion_citas.models.UsuarioBean;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@WebServlet( name = "UsuarioAgendarCita", value = "/schedule-appointment")
@MultipartConfig
public class UsuarioAgendarCitaServlet extends HttpServlet {
    private CitaDAO citaDAO;
    private TramiteDAO tramiteDAO;
    private DocumentoEstudianteDAO documentosDAO;

    private static final String UPLOAD_DIR ="Documento";

    public void init() {
        citaDAO = new CitaDAO();
        tramiteDAO = new TramiteDAO();
        documentosDAO = new DocumentoEstudianteDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false); // Obtener la sesión actual, no crear una nueva si no existe

        if (session != null && session.getAttribute("user") != null) {
            // Usuario autenticado, mostrar las citas pendientes
            UsuarioBean user = (UsuarioBean) session.getAttribute("user");
            request.setAttribute("user", user);

            // Se obtiene la lista de todos los tramites
            List<TramiteBean> listaTramites = tramiteDAO.getAllTramites();
            request.setAttribute("listaTramites", listaTramites);

            // Aqui se carga la lista de citas
            List<CitaBean> listaCitasEnProceso = citaDAO.getAllCitasEnProceso();
            request.setAttribute("listaCitasEnProceso", listaCitasEnProceso);

            request.getRequestDispatcher("views/Alumno/agendarCita.jsp").forward(request, response);
        } else {
            // Si no hay sesión de usuario, redirigir al formulario de login
            response.sendRedirect("index.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false); // Obtener la sesión actual, no crear una nueva si no existe

        LocalDateTime fechaActual = LocalDateTime.now();

        // Formatos
        DateTimeFormatter formatof = DateTimeFormatter.ofPattern("yyyy-MM-dd"); // Formato como viene la fecha
        DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm:ss"); // Formato como viene la hora


        // PRIMERO SE AGENDA LA CITA
        int id_tramite = Integer.parseInt(request.getParameter("procedure"));
        //Se obtiene las fechas y se convierte al respectivo formato
        String fecha_seleccionada = request.getParameter("fechaSelected");
        LocalDate fechaSeleccionadaDate = LocalDate.parse(fecha_seleccionada, formatof);
        String hora_seleccionada = request.getParameter("time");
        LocalTime horaSeleccionadaDate = LocalTime.parse(hora_seleccionada, formatoHora);

        int id_usuario = Integer.parseInt(request.getParameter("id_user"));
        int numero_ventanilla = Integer.parseInt(request.getParameter("ventanillaSelected"));


        CitaBean cita = new CitaBean(id_tramite, id_usuario, numero_ventanilla,
                fechaSeleccionadaDate + "", horaSeleccionadaDate + "");

        citaDAO.agendarCita(cita);



        // AHORA SE VUELVE A MANDAR A TRAER LOS DATOS DE LA CITA YA CREADA
        cita = citaDAO.getUltimaCitaAgendada(id_usuario);





        // POR ULTIMO, SE AGREGA EL DOCUMENTO DEL ESTUDIANTE AL PROYECTO

        // Se crean las primeras rutas
        String applicationPath = request.getServletContext().getRealPath("");
        String uploadFilePath = applicationPath + UPLOAD_DIR;

        //Se crea el directorio que guardara los documentos, si no existe
        File uploadDir = new File(uploadFilePath);
        if (!uploadDir.exists()){
            uploadDir.mkdirs();
        }

        try{
            for (Part filePart : request.getParts()) {
                if(filePart.getName().equals("documents_up")) {
                    String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

                    LocalDateTime now = LocalDateTime.now();
                    DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
                    String formatDate = now.format(formato);

                    String relativePath = UPLOAD_DIR + File.separator + formatDate + fileName;
                    String absolutePath = uploadFilePath + File.separator + formatDate + fileName;

                    try (InputStream in = filePart.getInputStream()) {
                        Files.copy(in, Paths.get(absolutePath));
                    }

                    DocumentoEstudianteBean documento = new DocumentoEstudianteBean(0, fileName,
                            relativePath, cita.getId_cita());
                    documentosDAO.insertNewDocument(documento);
                }
            }
            // Se pone una alerta de la cita agendada
            session.setAttribute("alerta", "citaAgendada");

            response.sendRedirect("user-profile");
        }
        catch(Exception e){
            e.printStackTrace();
        }


    }

}
