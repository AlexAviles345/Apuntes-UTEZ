package com.utez.edu.gestion_citas.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet(name = "UsuarioCerrarSesionServlet", value = "/logout")
public class UsuarioCerrarSesionServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false); // Obtener la sesión actual, no crear una nueva si no existe

        if (session != null) {
            session.invalidate(); // Invalidar la sesión actual
        }

        response.sendRedirect(request.getContextPath() + "/index.jsp"); // Redirigir al usuario al formulario de login
    }

}
