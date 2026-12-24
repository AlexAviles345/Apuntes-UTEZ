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
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/Admin/gestionDePersonal.css">
    <title>Gestión del personal</title>
</head>
<body>

<% UsuarioBean usuario = (UsuarioBean) session.getAttribute("user"); %>
<%-- Se obtiene la lista de empleados --%>
<% List<UsuarioBean> empleados = (List<UsuarioBean>) request.getAttribute("listaEmpleados");%>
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
            <h1 class="titulo">Gestión del personal</h1>
        </div>

        <img src="${pageContext.request.contextPath}/img/Logo-utez.png" alt="Logo UTEZ" class="logo">
    </nav>
</header>



<main>
    <div class="main">
        <div class="buscador">
            <form method="get" action="search-personnel" class="buscador__input">
                <label for="nombreBuscar">Nombre del Personal:</label>
                <div>
                    <input id="nombreBuscar" name="nombreBuscar" type="text" class="buscar" value="<%= (request.getAttribute("empleadoBuscado") == null) ? "" : request.getAttribute("empleadoBuscado") %>">
                    <input type="submit" class="search-button" value="Buscar">
                </div>
            </form>
            <form method="get" action="add-personnel" class="agregar">
                <input type="submit" class="add-personal" value="Agregar personal">
            </form>

        </div>
    </div>

    <%
        String ventanilla = "";
        if (empleados != null && empleados.size() > 0) {
            for (UsuarioBean empleado : empleados) {
                // Creacion del mensaje de la ventanilla
                if(empleado.getNumero_Ventanilla() == 0){
                    ventanilla = "Sin asignar";
                }
                else{
                    ventanilla = empleado.getNumero_Ventanilla() + "";
                }
    %>
    <form class="datos" id="opciones-personal-<%= empleado.getId_usuario() %>" method="get">
        <div class="info">
            <p><b>Nombre: </b><%= empleado.getNombreCompleto() %></p>
            <p><b>Ventanilla: </b> <%= ventanilla %></p>
        </div>
        <div class="botones">
            <!-- Guarda el id del personal para despues mandarlo en el formulario -->
            <input type="hidden" name="id_empleado" value="<%= empleado.getId_usuario() %>">

            <input type="submit" onclick="submitForm('modify-personnel', <%= empleado.getId_usuario() %>)" value="Modificar Datos" class="boton-modificar">
            <input type="submit" onclick="return confirmDelete('delete-personnel',<%= empleado.getId_usuario() %>, '<%= empleado.getNombreCompleto() %>')" value="Eliminar" class="boton-eliminar">
        </div>
    </form>
        <%
            }
            } else{
                if(request.getAttribute("empleadoBuscado") == null){
        %>
            <p class="texto-grande contenido-centrado">Sin personal disponible</p>
        <%}
            else{%>
            <p class="texto-grande contenido-centrado">No hay resultados</p>
    <%}
        }%>


    <input type="hidden" name="notificacion" id="notificacion" value="<%= (session.getAttribute("alerta") != null) ? session.getAttribute("alerta") : "" %>">
    <% System.out.println("notificacion = " + request.getAttribute("alerta")); %>
</main>

<script src="${pageContext.request.contextPath}/js/js_general.js"></script>
<script src="${pageContext.request.contextPath}/js/Admin/js_gestionDePersonal.js"></script>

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