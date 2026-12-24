package com.utez.edu.gestion_citas.controllers;

import com.utez.edu.gestion_citas.dao.UsuarioDAO;
import com.utez.edu.gestion_citas.models.UsuarioBean;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "adminActualizarEstadoAlumnoServlet", value = "/update-status-student")
public class AdminActualizarEstadoAlumnoServlet extends HttpServlet {

    UsuarioDAO usuarioDAO;

    public void init() {
        usuarioDAO = new UsuarioDAO();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        int idAlumno = Integer.parseInt(request.getParameter("id_alumno"));
        int estadoAcademico = Integer.parseInt(request.getParameter("estado_academico-" + idAlumno));

        usuarioDAO.updateEstadoUsuario(idAlumno, estadoAcademico);

        //Se vuelve a carga que se tenia seleccionada
        String matriculaBuscada = request.getParameter("matricula_buscada");

        //Aqui se carga la lista de citas
        List<UsuarioBean> listaAlumnos = usuarioDAO.getAlumnosBuscados(matriculaBuscada, "alumno");
        request.setAttribute("listaAlumnos", listaAlumnos);

        //Se obtiene el parametro para recibir notificaciones y se pone en el request
        request.setAttribute("matriculaBuscada", matriculaBuscada);

        request.getRequestDispatcher("views/Admin/gestionDeAlumnos.jsp").forward(request, response);

    }
}
