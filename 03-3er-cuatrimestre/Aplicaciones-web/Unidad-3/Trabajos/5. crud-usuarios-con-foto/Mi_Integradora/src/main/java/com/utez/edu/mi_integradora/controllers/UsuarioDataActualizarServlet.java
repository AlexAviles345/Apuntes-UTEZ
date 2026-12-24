package com.utez.edu.mi_integradora.controllers;

import com.utez.edu.mi_integradora.dao.UsuarioDAO;
import com.utez.edu.mi_integradora.models.UsuarioBean;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "UsuarioDataActualizarServlet", value = "/usuario-data-actualizar")
public class UsuarioDataActualizarServlet extends HttpServlet {
    private UsuarioDAO usuarioDAO;

    @Override
    public void init() throws ServletException {
        usuarioDAO = new UsuarioDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        int idUsuario = Integer.parseInt(request.getParameter("idUsuario"));
        UsuarioBean usuario = usuarioDAO.selectUsuario(idUsuario);
        RequestDispatcher rd = request.getRequestDispatcher("views/UsuarioActualizar.jsp");
        request.setAttribute("usuario", usuario );
        rd.forward(request, response);
    }
}
