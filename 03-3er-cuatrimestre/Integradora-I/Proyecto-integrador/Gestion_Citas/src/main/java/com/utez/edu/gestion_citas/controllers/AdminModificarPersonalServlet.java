package com.utez.edu.gestion_citas.controllers;

import com.utez.edu.gestion_citas.dao.UsuarioDAO;
import com.utez.edu.gestion_citas.dao.VentanillaDAO;
import com.utez.edu.gestion_citas.models.UsuarioBean;
import com.utez.edu.gestion_citas.models.VentanillaBean;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet( name = "adminModificarPersonalServlet", value = "/modify-personnel")
public class AdminModificarPersonalServlet extends HttpServlet {
    UsuarioBean empleadoDatosAntiguos;
    UsuarioDAO usuarioDAO;
    VentanillaDAO ventanillaDAO;

    public void init() {
        usuarioDAO = new UsuarioDAO();
        ventanillaDAO = new VentanillaDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false); // Obtener la sesión actual, no crear una nueva si no existe

        if (session != null && session.getAttribute("user") != null) {
            // Usuario autenticado, mostrar las citas pendientes
            UsuarioBean user = (UsuarioBean) session.getAttribute("user");
            request.setAttribute("user", user);

            // Se obtiene el id del empleado para visualizar su informacion
            int idEmpleado = Integer.parseInt(request.getParameter("id_empleado"));

            // Se construye la clase con la informacion del empleado y se pone en el request
            UsuarioBean empleado = usuarioDAO.getPersonnelByID(idEmpleado);
            empleadoDatosAntiguos = empleado;
            request.setAttribute("empleado", empleado);

            // Se crea el arreglo con las ventanillas disponibles para asignarle al personal
            List<Integer> ventanillasDisponibles = ventanillaDAO.getAllVentanillasPersonalDisponibles(empleado.getId_usuario());
            request.setAttribute("ventanillasDisponibles", ventanillasDisponibles);

            //Se obtiene el parametro para recibir notificaciones y se pone en el request
            request.setAttribute("alerta", request.getParameter("alerta"));

            request.getRequestDispatcher("views/Admin/modificarPersonal.jsp").forward(request, response);
        } else {
            // Si no hay sesión de usuario, redirigir al formulario de login
            response.sendRedirect("index.jsp");
        }
    }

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
        if(!nombre.equalsIgnoreCase(empleadoDatosAntiguos.getNombre()) || !apellidoPaterno.equals(empleadoDatosAntiguos.getApellido_paterno())
        || !apellidoMaterno.equals(empleadoDatosAntiguos.getApellido_materno()) || !correo.equals(empleadoDatosAntiguos.getCorreo_electronico())
        || !contraseña.equals("") || numeroVentanilla != empleadoDatosAntiguos.getNumero_Ventanilla()
        || !horaDescanso.equals((empleadoDatosAntiguos.getHora_descanso_personal()==null) ? "" : empleadoDatosAntiguos.getHora_descanso_personal()) ){



            // Se valida que el correo electronico no exista en la base de datos
            System.out.println(usuarioDAO.verificarExistenciaCorreo(correo));
            System.out.println(correo.equals(empleadoDatosAntiguos.getCorreo_electronico()));
            if(!usuarioDAO.verificarExistenciaCorreo(correo) ||
                    correo.equals(empleadoDatosAntiguos.getCorreo_electronico())){


                // Se crea un arreglo con los nuevos datos del usuario
                UsuarioBean empleadoDatosNuevos = new UsuarioBean();
                empleadoDatosNuevos.setId_usuario(empleadoDatosAntiguos.getId_usuario());
                empleadoDatosNuevos.setNombre(nombre);
                empleadoDatosNuevos.setApellido_paterno(apellidoPaterno);
                empleadoDatosNuevos.setApellido_materno(apellidoMaterno);
                empleadoDatosNuevos.setCorreo_electronico(correo);

                String contraseñaEncriptada;
                if(contraseña.equals("")){
                    empleadoDatosNuevos.setContraseña(empleadoDatosAntiguos.getContraseña());
                }
                else{
                    contraseñaEncriptada = empleadoDatosNuevos.convertirSHA256(contraseña);
                    empleadoDatosNuevos.setContraseña(contraseñaEncriptada);
                }

                empleadoDatosNuevos.setNumero_Ventanilla(numeroVentanilla);
                empleadoDatosNuevos.setHora_descanso_personal(horaDescanso);

                usuarioDAO.updateDatosPersonal(empleadoDatosNuevos, empleadoDatosAntiguos);

                // Se pone una alerta de la contraseña cambiada
                session.setAttribute("alerta", "empleadoModificado");

            response.sendRedirect(request.getContextPath() + "/personnel-management");

            }
            else{
                // Se pone una alerta de que el correo está repetido
                session.setAttribute("alerta", "correoOcupado");

                response.sendRedirect(request.getContextPath() + "/modify-personnel?id_empleado=" + empleadoDatosAntiguos.getId_usuario());
            }

        }
        else{
            response.sendRedirect(request.getContextPath() + "/modify-personnel?id_empleado=" + empleadoDatosAntiguos.getId_usuario() + "&alerta=" + "noActualizado");
        }

    }

}
