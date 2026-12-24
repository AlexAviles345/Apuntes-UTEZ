package com.utez.edu.gestion_citas.controllers;

import com.utez.edu.gestion_citas.dao.UsuarioDAO;
import com.utez.edu.gestion_citas.dao.VentanillaDAO;
import com.utez.edu.gestion_citas.models.UsuarioBean;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet( name = "adminAgregarPersonalServlet", value = "/add-personnel")
public class AdminAgregarPersonalServlet extends HttpServlet {
    VentanillaDAO ventanillaDAO;
    UsuarioDAO empleadoDAO;

    public void init() {
        ventanillaDAO = new VentanillaDAO();
        empleadoDAO = new UsuarioDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false); // Obtener la sesión actual, no crear una nueva si no existe

        if (session != null && session.getAttribute("user") != null) {
            // Usuario autenticado, mostrar las citas pendientes
            UsuarioBean user = (UsuarioBean) session.getAttribute("user");
            request.setAttribute("user", user);

            // Se crea el arreglo con las ventanillas disponibles para asignarle al personal
            List<Integer> ventanillasDisponibles = ventanillaDAO.getAllVentanillasPersonalDisponibles();
            request.setAttribute("ventanillasDisponibles", ventanillasDisponibles);

            //Se obtiene el parametro para recibir notificaciones y se pone en el request
            request.setAttribute("alerta", request.getParameter("alerta"));

            request.getRequestDispatcher("views/Admin/agregarPersonal.jsp").forward(request, response);
        } else {
            // Si no hay sesión de usuario, redirigir al formulario de login
            response.sendRedirect("index.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false); // Obtener la sesión actual, no crear una nueva si no existe

        String nombre = request.getParameter("nombre");
        String apellidoPaterno = request.getParameter("apellidoPaterno");
        String apellidoMaterno = request.getParameter("apellidoMaterno");
        int numeroVentanilla;
        String correo = request.getParameter("correoElectronico");
        String contraseña = request.getParameter("contraseña");


        // Se obtienen los demas datos y se transforman a un formato de la base de datos
        String ventanilla = request.getParameter("ventanilla");
        String horaDescanso = request.getParameter("horaDescansoSelect");

        if(ventanilla.equalsIgnoreCase("No asignado")){
            numeroVentanilla = 0;
        }
        else{
            numeroVentanilla = Integer.parseInt(ventanilla);
        }

        if(horaDescanso.equalsIgnoreCase("Sin hora")){
            horaDescanso = "";
        }



        // Se valida que estos campos no hayan cambiado
        if(!empleadoDAO.verificarExistenciaCorreo(correo)){

            // Se crea un arreglo con los nuevos datos del usuario
            UsuarioBean empleadoNuevo = new UsuarioBean();
            empleadoNuevo.setNombre(nombre);
            empleadoNuevo.setApellido_paterno(apellidoPaterno);
            empleadoNuevo.setApellido_materno(apellidoMaterno);
            empleadoNuevo.setCorreo_electronico(correo);
            empleadoNuevo.setContraseña(contraseña);
            empleadoNuevo.setNumero_Ventanilla(numeroVentanilla);
            empleadoNuevo.setHora_descanso_personal(horaDescanso);

            empleadoDAO.insertNewPersonnel(empleadoNuevo);

            // Se pone una alerta de la contraseña cambiada
            session.setAttribute("alerta", "empleadoAgregado");

            response.sendRedirect(request.getContextPath() + "/personnel-management");

        }
        else{
            response.sendRedirect(request.getContextPath() + "/add-personnel?alerta=correoYaExiste");
        }

    }
}
