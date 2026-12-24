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
import java.util.List;

// EL servlet es parte de un controlador que conecta con el DAO y que conecta con la vista
// que seria el jsp
@WebServlet(name = "UsuarioListaServlet", value = "/usuario-lista") //El value va a ser el nombre con el cual se va a acceder al servlet
public class UsuarioListaServlet extends HttpServlet {
    UsuarioDAO usuarioDAO;

    @Override
    public void init() throws ServletException {
        usuarioDAO = new UsuarioDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<UsuarioBean> listaUsuarios = usuarioDAO.getAllUsuarios();
        request.setAttribute("listaUsuarios", listaUsuarios);
        RequestDispatcher rd = request.getRequestDispatcher("views/UsuarioLista.jsp");
        rd.forward(request, response);
    }
}
