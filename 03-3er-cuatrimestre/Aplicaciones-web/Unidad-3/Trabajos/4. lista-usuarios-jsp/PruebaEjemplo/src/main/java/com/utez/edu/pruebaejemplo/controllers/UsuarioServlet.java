package com.utez.edu.pruebaejemplo.controllers;

import com.utez.edu.pruebaejemplo.dao.UsuarioDAO;
import com.utez.edu.pruebaejemplo.models.UsuarioBean;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "UsuarioServlet", value = "/usuario-lista")
public class UsuarioServlet extends HttpServlet {
    private UsuarioDAO userDAO;

    public void init() {
        userDAO = new UsuarioDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<UsuarioBean> listUsuario = userDAO.selectAllUsers();
        request.setAttribute("listUser", listUsuario);
        RequestDispatcher dispatcher = request.getRequestDispatcher("views/UsuariosLista.jsp");
        dispatcher.forward(request, response);
    }
}
