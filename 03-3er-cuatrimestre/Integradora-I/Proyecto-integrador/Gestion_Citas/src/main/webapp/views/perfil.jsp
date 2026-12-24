<%
    // Estas lineas lo que hacen es borrar la caché, si el usuario cierra la sesión, y quiere regresar a la página de atras no lo dejaría
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1.
    response.setHeader("Pragma", "no-cache"); // HTTP 1.0.
    response.setDateHeader("Expires", 0); // Proxies.
%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.utez.edu.gestion_citas.models.UsuarioBean" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="icon" href="${pageContext.request.contextPath}/img/aguila.png" type="image/x-icon">
    <title>Perfil</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/css_perfil.css">
</head>
<body>

<%-- Obtener el usuario desde la sesión --%>
<% UsuarioBean usuario = (UsuarioBean) session.getAttribute("user"); %>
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
            <h1 class="titulo">Perfil</h1>
        </div>

        <img src="${pageContext.request.contextPath}/img/Logo-utez.png" alt="Logo UTEZ" class="logo">
    </nav>
</header>

<main>

    <%
        String labelNombre = "Nombre", labelNumIdenticacion = "No. ID:", labelMsj1 = "Rol asignado:",
                labelMsj2 = "", labelMsj3 = "", labelMsj4 = "";
        String msj1 = "", msj2 = "", msj3 = "", msj4 = "";

        if(usuario.getEstado() == 0){
            msj4 = "Inactivo";
        }
        else if(usuario.getEstado() == 1){
            msj4 = "Activo";
        } else if (usuario.getEstado() == 2) {
            msj4 = "Por validar";
        }

        switch(usuario.getTipo_usuario()){
            case "alumno":
                labelNombre = "Alumno:";
                labelNumIdenticacion = "Matrícula:";
                labelMsj1 = "Carrera:";
                msj1 = usuario.getCarrera();
                labelMsj2 = "Cuatrimestre:";
                msj2 = usuario.getCuatrimestre() + "";
                labelMsj3 = "Grupo:";
                msj3 = usuario.getGrupo();
                labelMsj4 = "Estado académico:";
                break;
            case "personal":
                msj1 = "Verificador de documentos - Entrega de documentos";
                labelMsj2 = "Turno:";
                msj2 = "Matutino";
                labelMsj3 = "Ventanilla:";
                msj3 = usuario.getNumero_Ventanilla() + "";
                labelMsj4 = "Estado laboral:";
                break;
            case "admin":
                msj1 = "Administrador";
                break;
        }
    %>

    <section class="contenido primer-contenido just-columnas separacion1">

        <div class="contenido-centrado">
            <img src="img/person-circle.svg" alt="Imagen de perfil" class="img-perfil">
        </div>
        <div class="contenido-columnas">
            <label class="label1"><%= labelNombre %></label>
            <div class="etiqueta"><%= usuario.getNombreCompleto()%></div>
            <br>
            <% if(usuario.getTipo_usuario().equals("alumno")) {%>
            <label class="label1"><%= labelNumIdenticacion %></label>
            <div class="etiqueta"><%= usuario.getMatricula()%></div>
            <br>
            <% }%>
            <label class="label1">Correo:</label>
            <div class="etiqueta"><%= usuario.getCorreo_electronico() %></div>
            <br>
        </div>
        <div class="contenido-columnas">
            <label class="label1"><%= labelMsj1 %></label>
            <div class="etiqueta"><%= msj1 %></div>
            <br>
            <% if(!usuario.getTipo_usuario().equals("admin")) {%>
            <label class="label1"><%= labelMsj2 %></label>
            <div class="etiqueta"><%= msj2 %></div>
            <br>
            <label class="label1"><%= labelMsj3 %></label>
            <div class="etiqueta"><%= msj3 %></div>
            <br>
            <label class="label1"><%= labelMsj4 %></label>
            <div class="etiqueta"><%= msj4 %></div>
            <br>
            <% } %>
        </div>
    </section>
    <section class="contenido-centrado">
        <!-- Añadido un enlace para cambiar la contraseña -->
        <input type="hidden" name="alerta" id="alerta" value="<%= (String) session.getAttribute("alerta") %>">
        <a href="${pageContext.request.contextPath}/change-password" class="boton1">Cambiar contraseña</a>
        </section>

</main>

<script src="${pageContext.request.contextPath}/js/js_general.js"></script>
<script src="${pageContext.request.contextPath}/js/js_perfil.js"></script>

<%
    } else {
%>
<a href="${pageContext.request.contextPath}/index.jsp">Iniciar Sesión</a>
<%
    }
%>
<%
    if (session.getAttribute("alerta") != null){
        session.removeAttribute("alerta");
    }
%>
</body>
</html>