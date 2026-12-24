package com.utez.edu.gestion_citas.controllers;

import com.utez.edu.gestion_citas.dao.UsuarioDAO;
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

@WebServlet(name = "usuarioRecuperarCuenta2Servlet", value = "/recover-account-2")
public class UsuarioRecuperarCuenta2Servlet extends HttpServlet {
    // Este servlet muestra la pantalla de ingresar el codigo de verificacion

    private UsuarioDAO usuarioDAO;

    public void init() {
        usuarioDAO = new UsuarioDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession sessionApoyo = request.getSession(false); // Obtener la sesión que sirve para llevar los datos del usuario

        if (sessionApoyo != null && sessionApoyo.getAttribute("usuarioApoyo") != null) {

            // Usuario autenticado
            UsuarioBean user = (UsuarioBean) sessionApoyo.getAttribute("usuarioApoyo");
            request.setAttribute("usuarioApoyo", user);
            request.getRequestDispatcher("views/codigoSeguridad.jsp").forward(request, response);

        } else {
            // Si no hay sesión de usuario, redirigir al formulario de login
            response.sendRedirect("index.jsp");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession sessionApoyo = request.getSession(false);

        // Se obtiene el codigo de verificacion ingresado
        int code = Integer.parseInt(request.getParameter("code"));

        try {
            UsuarioBean user = (UsuarioBean) sessionApoyo.getAttribute("usuarioApoyo");

            if (usuarioDAO.comprobarCodigoRecuperacion(user.getId_usuario(), code)) {
                sessionApoyo.setAttribute("user", user);

                response.sendRedirect(request.getContextPath() + "/recover-account-3"); // Redirigir a la página de ingresar el codigo de verficacion

            } else {
                // Comprobacion del correo fallido
                response.sendRedirect(request.getContextPath() + "/recover-account-2?error=true"); // Redirigir la misma pagina con error
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new ServletException("Error en la autenticación del usuario", e);
        }
    }
}
