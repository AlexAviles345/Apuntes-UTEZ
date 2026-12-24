package com.utez.edu.gestion_citas.controllers;

import com.utez.edu.gestion_citas.models.UsuarioBean;
import com.utez.edu.gestion_citas.dao.UsuarioDAO;
import com.utez.edu.gestion_citas.models.CarreraBean;
import com.utez.edu.gestion_citas.dao.CarreraDAO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "usuarioCrearCuentaServlet", value = "/crear-cuenta")
public class UsuarioCrearCuentaServlet extends HttpServlet {
    private CarreraDAO carreraDAO;
    private UsuarioDAO usuarioDAO;

    public void init() {
        carreraDAO = new CarreraDAO();
        usuarioDAO = new UsuarioDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<CarreraBean> listaCarreras = carreraDAO.getAllCarreras();
        request.setAttribute("listaCarreras", listaCarreras);

        //Se obtiene el parametro para recibir notificaciones y se pone en el request
        request.setAttribute("alerta", request.getParameter("alerta"));

        RequestDispatcher rd = request.getRequestDispatcher("/views/crearCuenta.jsp");
        rd.forward(request,response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(); // Obtener la sesión actual, no crear una nueva si no existe

        try {
            String nombre = request.getParameter("name");
            String apellidoPaterno = request.getParameter("last_name1");
            String apellidoMaterno = request.getParameter("last_name2");
            int carrera = Integer.parseInt(request.getParameter("career"));
            int cuatrimestre = Integer.parseInt(request.getParameter("quarter"));
            String grupo = request.getParameter("group");
            String matricula = request.getParameter("tuition");
            String correo = request.getParameter("email");
            String contrasena = request.getParameter("password");

            // Se que el correo electronico no exista en la base de datos
            if(!usuarioDAO.verificarExistenciaCorreo(correo)){

                UsuarioBean newUsuario = new UsuarioBean(matricula, nombre, apellidoPaterno, apellidoMaterno, carrera, cuatrimestre, grupo, correo, contrasena, "alumno");
                usuarioDAO.insertUser(newUsuario);

                // Se crea la lista con la informacion que se va a cargar en el correo eletronico
                List<String> listaParametrosBienvenida = new ArrayList<>();
                listaParametrosBienvenida.add(newUsuario.getNombre());


                // Se elabora el cuerpo del correo
                String cuerpoCorreo = newUsuario.generarTextoCorreo(listaParametrosBienvenida,
                        request.getServletContext().getRealPath("") + File.separator + "tools" +
                                File.separator + "plantillasCorreos" + File.separator +"correoRegistroNuevoUsuario.txt");


                //Manda la bienvenida por correo electronico
                newUsuario.createEmail("BIENVENIDO AL SISTEMA DE GESTIÓN DE CITAS DE LA UTEZ!!",
                        cuerpoCorreo);
                newUsuario.sendEmail();

                response.sendRedirect(request.getContextPath() + "/user-login?email=" + correo + "&password=" + contrasena);

            }
            else{
                // Se pone una alerta de la contraseña cambiada
                session.setAttribute("alerta", "correoOcupado");

                response.sendRedirect(request.getContextPath() + "/crear-cuenta?alerta=correoYaExiste");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new ServletException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
