package com.utez.edu.gestion_citas.controllers;

import com.utez.edu.gestion_citas.dao.CitaDAO;
import com.utez.edu.gestion_citas.dao.DocumentoEstudianteDAO;
import com.utez.edu.gestion_citas.dao.VentanillaDAO;
import com.utez.edu.gestion_citas.models.CitaBean;
import com.utez.edu.gestion_citas.models.DocumentoEstudianteBean;
import com.utez.edu.gestion_citas.models.UsuarioBean;
import com.utez.edu.gestion_citas.models.VentanillaBean;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@WebServlet(name = "alumnoCitaPendienteServlet", value = "/pending-appointment")
@MultipartConfig
public class AlumnoCitaPendienteServlet extends HttpServlet {
    private CitaDAO citaDAO;
    private VentanillaDAO ventanillaDAO;
    private DocumentoEstudianteDAO documentosDAO;

    private static final String UPLOAD_DIR ="Documento";

    public void init() {
        citaDAO = new CitaDAO();
        ventanillaDAO = new VentanillaDAO();
        documentosDAO = new DocumentoEstudianteDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false); // Obtener la sesión actual, no crear una nueva si no existe

        if (session != null && session.getAttribute("user") != null) {
            // Usuario autenticado, mostrar las citas pendientes
            UsuarioBean user = (UsuarioBean) session.getAttribute("user");
            request.setAttribute("user", user);

            // Se obtiene el id guardado en el input de tipo hidden
            int idCita = Integer.parseInt(request.getParameter("id_cita"));

            //Aqui se muestra la cita correspondiente
            CitaBean citaPendiente = citaDAO.getCitaEspecifica(idCita);
            request.setAttribute("citaPendiente", citaPendiente);

            //Aqui se carga la ventanilla a la que le toca ir al usuario
            VentanillaBean ventanillaCorrespondiente = ventanillaDAO.getVentanillaCita(citaPendiente.getNumero_ventanilla());
            request.setAttribute("ventanillaCorrespondiente", ventanillaCorrespondiente);

            request.getRequestDispatcher("views/Alumno/citaPendiente.jsp").forward(request, response);
        } else {
            // Si no hay sesión de usuario, redirigir al formulario de login
            response.sendRedirect("index.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Variables que verifican si se adjuntaron documentos o voucher o ninguno
        boolean docs = false, voucher = false;
        int id_cita = Integer.parseInt(request.getParameter("id_cita"));


        // SE AGREGA LOS DOCUMENTOS DEL ESTUDIANTE AL PROYECTO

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
                            relativePath, id_cita);
                    documentosDAO.insertNewDocument(documento);
                    docs = true;

                }
                // AQUI TOMA EL VOUCHER DEL ALUMNO
                else if(filePart.getName().equals("voucher_up")) {
                    String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

                    LocalDateTime now = LocalDateTime.now();
                    DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
                    String formatDate = now.format(formato);

                    String relativePath = UPLOAD_DIR + File.separator + formatDate + fileName;
                    String absolutePath = uploadFilePath + File.separator + formatDate + fileName;

                    try (InputStream in = filePart.getInputStream()) {
                        Files.copy(in, Paths.get(absolutePath));
                    }

                    DocumentoEstudianteBean documento = new DocumentoEstudianteBean(1, fileName,
                            relativePath, id_cita);
                    documentosDAO.insertNewDocument(documento);
                    voucher = true;
                }
            }
            citaDAO.nuevosDocumentosAdjuntados(id_cita, docs, voucher);

            response.sendRedirect("pending-appointments");

        }
        catch(Exception e){
            e.printStackTrace();
        }


    }
}
