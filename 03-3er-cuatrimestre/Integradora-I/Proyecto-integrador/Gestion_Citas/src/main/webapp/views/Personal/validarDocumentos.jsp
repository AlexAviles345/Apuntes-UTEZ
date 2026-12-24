<%
    // Estas lineas lo que hacen es borrar la caché, si el usuario cierra la sesión, y quiere regresar a la página de atras no lo dejaría
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1.
    response.setHeader("Pragma", "no-cache"); // HTTP 1.0.
    response.setDateHeader("Expires", 0); // Proxies.
%>
<%@ page import="com.utez.edu.gestion_citas.models.UsuarioBean" %>
<%@ page import="com.utez.edu.gestion_citas.models.DocumentoEstudianteBean" %>
<%@ page import="java.util.List" %>
<%@ page import="com.utez.edu.gestion_citas.models.CitaBean" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="icon" href="${pageContext.request.contextPath}/img/aguila.png" type="image/x-icon">
    <title>Validar documentos</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/Personal/css_validarDocumentos.css">
</head>
<body>
<% UsuarioBean usuario = (UsuarioBean) session.getAttribute("user"); %>
<% List<DocumentoEstudianteBean> documentos = (List<DocumentoEstudianteBean>) request.getAttribute("documentos");%>
<% List<DocumentoEstudianteBean> vouchers = (List<DocumentoEstudianteBean>) request.getAttribute("vouchers");%>
<% CitaBean cita = (CitaBean) request.getAttribute("citaPendiente");%>

