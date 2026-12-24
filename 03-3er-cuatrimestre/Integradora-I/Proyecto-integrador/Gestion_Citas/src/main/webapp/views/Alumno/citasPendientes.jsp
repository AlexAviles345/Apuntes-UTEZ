<%
    // Estas lineas lo que hacen es borrar la caché, si el usuario cierra la sesión, y quiere regresar a la página de atras no lo dejaría
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1.
    response.setHeader("Pragma", "no-cache"); // HTTP 1.0.
    response.setDateHeader("Expires", 0); // Proxies.
%>
<%@ page import="com.utez.edu.gestion_citas.models.UsuarioBean" %>
<%@ page import="com.utez.edu.gestion_citas.models.CitaBean" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="icon" href="${pageContext.request.contextPath}/img/aguila.png" type="image/x-icon">
    <title>Citas pendientes</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/Alumno/css_citasPendientes.css">
</head>
<body>
<% UsuarioBean usuario = (UsuarioBean) session.getAttribute("user"); %>
<% List<CitaBean> citas = (List<CitaBean>) request.getAttribute("listaCitasPendientes");%>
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
            <h1 class="titulo">Citas pendientes</h1>
        </div>

        <img src="${pageContext.request.contextPath}/img/Logo-utez.png" alt="Logo UTEZ" class="logo">
    </nav>
</header>

<!-- Lugar donde se ve la informacion de la cita y donde se pueden cargar los documentos -->
<main>
    <div class="contenido primer-contenido">
    </div>


    <div class="contenedor1 separacion-opciones">
        <%
            if (citas != null && citas.size() > 0) {
                String msjDocumentos;
                int index = 0;
                    for (CitaBean cita : citas) {
                            if(cita.getEstatus_documentos().equalsIgnoreCase("aprobados") &&
                                    cita.getEstatus_pago_cita().equalsIgnoreCase("aprobado") ){
                                msjDocumentos = "APROBADOS";}
                            else if(cita.getEstatus_documentos().equalsIgnoreCase("Por revisar") &&
                                    cita.getEstatus_pago_cita().equalsIgnoreCase("Por revisar") ){
                                msjDocumentos = "POR REVISAR";
                            }
                            else if ((cita.getEstatus_documentos().equalsIgnoreCase("Rechazados") &&
                                    cita.getEstatus_pago_cita().equalsIgnoreCase("Rechazado")) ||
                                    (cita.getEstatus_documentos().equalsIgnoreCase("Aprobados") &&
                                            cita.getEstatus_pago_cita().equalsIgnoreCase("Rechazado")) ||
                                    (cita.getEstatus_documentos().equalsIgnoreCase("Rechazados") &&
                                            cita.getEstatus_pago_cita().equalsIgnoreCase("Aprobado"))) {
                                msjDocumentos = "RECHAZADOS";
                            } else{
                                msjDocumentos = "PENDIENTES";
                            }
        %>
        <div class="opciones-citas">
            <div>
                <p><strong>Trámite: </strong><%= cita.getTipo_tramite() %>
                </p>
                <p><strong>Fecha: </strong><%= cita.getFecha_cita() %>
                </p>
                <p><strong>Documentos: </strong><span id="spanMsjDocumento-<%= index %>"><%= msjDocumentos.toUpperCase() %></span></p>
                <p><strong>Plazo de pago: </strong></p>
            </div>
            <!-- Se genera un id unico para cada tipo de form-->
            <form id="opciones-cita-<%= cita.getId_cita() %>" class="contenido-columnas" method="get">
                <!-- Guarda el id de la cita para despues mandarlo en el formulario-->
                <input type="hidden" name="id_cita" value="<%= cita.getId_cita() %>">

                <input type="submit" value="Ver más" onclick="submitForm('pending-appointment', <%= cita.getId_cita() %>)" class="boton1-opc-list" >
                <input type="submit" value="Cancelar cita" onclick="return confirmCancelCita('cancel-appointment',<%= cita.getId_cita() %>)" class="boton1-opc-list boton2-opc-list">
            </form>
        </div>
        <%
                index++;
                    }
            } else {%>
        <p class="texto-grande contenido-centrado">Sin citas pendientes</p>
        <% }%>
    </div>


</main>

<script src="${pageContext.request.contextPath}/js/js_general.js"></script>
<script src="${pageContext.request.contextPath}/js/Alumno/js_citasPendientes.js"></script>

<%
} else {
%>
<a href="${pageContext.request.contextPath}/index.jsp">Iniciar Sesión</a>
<%
    }
%>

</body>
</html>
