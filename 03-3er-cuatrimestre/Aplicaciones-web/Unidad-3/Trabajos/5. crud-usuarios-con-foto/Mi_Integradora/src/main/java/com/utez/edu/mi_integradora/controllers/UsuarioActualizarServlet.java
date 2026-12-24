package com.utez.edu.mi_integradora.controllers;

import com.utez.edu.mi_integradora.dao.UsuarioDAO;
import com.utez.edu.mi_integradora.models.UsuarioBean;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@WebServlet(name = "UsuarioActualizarServlet", value = "/usuario-actualizar")
@MultipartConfig
public class UsuarioActualizarServlet extends HttpServlet {
    private UsuarioDAO usuarioDAO;

    //Para foto
    private static final String UPLOAD_DIR = "ImgPerfil";

    @Override
    public void init() throws ServletException {
        usuarioDAO = new UsuarioDAO();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //Para foto
        String applicationPath = req.getServletContext().getRealPath("");
        String uploadFilePath = applicationPath + File.separator + UPLOAD_DIR;

        //Para foto / crear directorio si no existe
        File uploadDir = new File(uploadFilePath);
        if(!uploadDir.exists()){
            uploadDir.mkdirs();
        }

        try{
            int idUsuario = Integer.parseInt(req.getParameter("idUsuario"));
            String nombre = req.getParameter("nombre");
            String correo = req.getParameter("correo");
            String contrasena = req.getParameter("contrasena");
            String rutaFotoExistente = req.getParameter("rutaFotoExistente");

            // Para foto / Obtener la parte del archivo del request
            Part fileParth = req.getPart("foto");
            String foto = rutaFotoExistente;

            if(fileParth != null && fileParth.getSize() > 0){
                String fileName = Paths.get(fileParth.getSubmittedFileName()).getFileName().toString();

                // Obtener Fecha y hora actual
                LocalDateTime now = LocalDateTime.now();
                // Definir el formato sin separadores
                DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
                // Formatear la fecha y la hora
                String fechaFormateada = now.format(formato);

                String newFotoPath = uploadFilePath + File.separator + fechaFormateada + fileName;

                // Guardar la foto
                try(InputStream inputStream = fileParth.getInputStream()){
                    Files.copy(inputStream, Paths.get(newFotoPath));
                }

                // Actualizar la ruta de la foto
                foto = UPLOAD_DIR + File.separator + fechaFormateada + fileName;
            }

            UsuarioBean usuario = new UsuarioBean(idUsuario, nombre, correo, contrasena, foto);
            if(usuarioDAO.updateUsuario(usuario)){
                resp.sendRedirect("usuario-lista");
            }
            else{
                System.out.println("No se pudo actualizar el usuario");
            }
        } catch (Exception e){
            e.printStackTrace();
        }

    }
}