<%
    if (usuario != null ) {
%>

<!-- Encabezado de la página-->
<header>
    <nav class="barra-superior">
        <!-- Opciones del menú -->
        <ul id="nav" class="nav-list">
            <button id="cerrar" class="cerrar-menu"><img src="${pageContext.request.contextPath}/img/x-lg.svg" class="icono"></button>

            <li><a href="${pageContext.request.contextPath}/user-profile">Perfil</a></li>

            <% if(usuario.getTipo_usuario().equals("alumno")) {%>
            <li><a href="${pageContext.request.contextPath}/pending-appointments">Citas pendientes</a></li>
            <li><a href="${pageContext.request.contextPath}/schedule-appointment">Agendar nueva cita</a></li>
            <li><a href="${pageContext.request.contextPath}/dating-history">Historial de citas</a></li>
            <li><a href="${pageContext.request.contextPath}/Manuales/Manual_Alumno-Sistema_Gestion_Citas.pdf" target="_blank" >Manual de usuario</a></li>

            <!-- Opciones que puede hacer el personal -->
            <% } else if(usuario.getTipo_usuario().equals("personal")){%>

            <li><a href="${pageContext.request.contextPath}/dating-history">Historial de citas</a></li>
            <li><a href="${pageContext.request.contextPath}/pending-appointments-personnel">Citas</a></li>
            <li><a href="${pageContext.request.contextPath}/Manuales/Manual_Personal-Sistema_Gestion_Citas.pdf" target="_blank" >Manual de usuario</a></li>

            <!-- Opciones que puede hacer el admin-->
            <%} else if(usuario.getTipo_usuario().equals("admin")){%>

            <li><a href="${pageContext.request.contextPath}/personnel-management">Gestión del personal</a></li>
            <li><a href="${pageContext.request.contextPath}/student-management">Gestión de alumnos</a></li>
            <li><a href="${pageContext.request.contextPath}/Manuales/Manual_Administrador-Sistema_Gestion_Citas.pdf" target="_blank" >Manual de usuario</a></li>

            <%}%>
            <li><a href="#" onclick="return confirmCancel('${pageContext.request.contextPath}/logout')" >Cerrar sesión</a></li>
        </ul>

        <div class="encabezado">
            <button id="abrir" class="abrir-menu"><img src="${pageContext.request.contextPath}/img/list.svg" class="icono"></button>
            <h1 class="titulo">Validar documentos</h1>
        </div>

        <img src="${pageContext.request.contextPath}/img/Logo-utez.png" alt="Logo UTEZ" class="logo">
    </nav>
</header>

<!-------------------------------------------------------------------------->
<section class="to">

    <section>
        <div class="datos">
            <div class="primera">
                <p>Persona citada: <%= cita.getNombreEstudiante() %></p>
                <p>Matricula: <%= cita.getMatriculaEstudiante() %></p>
            </div>

            <p class="tipo">Tipo de trámite: <%= cita.getTipo_tramite() %></p>

            <div class="segunda">
                <p>Atiende: <%= usuario.getNombreCompleto() %></p>
                <p>Ventanilla: <%= cita.getNumero_ventanilla() %></p>
            </div>

            <div class="FH">
                <p class="fecha">Fecha: <%= cita.getFecha_cita() %></p>
                <p class="horario">Horario: <%= cita.getHora_cita() %></p>
            </div>
        </div>
    </section>

    <% if ((documentos != null && !documentos.isEmpty()) || (vouchers != null && !vouchers.isEmpty())) { %>
    <form action="personnel-validate-document" method="post" enctype="multipart/form-data">
        <!-- Guarda el id de la cita para despues mandarlo en el formulario-->
        <input type="hidden" name="id_cita" value="<%= cita.getId_cita() %>">

        <section id="documentos_estudiante" name="documentos_estudiante">
            <div class="documentos">
                <div class="decision">
                    <p class="p">Documentos: </p>
                    <div class="ap">
                        <input type="radio" id="docs_aprobados" name="docs" class="aprobados" value="aprobados">
                        <label for="docs_aprobados">Aprobados</label>
                    </div>
                    <div class="de">
                        <input type="radio" id="docs_denegados" name="docs" class="denegados" value="denegados">
                        <label for="docs_denegados">Denegados</label>
                    </div>
                </div>
            </div>
            <div class="archivo">
                <button class="espacio">
                    <img class="pdf" src="/src/main/webapp/img/pdf.png" alt="">
                </button>
                <%
                    for (DocumentoEstudianteBean documento : documentos) {
                %>
                <a href="<%= documento.getDireccion_documento() %>" target="_blank" class="espacio"><%= documento.getNombre_documento() %></a>
                <%
                    }
                %>
            </div>
        </section>

        <section id="voucher_estudiante" name="voucher_estudiante">
            <div class="documentos">
                <div class="decision">
                    <p class="p">Voucher: </p>
                    <div class="ap">
                        <input type="radio" id="voucher_aprobado" name="voucher" class="aprobado" value="aprobado">
                        <label for="voucher_aprobado">Aprobado</label>
                    </div>
                    <div class="de">
                        <input type="radio" id="voucher_denegado" name="voucher" class="denegado" value="denegado">
                        <label for="voucher_denegado">Denegado</label>
                    </div>
                </div>
            </div>
            <div class="archivo">
                <button class="espacio">
                    <img class="pdf" src="/src/main/webapp/img/pdf.png" alt="">
                </button>
                <%
                    for (DocumentoEstudianteBean voucher : vouchers) {
                %>
                <a href="<%= voucher.getDireccion_documento() %>" target="_blank" class="espacio"><%= voucher.getNombre_documento() %></a>
                <%
                    }
                %>
            </div>
        </section>


        <section id="motivo_rechazo" name="motivo_rechazo">
            <div class="motivo">
                <p>Motivo de rechazo: </p>
                <div class="cuadrito">
                    <textarea class="texto" id="multilineInput" name="motivoRechazo" rows="10" cols="50" placeholder="Describir el motivo" required></textarea>
                </div>
            </div>
        </section>

        <section>
            <div class="guardar">
                <input type="submit" class="b_guardar" value="Guardar">
            </div>
        </section>

    </form>
    <% } else {%>
    <p class="p"> Sin documentos para validar aún </p>
    <% } %>

</section>

<script src="${pageContext.request.contextPath}/js/js_general.js"></script>

<%
} else {
%>
<a href="${pageContext.request.contextPath}/index.jsp">Iniciar Sesión</a>
<%
    }
%>
<br>

</body>
</html>