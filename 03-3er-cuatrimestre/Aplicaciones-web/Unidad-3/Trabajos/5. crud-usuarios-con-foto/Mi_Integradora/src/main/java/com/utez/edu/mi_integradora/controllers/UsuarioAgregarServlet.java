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

@WebServlet(name="UsuarioAgregarServlet", value ="/usuario-agregar")
@MultipartConfig
public class UsuarioAgregarServlet extends HttpServlet {
    UsuarioDAO usuarioDAO;

    //Para la foto
    private static final String UPLOAD_DIR ="imgPefil";

    @Override
    public void init() throws ServletException {
        usuarioDAO = new UsuarioDAO();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //para la foto
        String applicationPath = req.getServletContext().getRealPath("");
        String uploadFilePath = applicationPath + UPLOAD_DIR;

        //para la foto / crear el directorio si no existe
        File uploadDir = new File(uploadFilePath);
        if (!uploadDir.exists()){
            uploadDir.mkdirs();

        }
        try{
            String nombre = req.getParameter("nombre");
            String correo = req.getParameter("correo");
            String contrasena = req.getParameter("contrasena");

            //para la foto / obtener la parte del archivo desde el request
            Part filepart = req.getPart("foto");
            String fileName = Paths.get(filepart.getSubmittedFileName()).getFileName().toString();

            //Obtener fecha y hora
            LocalDateTime now = LocalDateTime.now();
            //Definir formato sin separadores
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
            //Formatear fecha y hora
            String formatDate = now.format(formato);

            //Ruta relativa (para almacenar en base) y ruta absoluta (para guardar el archivo)
            String relativePath = UPLOAD_DIR + File.separator + formatDate + fileName;
            String absolutePath = uploadFilePath + File.separator + formatDate + fileName;


            //Para foto / guardar archivo
            try(InputStream in = filepart.getInputStream()){
                Files.copy(in, Paths.get(absolutePath));
            }

            UsuarioBean usuario = new UsuarioBean(nombre, correo, contrasena, relativePath);
            if (usuarioDAO.agregarUsuario(usuario)){
                // Se agrego al usuario
                resp.sendRedirect("usuario-lista");
            }
            else{
                System.out.println("Error al agregar el usuario");
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }

    }
}
