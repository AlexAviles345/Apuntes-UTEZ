<%
    // Estas lineas lo que hacen es borrar la caché, si el usuario cierra la sesión, y quiere regresar a la página de atras no lo dejaría
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1.
    response.setHeader("Pragma", "no-cache"); // HTTP 1.0.
    response.setDateHeader("Expires", 0); // Proxies.
%>
<%@ page import="com.utez.edu.gestion_citas.models.UsuarioBean" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="icon" href="${pageContext.request.contextPath}/img/aguila.png" type="image/x-icon">
    <!--Estilos desde bootstrap-->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
    <!--Iconos de bootstrap-->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    <!--estilos propios-->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/Admin/gestionDeAlumnos.css">
    <title>Gestión de alumnos</title>
</head>
<body>

<%-- Obtener el usuario desde la sesión --%>
<% UsuarioBean usuario = (UsuarioBean) session.getAttribute("user"); %>
<%-- Se obtiene la lista de alumnos --%>
<% List<UsuarioBean> alumnos = (List<UsuarioBean>) request.getAttribute("listaAlumnos");%>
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
            <h1 class="titulo">Gestión de alumnos</h1>
        </div>

        <img src="${pageContext.request.contextPath}/img/Logo-utez.png" alt="Logo UTEZ" class="logo">
    </nav>
</header>


<main>
    <div class="main">
        <form method="get" action="search-student" class="buscador">
            <div class="buscador__input">
                <label for="input-search">Matrícula del alumno:</label>
            </div>
            <input type="text" id="matricula_estudiante" name="matricula_estudiante" id="input-search" value="<%= (request.getAttribute("matriculaBuscada") == null) ? "" : request.getAttribute("matriculaBuscada") %>">
            <input type="submit" class="boton" value="Buscar">
        </form>
        <%
            if (alumnos != null && alumnos.size() > 0) {
                for (UsuarioBean alumno : alumnos) {
        %>
        <div class="alumno">
            <div class="alumno__datos">
                <p><b>Alumno: </b><%= alumno.getNombreCompleto() %></p>
                <p><b>Matrícula: </b> <%= alumno.getMatricula() %></p>
                <p><b>Carrera: </b> <%= alumno.getCarrera() %></p>
                <p><strong>Cuatrimestre: </strong><%= alumno.getCuatrimestre() %> <strong>Grupo: </strong> <%= alumno.getGrupo() %></p>
            </div>
            <form method="post" id="opciones-alumno-<%= alumno.getId_usuario() %>" class="alumno__inputs">
                <div class="inputs__select">
                    <select name="estado_academico-<%= alumno.getId_usuario() %>" id="estado_academico-<%= alumno.getId_usuario() %>" data-default="<%= alumno.getEstado() %>" onchange="submitForm('update-status-student', <%= alumno.getId_usuario() %>)">
                        <option value="2">Estado Académico</option>
                        <option value="1">Activo</option>
                        <option value="0">Inactivo</option>
                    </select>
                </div>
                <div class="inputs__button">
                    <!-- Guarda la matricula buscada en caso de requerirla -->
                    <input type="hidden" name="matricula_buscada" value="<%= (request.getAttribute("matriculaBuscada") == null) ? "" : request.getAttribute("matriculaBuscada") %>">

                    <!-- Guarda el id del alumno para despues mandarlo en el formulario -->
                    <input type="hidden" name="id_alumno" value="<%= alumno.getId_usuario() %>">

                    <input type="submit"  class="Ver_perfil" onclick="submitForm('view-profile-student', <%= alumno.getId_usuario() %>)" value="Ver Perfil">
                </div>
            </form>
        </div>
        <%
            }
        } else{
            if(request.getAttribute("listaAlumnos") == null){
        %>
        <p class="texto-grande contenido-centrado">Sin resultados</p>
        <%}
        else{%>
        <p class="texto-grande contenido-centrado">No hay resultados</p>
        <%}
        }%>


    </div>

</main>

<script src="${pageContext.request.contextPath}/js/js_general.js"></script>
<script src="${pageContext.request.contextPath}/js/Admin/js_gestionDeAlumnos.js"></script>

<%
    } else {
%>
<a href="${pageContext.request.contextPath}/index.jsp">Iniciar Sesión</a>
<%
    }
%>

</body>
</html>
