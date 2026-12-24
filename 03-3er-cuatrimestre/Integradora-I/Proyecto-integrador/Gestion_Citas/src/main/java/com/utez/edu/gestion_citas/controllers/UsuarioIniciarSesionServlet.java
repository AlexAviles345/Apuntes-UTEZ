package com.utez.edu.gestion_citas.controllers;

import com.utez.edu.gestion_citas.dao.UsuarioDAO;
import com.utez.edu.gestion_citas.models.UsuarioBean;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet(name = "userLoginServlet", value = "/user-login")
public class UsuarioIniciarSesionServlet extends HttpServlet {
    private UsuarioDAO usuarioDAO;

    public void init() {
        usuarioDAO = new UsuarioDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String correo = request.getParameter("email");
        String contrasena = request.getParameter("password");

        try {
            UsuarioBean user = usuarioDAO.getUserByEmailAndPassword(correo, contrasena);
            if (user != null) {
                // Usuario autenticado correctamente
                HttpSession session = request.getSession();
                session.setAttribute("user", user);
                response.sendRedirect(request.getContextPath() + "/user-profile"); // Redirigir a la página de perfil del usuario
            } else {
                // Autenticación fallida
                response.sendRedirect(request.getContextPath() + "/index.jsp?error=true"); // Redirigir al inicio
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new ServletException("Error en la autenticación del usuario", e);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String correo = request.getParameter("username");
        String contrasena = request.getParameter("password");

        try {
            UsuarioBean user = usuarioDAO.getUserByEmailAndPassword(correo, contrasena);
            if (user != null && !(user.getTipo_usuario().equalsIgnoreCase("personal") && user.getEstado() == 0)) {
                // Usuario autenticado correctamente
                HttpSession session = request.getSession();
                session.setAttribute("user", user);
                response.sendRedirect(request.getContextPath() + "/user-profile"); // Redirigir a la página de perfil del usuario
            } else {
                // Autenticación fallida
                response.sendRedirect(request.getContextPath() + "/index.jsp?error=true"); // Redirigir al inicio
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new ServletException("Error en la autenticación del usuario", e);
        }
    }
}
