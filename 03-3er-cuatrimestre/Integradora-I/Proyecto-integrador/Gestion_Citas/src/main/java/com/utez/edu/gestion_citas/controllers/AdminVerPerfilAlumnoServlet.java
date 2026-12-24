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

@WebServlet(name = "adminVerPerfilAlumnoServlet", value = "/view-profile-student")
public class AdminVerPerfilAlumnoServlet extends HttpServlet {

    private UsuarioDAO usuarioDAO;

    public void init() {
        usuarioDAO = new UsuarioDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false); // Obtener la sesión actual, no crear una nueva si no existe

        if (session != null && session.getAttribute("user") != null) {
            // Usuario autenticado, mostrar el perfil
            UsuarioBean user = (UsuarioBean) session.getAttribute("user");
            request.setAttribute("user", user);

            try {
                // Se obtiene el id del empleado guardado en el input de tipo hidden
                int idAlumno = Integer.parseInt(request.getParameter("id_alumno"));
                UsuarioBean alumno = usuarioDAO.getAlumnoPerfil(idAlumno);

                // Se ponen los datos del alumno en el request
                request.setAttribute("alumno", alumno);

                // Se redirige a la misma pestaña
                request.getRequestDispatcher("views/Admin/perfilAlumno.jsp").forward(request, response);
            } catch (SQLException e) {
                e.printStackTrace();
            }

        } else {
            // Si no hay sesión de usuario, redirigir al formulario de login
            response.sendRedirect("index.jsp");
        }
    }

}
