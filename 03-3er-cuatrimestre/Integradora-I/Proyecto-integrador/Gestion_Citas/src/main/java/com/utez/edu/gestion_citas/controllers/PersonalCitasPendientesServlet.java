package com.utez.edu.gestion_citas.controllers;

import com.utez.edu.gestion_citas.dao.CitaDAO;
import com.utez.edu.gestion_citas.dao.UsuarioDAO;
import com.utez.edu.gestion_citas.models.CitaBean;
import com.utez.edu.gestion_citas.models.UsuarioBean;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet( name = "personalCitasPendientesServlet", value = "/pending-appointments-personnel")
public class PersonalCitasPendientesServlet extends HttpServlet {

    private CitaDAO citaDAO;
    private UsuarioDAO usuarioDAO;

    public void init() {
        citaDAO = new CitaDAO();
        usuarioDAO = new UsuarioDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false); // Obtener la sesión actual, no crear una nueva si no existe

        if (session != null && session.getAttribute("user") != null) {
            // Usuario autenticado, mostrar las citas pendientes
            UsuarioBean user = (UsuarioBean) session.getAttribute("user");
            request.setAttribute("user", user);

            //Aqui se carga la lista de citas
            List<CitaBean> listaCitasPendientes = citaDAO.getAllCitasPendientesPersonal(user.getId_usuario(), "En proceso");
            request.setAttribute("listaCitasPendientes", listaCitasPendientes);

            request.getRequestDispatcher("views/Personal/citasPersonal.jsp").forward(request, response);

        } else {
            // Si no hay sesión de usuario, redirigir al formulario de login
            response.sendRedirect("index.jsp");
        }
    }

}
