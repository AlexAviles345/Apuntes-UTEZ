package com.utez.edu.gestion_citas.controllers;

import com.utez.edu.gestion_citas.dao.UsuarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet(name = "usuarioRedirigirPaginaPrincipalServlet", value = "/redirect-to-web-page")
public class UsuarioRedirigirPaginaPrincipalServlet extends HttpServlet {

    public void init() {
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession sessionApoyo = request.getSession(false); // Obtener la sesión que sirve para llevar los datos del usuario

        if (sessionApoyo != null && sessionApoyo.getAttribute("user") != null) {

            //request.getRequestDispatcher("views/recuperarContraseñaOlvidada.jsp").forward(request, response);
            response.sendRedirect(request.getContextPath() + "/user-profile");

        } else {
            // Si no hay sesión de usuario, redirigir al formulario de login
            response.sendRedirect("index.jsp");
        }
    }

}
