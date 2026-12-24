package com.utez.edu.mi_integradora.controllers;

import com.utez.edu.mi_integradora.dao.UsuarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet (name = "UsuarioEliminarServlet", value = "/usuario-eliminar")
public class UsuarioEliminarServlet extends HttpServlet {
    private UsuarioDAO usuarioDAO;

    @Override
    public void init() throws ServletException {
        usuarioDAO = new UsuarioDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try{
            int idUsuario = Integer.parseInt(req.getParameter("idUsuario"));
            usuarioDAO.eliminarUsuario(idUsuario);
            resp.sendRedirect("usuario-lista");
        } catch (SQLException e){
            e.printStackTrace();
        }
    }
}
