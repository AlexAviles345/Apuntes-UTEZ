<%
    // Estas lineas lo que hacen es borrar la caché, si el usuario cierra la sesión, y quiere regresar a la página de atras no lo dejaría
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1.
    response.setHeader("Pragma", "no-cache"); // HTTP 1.0.
    response.setDateHeader("Expires", 0); // Proxies.
%>
<%@ page import="com.utez.edu.gestion_citas.models.UsuarioBean" %>
<%@ page import="com.utez.edu.gestion_citas.models.CitaBean" %>
<%@ page import="com.utez.edu.gestion_citas.models.VentanillaBean" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="icon" href="${pageContext.request.contextPath}/img/aguila.png" type="image/x-icon">
    <title>Cita pendiente</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/Alumno/css_citaPendiente.css">
</head>
<body>

<%-- Obtener el usuario desde la sesión --%>
<% UsuarioBean usuario = (UsuarioBean) session.getAttribute("user"); %>
<% CitaBean cita = (CitaBean) request.getAttribute("citaPendiente");%>
<% VentanillaBean ventanilla = (VentanillaBean) request.getAttribute("ventanillaCorrespondiente");%>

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
            <h1 class="titulo">Cita pendiente</h1>
        </div>

        <img src="${pageContext.request.contextPath}/img/Logo-utez.png" alt="Logo UTEZ" class="logo">
    </nav>
</header>

<!-- Lugar donde se ve la informacion de la cita y donde se pueden cargar los documentos -->
<main>
    <form action="pending-appointment" method="post" class="contenido primer-contenido2 separacion1 texto" enctype="multipart/form-data">

        <input type="hidden" name="id_cita" value="<%= cita.getId_cita() %>">

        <p>Persona citada: <%= usuario.getNombreCompleto() %></p>
        <p>Matricula: <%= usuario.getMatricula() %></p>
        <br/>

        <p>Tipo de trámite: <%= cita.getTipo_tramite() %></p>
        <br/>

        <div>
            <p>Atiende: <%= ventanilla.getNombre_administrador() %></p>
            <p>Ventanilla: <%= ventanilla.getNumero_ventanilla() %></p>
        </div>

        <div class="colapsar">
            <p class="separacion3">Fecha: <%= cita.getFecha_cita() %></p>
            <p>Horario: <%= cita.getHora_cita() %></p>
        </div>

        <div>
            <p><strong>Estado de los documentos: </strong><span id="spanMsjDocumento"><%= cita.getEstatus_documentos().toUpperCase() %></span></p>
            <% if((cita.getEstatus_documentos().equalsIgnoreCase("rechazados") ||
                    cita.getEstatus_pago_cita().equalsIgnoreCase("rechazado")) ||
                    (cita.getEstatus_documentos().equalsIgnoreCase("Por revisar") ||
                            cita.getEstatus_pago_cita().equalsIgnoreCase("Por revisar")) ){
            %>
            <p>Motivo: <%= cita.getObservacion() %></p>
            <% }
            %>
        </div>

        <% if(!cita.getEstatus_documentos().equalsIgnoreCase("aprobados") ){
        %>
        <div class="campos">
            <div>
                <a class="separar-contenido">Vuelve a subir tus documentos:</a>
            </div>
        </div>

        <!--<div class="colapsar">
            <p class="separacion3"><strong>Estado del voucher de pago: </strong><span class="denegado"><%= cita.getEstatus_pago_cita().toUpperCase() %></span></p>
            <p><strong>Dias restantes para pagar: </strong><span class="denegado">3</span></p>
        </div>-->

        <div class="campos">

                <p class="separar-contenido">Vuelve a subir tus documentos:</p>

            <div id="drop-area">
                <label for="documents_up" class="upload-label">
                    <div class="upload-icon">
                        <i class="fas fa-cloud-upload-alt"></i>
                    </div>
                    <div class="upload-text">
                        <strong>Seleccione un archivo o arrástrelo aquí.</strong>
                    </div>
                </label>
                <input type="file" id="documents_up" name="documents_up" accept=".pdf" multiple required style="display:none;">
            </div>
            <div id="fileList"></div> <!-- Contenedor para mostrar la vista previa de los archivos seleccionados -->
        </div>
        <% }
        %>

        <% if(!cita.getEstatus_pago_cita().equalsIgnoreCase("aprobado") ){%>
        <div class="campos">
            <div>
                <p class="separar-contenido">Vuelve a subir tu voucher:</p>

            <div id="drop-area-voucher">
                <label for="voucher_up" class="upload-label">
                    <div class="upload-icon">
                        <i class="fas fa-cloud-upload-alt"></i>
                    </div>
                    <div class="upload-text">
                        <strong>Seleccione un archivo o arrástrelo aquí.</strong>
                    </div>
                </label>
                <input type="file" id="voucher_up" name="voucher_up" accept=".pdf" multiple required style="display:none;">
            </div>
            <div id="fileListVoucher"></div> <!-- Contenedor para mostrar la vista previa de los archivos seleccionados -->
        </div>
        <% }%>

        <% if((cita.getEstatus_documentos().equalsIgnoreCase("rechazados") ||
                cita.getEstatus_pago_cita().equalsIgnoreCase("rechazado")) ||
                (cita.getEstatus_documentos().equalsIgnoreCase("Por revisar") ||
                        cita.getEstatus_pago_cita().equalsIgnoreCase("Por revisar")) ){
        %>
        <div class="contenido-centrado">
            <input type="submit" name="cargar_documentos" id="cargar_documentos" class="boton1" value="Cargar documentos">
        </div>
        <% }%>
    </form>

</main>

<script src="${pageContext.request.contextPath}/js/js_general.js"></script>
<script src="${pageContext.request.contextPath}/js/Alumno/js_citaPendiente.js"></script>

<%
} else {
%>
<a href="${pageContext.request.contextPath}/index.jsp">Iniciar Sesión</a>
<%
    }
%>

</body>
</html>
