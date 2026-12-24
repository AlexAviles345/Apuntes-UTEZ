package com.utez.edu.gestion_citas.controllers;

import com.utez.edu.gestion_citas.dao.UsuarioDAO;
import com.utez.edu.gestion_citas.models.UsuarioBean;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet(name = "usuarioRecuperarCuenta3Servlet", value = "/recover-account-3")
public class UsuarioRecuperarCuenta3Servlet extends HttpServlet {

    private UsuarioDAO usuarioDAO;

    public void init() {
        usuarioDAO = new UsuarioDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession sessionApoyo = request.getSession(false); // Obtener la sesión que sirve para llevar los datos del usuario

        if (sessionApoyo != null && sessionApoyo.getAttribute("usuarioApoyo") != null) {

            request.getRequestDispatcher("views/recuperarContraseñaOlvidada.jsp").forward(request, response);

        } else {
            // Si no hay sesión de usuario, redirigir al formulario de login
            response.sendRedirect("index.jsp");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession sessionApoyo = request.getSession(false);

        //Se obtiene la nueva contraseña en formato normal
        String contraseña_nueva = request.getParameter("contraseña_nueva1");


        try {
            UsuarioBean user = (UsuarioBean) sessionApoyo.getAttribute("usuarioApoyo");

            if (user != null) {
                // Se encripta la nueva contraseña y se le asigna al usuario de la sesion improvisada
                String contraseña_nueva_encriptada = user.convertirSHA256(contraseña_nueva);

                // Ahora se actualiza la contraseña en la base de datos
                usuarioDAO.actualizarContraseñaUsuario(user.getId_usuario(), contraseña_nueva_encriptada);

                // Invalidar la sesion que sirvio para la cuenta del usuario
                if (sessionApoyo != null) {
                    System.out.println("Se elimina la sesion que sirvio para recuperar la cuenta del usuario");
                    sessionApoyo.invalidate(); // Invalidar la sesión actual
                }

                // Se inicia sesion con la nueva contraseña
                response.sendRedirect(request.getContextPath() + "/user-login?email=" + user.getCorreo_electronico() + "&password=" + contraseña_nueva);
            } else {
                // Comprobacion del correo fallido
                response.sendRedirect(request.getContextPath() + "/views/ingresarCorreo.jsp?error=true"); // Redirigir la misma pagina con error
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new ServletException("Error en la autenticación del usuario", e);
        }
    }
}
