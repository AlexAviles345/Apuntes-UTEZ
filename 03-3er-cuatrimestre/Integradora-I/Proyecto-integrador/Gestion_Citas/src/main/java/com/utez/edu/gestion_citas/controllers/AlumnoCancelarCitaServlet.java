package com.utez.edu.gestion_citas.controllers;

import com.utez.edu.gestion_citas.dao.CitaDAO;
import com.utez.edu.gestion_citas.dao.VentanillaDAO;
import com.utez.edu.gestion_citas.models.UsuarioBean;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet(name = "alumnoCancelarCitaServlet", value = "/cancel-appointment")
public class AlumnoCancelarCitaServlet extends HttpServlet {
    private CitaDAO citaDAO;
    private VentanillaDAO ventanillaDAO;

    public void init() {
        citaDAO = new CitaDAO();
        ventanillaDAO = new VentanillaDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false); // Obtener la sesión actual, no crear una nueva si no existe

        if (session != null && session.getAttribute("user") != null) {
            // Usuario autenticado, mostrar las citas pendientes
            UsuarioBean user = (UsuarioBean) session.getAttribute("user");
            request.setAttribute("user", user);

            try {
                // Se obtiene el id guardado en el input de tipo hidden
                String idCitaLetra = request.getParameter("id_cita");
                int idCita = Integer.parseInt(idCitaLetra);
                citaDAO.cancelarCita(idCita);
                // Se redirige a la misma pestaña
                response.sendRedirect("pending-appointments");
            } catch (SQLException e) {
                e.printStackTrace();
            }

        } else {
            // Si no hay sesión de usuario, redirigir al formulario de login
            response.sendRedirect("index.jsp");
        }
    }
}
