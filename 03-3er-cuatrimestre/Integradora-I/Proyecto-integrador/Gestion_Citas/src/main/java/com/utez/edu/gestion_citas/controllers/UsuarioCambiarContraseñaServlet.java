package com.utez.edu.gestion_citas.controllers;

import com.utez.edu.gestion_citas.dao.CitaDAO;
import com.utez.edu.gestion_citas.dao.DocumentoEstudianteDAO;
import com.utez.edu.gestion_citas.dao.TramiteDAO;
import com.utez.edu.gestion_citas.dao.UsuarioDAO;
import com.utez.edu.gestion_citas.models.CitaBean;
import com.utez.edu.gestion_citas.models.UsuarioBean;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "usuarioCambiarContraseña", value = "/change-password")
public class UsuarioCambiarContraseñaServlet extends HttpServlet {


    private UsuarioDAO usuarioDAO;

    private static final String UPLOAD_DIR = "Documento";

    public void init() {
        usuarioDAO = new UsuarioDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        RequestDispatcher rd = request.getRequestDispatcher("/views/cambiarContraseña.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false); // Obtener la sesión actual, no crear una nueva si no existe

        if (session != null && session.getAttribute("user") != null) {
            // Se obtiene el usuario de la sesion
            UsuarioBean user = (UsuarioBean) session.getAttribute("user");

            //Se obtiene el parametro de la antigua contraseña
            String contraAntigua = request.getParameter("contraseña_antigua");

            // Se comprueba que el usuario haya ingresado correctamente su contraseña para validar el cambio
            if (user.compararContraseñas(contraAntigua)) {
                //Se encripta la nueva contraseña con SHA256
                String contraNueva = user.convertirSHA256(request.getParameter("contraseña_nueva1"));
                user.setContraseña(contraNueva);

                // Se pone una alerta de la contraseña cambiada
                session.setAttribute("alerta", "contraseñaCambiada");

                // Se le pone la nueva contraseña a la sesion
                session.setAttribute("user", user);


                // Se actualiza la nueva contraseña en la base de datos
                try {
                    usuarioDAO.actualizarContraseñaUsuario(user.getId_usuario(), contraNueva);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }

                response.sendRedirect(request.getContextPath() + "/user-profile");
            } else {

                // Se pone una alerta de la contraseña cambiada
                session.setAttribute("alerta", "contraseñaAntiguaNoValida");

                request.getRequestDispatcher("/views/cambiarContraseña.jsp").forward(request, response);
            }

        } else {
            // Si no hay sesión de usuario, redirigir al formulario de login
            response.sendRedirect("index.jsp");
        }


    }
}