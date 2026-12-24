<%@ page import="com.utez.edu.gestion_citas.models.UsuarioBean" %>
<%@ page import="java.util.List" %>
<%@ page import="com.utez.edu.gestion_citas.models.CitaBean" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="icon" href="${pageContext.request.contextPath}/img/aguila.png" type="image/x-icon">
    <title>Historial de citas</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/historialCitas.css">
</head>
<body>

<%-- Obtener el usuario desde la sesión --%>
<% UsuarioBean usuario = (UsuarioBean) session.getAttribute("user"); %>

<%-- Se obtiene el historial de citas --%>
<% List<CitaBean> citasHistorial = (List<CitaBean>) request.getAttribute("listaCitasHistorial");%>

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
            <h1 class="titulo">Historial de citas</h1>
        </div>

        <img src="${pageContext.request.contextPath}/img/Logo-utez.png" alt="Logo UTEZ" class="logo">
    </nav>
</header>


<main class="contenido">

    <%
        if (citasHistorial != null && citasHistorial.size() > 0) {
    %>
    <table border="1">

        <tr>
            <th>Fecha y hora</th>
            <th>Tipo de trámite</th>
            <th>Observación</th>
        </tr>

        <%
                for (CitaBean cita : citasHistorial) {
        %>
        <tr>
            <td> <%= cita.getFecha_cita() %><br><%= cita.getHora_cita() %></td>
            <td><%= cita.getTipo_tramite() %></td>
            <td><%= cita.getEstatus_cita() %></td>
        </tr>
        <% } %>
    </table>

    <% } else { %>
    <p class="">Aún no hay historial</p>
    <% } %>

</main>

<script src="${pageContext.request.contextPath}/js/js_general.js"></script>

<%
} else {
%>
<a href="${pageContext.request.contextPath}/index.jsp">Iniciar Sesión</a>
<%
    }
%>

</body>
</html>
