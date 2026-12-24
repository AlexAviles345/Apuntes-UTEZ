package com.utez.edu.gestion_citas.controllers;

import com.utez.edu.gestion_citas.dao.UsuarioDAO;
import com.utez.edu.gestion_citas.models.CarreraBean;
import com.utez.edu.gestion_citas.models.UsuarioBean;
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

@WebServlet(name = "usuarioRecuperarCuenta1Servlet", value = "/recover-account-1")
public class UsuarioRecuperarCuenta1Servlet extends HttpServlet {
    // Este servlet muestra la pantalla de ingresar el correo electronico para recuperar la contraseña

    private UsuarioDAO usuarioDAO;

    public void init() {
        usuarioDAO = new UsuarioDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        RequestDispatcher rd = request.getRequestDispatcher("/views/ingresarCorreo.jsp");
        rd.forward(request,response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String correo = request.getParameter("correo");

        try {
            UsuarioBean user = usuarioDAO.getUserByEmail(correo);
            if (user != null) {
                //Se genera el codigo de recuperacion
                int condigoRecuperacion = user.generarCodigoVerficacion();

                // Inserta el codigo de verficacion en la base de datos y el bean
                user.setCodigo_verificacion(condigoRecuperacion);
                usuarioDAO.setUserWithCode(user.getId_usuario(), condigoRecuperacion);

                // Se crea la lista con la informacion que se va a cargar en el correo eletronico
                List<String> listaParametrosCorreo = new ArrayList<>();
                listaParametrosCorreo.add(user.getCodigo_verificacion() + "");


                // Se elabora el cuerpo del correo
                String cuerpoCorreo = user.generarTextoCorreo(listaParametrosCorreo, request.getServletContext().getRealPath("") + File.separator + "tools" + File.separator + "plantillasCorreos" + File.separator +"correoCodigoVerificacion.txt");


                //Manda el codigo de verificacion por correo
                user.createEmail("CODIGO DE VERIFICACION PARA RECUPERAR TU CUENTA",
                        cuerpoCorreo);
                user.sendEmail();

                //Se abre una sesion para estarse llevando los datos
                HttpSession sessionApoyo = request.getSession();
                sessionApoyo.setAttribute("usuarioApoyo", user);

                response.sendRedirect(request.getContextPath() + "/recover-account-2"); // Redirigir a la página de ingresar el codigo de verficacion

            } else {
                // Comprobacion del correo fallido
                response.sendRedirect(request.getContextPath() + "/recover-account-1?error=true"); // Redirigir la misma pagina con error
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new ServletException("Error en la autenticación del usuario", e);
        }
    }

}
