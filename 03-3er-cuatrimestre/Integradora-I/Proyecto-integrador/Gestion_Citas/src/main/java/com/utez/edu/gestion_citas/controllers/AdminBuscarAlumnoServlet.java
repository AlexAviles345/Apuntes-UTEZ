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
import java.util.List;

@WebServlet(name = "adminBuscarAlumnoServlet", value = "/search-student")
public class AdminBuscarAlumnoServlet extends HttpServlet {
    UsuarioDAO usuarioDAO;

    public void init() {
        usuarioDAO = new UsuarioDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false); // Obtener la sesión actual, no crear una nueva si no existe

        if (session != null && session.getAttribute("user") != null) {
            // Usuario autenticado, mostrar las citas pendientes
            UsuarioBean user = (UsuarioBean) session.getAttribute("user");
            request.setAttribute("user", user);

            String matriculaBuscada = request.getParameter("matricula_estudiante");

            //Aqui se carga la lista de citas
            List<UsuarioBean> listaAlumnos = usuarioDAO.getAlumnosBuscados(matriculaBuscada, "alumno");
            request.setAttribute("listaAlumnos", listaAlumnos);

            //Se obtiene el parametro para recibir notificaciones y se pone en el request
            request.setAttribute("matriculaBuscada", matriculaBuscada);

            request.getRequestDispatcher("views/Admin/gestionDeAlumnos.jsp").forward(request, response);
        } else {
            // Si no hay sesión de usuario, redirigir al formulario de login
            response.sendRedirect("index.jsp");
        }
    }
}
