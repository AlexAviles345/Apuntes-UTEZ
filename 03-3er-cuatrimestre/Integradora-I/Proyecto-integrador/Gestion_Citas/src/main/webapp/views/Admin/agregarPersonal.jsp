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
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/Admin/agregarPersonal.css">
    <title>Agregar personal</title>
</head>
<body>

<% UsuarioBean usuario = (UsuarioBean) session.getAttribute("user"); %>
<% List<Integer> ventanillasDisponibles = (List<Integer>) request.getAttribute("ventanillasDisponibles");%>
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
            <h1 class="titulo">Agregar personal</h1>
        </div>

        <img src="${pageContext.request.contextPath}/img/Logo-utez.png" alt="Logo UTEZ" class="logo">
    </nav>
</header>

<main>
    <form method="post" action="add-personnel" class="cuerpo">
        <h3>Datos personales</h3>
        <div class="form">
            <div class="input">
                <label for="nombre">Nombres(s):</label>
                <input id="nombre" name="nombre" type="text" required>
            </div>
            <div class="input">
                <label for="apellidoPaterno">Apellido Paterno:</label>
                <input id="apellidoPaterno" name="apellidoPaterno" type="text" required>
            </div>
            <div class="input">
                <label for="apellidoMaterno">Apellido Materno:</label>
                <input id="apellidoMaterno" name="apellidoMaterno" type="text">
            </div>
        </div>
        <h3>Datos de trabajo</h3>
        <div class="form">
            <div class="input">
                <label for="ventanilla">Ventanilla que atiende:</label>
                <select id="ventanilla" name="ventanilla">
                    <option value="No asignado">No asignar</option>
                    <%
                        if (ventanillasDisponibles != null && ventanillasDisponibles.size() > 0) {
                            for (int ventanilla : ventanillasDisponibles){
                    %>
                    <option value="<%= ventanilla %>"><%= ventanilla %></option>
                    <%      }
                    }
                    %>
                </select>
            </div>

            <div class="input">
                <label for="horaDescansoSelect">Hora de descanso:</label>
                <select name="horaDescansoSelect" id="horaDescansoSelect">
                    <option value="Sin hora">Sin hora de descanso</option>
                    <option value="08:00:00">8:00 am</option>
                    <option value="09:00:00">9:00 am</option>
                    <option value="10:00:00">10:00 am</option>
                    <option value="11:00:00">11:00 am</option>
                    <option value="12:00:00">12:00 pm</option>
                    <option value="13:00:00">1:00 pm</option>
                    <option value="14:00:00">2:00 pm</option>
                    <option value="15:00:00">3:00 pm</option>
                    <option value="16:00:00">4:00 pm</option>

                </select>
            </div>
        </div>
        <h3>Datos de la cuenta</h3>
        <div class="form">
            <div class="input">
                <label for="correoElectronico">Correo electrónico institucional:</label>
                <input type="email" id="correoElectronico" name="correoElectronico" required>
            </div>
            <div class="input">
                <label for="contraseña">Contraseña:</label>
                <input type="text" id="contraseña" name="contraseña" value="" required>
            </div>
        </div>
        <div class="form">
            <div class="input">
                <button type="button" onclick="return cancelarGuardado('${pageContext.request.contextPath}/personnel-management')" class="btn btn-danger">Cancelar</button>
            </div>
            <div class="input botones">
                <button type="submit" class="btn btn-success">Agregar</button>
            </div>
            
        </div>

        <input type="hidden" name="notificacion" id="notificacion" value="<%= (request.getAttribute("alerta") != null) ? request.getAttribute("alerta") : "" %>">
        <% System.out.println("notificacion = " + request.getAttribute("alerta")); %>

    </form>
</main>

<script src="${pageContext.request.contextPath}/js/js_general.js"></script>
<script src="${pageContext.request.contextPath}/js/Admin/js_agregarPersonal.js"></script>

<%
} else {
%>
<a href="${pageContext.request.contextPath}/index.jsp">Iniciar Sesión</a>
<%
    }
%>

</body>
</html>
