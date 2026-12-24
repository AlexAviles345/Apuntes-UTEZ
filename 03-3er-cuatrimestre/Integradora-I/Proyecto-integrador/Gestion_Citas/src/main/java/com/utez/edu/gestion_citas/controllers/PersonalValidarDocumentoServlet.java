package com.utez.edu.gestion_citas.controllers;

import com.utez.edu.gestion_citas.dao.CitaDAO;
import com.utez.edu.gestion_citas.dao.DocumentoEstudianteDAO;
import com.utez.edu.gestion_citas.models.CitaBean;
import com.utez.edu.gestion_citas.models.DocumentoEstudianteBean;
import com.utez.edu.gestion_citas.models.UsuarioBean;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "personalValidarDocumentoServlet", value = "/personnel-validate-document")
@MultipartConfig
public class PersonalValidarDocumentoServlet extends HttpServlet {
    private CitaDAO citaDAO;
    private DocumentoEstudianteDAO documentosDAO;

    public void init() {
        citaDAO = new CitaDAO();
        documentosDAO = new DocumentoEstudianteDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false); // Obtener la sesión actual, no crear una nueva si no existe

        if (session != null && session.getAttribute("user") != null) {
            // Usuario autenticado, mostrar las citas pendientes
            UsuarioBean user = (UsuarioBean) session.getAttribute("user");
            request.setAttribute("user", user);

            // Se obtiene el id guardado en el input de tipo hidden
            int idCita = Integer.parseInt(request.getParameter("id_cita"));

            //Aqui se muestra la cita correspondiente
            CitaBean citaPendiente = citaDAO.getCitaEspecificaConDatosEstudiante(idCita);
            request.setAttribute("citaPendiente", citaPendiente);

            //Aqui se van a cargar los documentos correspondientes
            List<DocumentoEstudianteBean> documentos = documentosDAO.getAllDocumentosEstudiantes(idCita);
            List<DocumentoEstudianteBean> vouchers = new ArrayList<DocumentoEstudianteBean>();

            // De la lista de documentos, se buscan los que sean vouchers de pago
            for (int i = 0; i < documentos.size(); i++) {
                if(documentos.get(i).getId_tipo_documento() == 1){ // El 1 en la bd indica que es voucher
                    vouchers.add(documentos.get(i));
                    documentos.remove(i);
                }
            }

            request.setAttribute("vouchers", vouchers);
            request.setAttribute("documentos", documentos);

            request.getRequestDispatcher("views/Personal/validarDocumentos.jsp").forward(request, response);
        } else {
            // Si no hay sesión de usuario, redirigir al formulario de login
            response.sendRedirect("index.jsp");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        CitaBean cita;
        String desicionDocumentos = request.getParameter("docs");
        String desicionVoucher = request.getParameter("voucher") + "s";
        int id_cita = Integer.parseInt(request.getParameter("id_cita"));
        String motivoRechazo;

        //En caso de que se haya validado correctamente todo
        if (desicionDocumentos != null && desicionVoucher != null) {
            cita = new CitaBean();
            motivoRechazo = request.getParameter("motivoRechazo");

            cita.setEstatus_pago_cita(desicionVoucher);
            cita.setId_cita(id_cita);
            cita.setEstatus_documentos(desicionDocumentos);
            cita.setObservacion(motivoRechazo);

            //Se ejecuta la actualizacion
            citaDAO.actualizarValidacionDocumentosCita(cita);

            response.sendRedirect(request.getContextPath() + "/pending-appointments-personnel?alerta=documentosRevisados");
        }
        else{
            // Si no se selecciono ninguno, se redirige a la misma ventana
            if(desicionDocumentos == null){
                response.sendRedirect(request.getContextPath() + "/views/Personal/validarDocumentos.jsp?alerta=DocsNoValidados");
            }
            else if(desicionVoucher == null){
                response.sendRedirect(request.getContextPath() + "/views/Personal/validarDocumentos.jsp?alerta=VoucherNoValidado");
            }
        }


    }

}
