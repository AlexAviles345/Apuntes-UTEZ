<%
    // Estas lineas lo que hacen es borrar la caché, si el usuario cierra la sesión, y quiere regresar a la página de atras no lo dejaría
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1.
    response.setHeader("Pragma", "no-cache"); // HTTP 1.0.
    response.setDateHeader("Expires", 0); // Proxies.
%>
<%@ page import="com.utez.edu.gestion_citas.models.UsuarioBean" %>
<%@ page import="com.utez.edu.gestion_citas.models.VentanillaBean" %>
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
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/Admin/modificarPersonal.css">
    <title>Modificar personal</title>
</head>
<body>

<%-- Obtener el usuario desde la sesión --%>
<% UsuarioBean usuario = (UsuarioBean) session.getAttribute("user"); %>
<% UsuarioBean empleado = (UsuarioBean) request.getAttribute("empleado");%>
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
            <h1 class="titulo">Modificar personal</h1>
        </div>

        <img src="${pageContext.request.contextPath}/img/Logo-utez.png" alt="Logo UTEZ" class="logo">
    </nav>
</header>

<main>
    <form class="cuerpo" method="post" action="modify-personnel">
        <h3>Datos personales</h3>
        <div class="form">
            <div class="input">
                <label for="nombre">Nombres(s):</label>
                <input type="text" id="nombre" name="nombre" value="<%= empleado.getNombre() %>" required>
            </div>
            <div class="input">
                <label for="apellidoPaterno">Apellido Paterno:</label>
                <input type="text" id="apellidoPaterno" name="apellidoPaterno" value="<%= empleado.getApellido_paterno() %>" required>
            </div>
            <div class="input">
                <label for="apellidoMaterno">Apellido Materno:</label>
                <input type="text" id="apellidoMaterno" name="apellidoMaterno" value="<%= (empleado.getApellido_materno() == null || empleado.getApellido_materno().equals("") ? "" : empleado.getApellido_materno()) %>">
            </div>
        </div>

        <h3>Datos de trabajo</h3>

        <!-- Este input se ocupa de apoyo para pasar el numero de la ventanilla al javascript -->
        <input type="hidden" name="numeroVentanilla" id="numeroVentanilla" value="<%= empleado.getNumero_Ventanilla() %>">

        <div class="form">
            <div class="input">
                <label for="ventanilla">Ventanilla que atiende:</label>
                <select id="ventanilla" name="ventanilla">
                    <%
                        if (ventanillasDisponibles != null && ventanillasDisponibles.size() > 0) {
                            for (int ventanilla : ventanillasDisponibles){
                    %>
                    <option value="<%= ventanilla %>"><%= ventanilla %></option>
                    <%      }
                        }
                    %>
                    <option value="No asignado">No asignar</option>
                </select>
            </div>

            <!-- Este input se ocupa de apoyo para pasar la hora de descanso del personal -->
            <input type="hidden" name="horaDescanso" id="horaDescanso" value="<%=(empleado.getHora_descanso_personal() == null)?"":empleado.getHora_descanso_personal() %>">

            <div class="input">
                <label for="horaDescansoSelect">Hora de descanso:</label>
                <select name="horaDescansoSelect" id="horaDescansoSelect">
                    <option value="08:00:00">8:00 am</option>
                    <option value="09:00:00">9:00 am</option>
                    <option value="10:00:00">10:00 am</option>
                    <option value="11:00:00">11:00 am</option>
                    <option value="12:00:00">12:00 pm</option>
                    <option value="13:00:00">1:00 pm</option>
                    <option value="14:00:00">2:00 pm</option>
                    <option value="15:00:00">3:00 pm</option>
                    <option value="16:00:00">4:00 pm</option>
                    <option value="Sin hora">Sin hora de descanso</option>

                </select>
            </div>
        </div>
        <h3>Datos de la cuenta</h3>
        <div class="form">
            <div class="input">
                <label for="correoElectronico">Correo electrónico institucional:</label>
                <input type="email" id="correoElectronico" name="correoElectronico" value="<%= empleado.getCorreo_electronico() %>" required>
            </div>
            <div class="input">
                <label for="contraseña">Contraseña:</label>
                <input type="text" id="contraseña" name="contraseña" value="">
            </div>
        </div>
        <div class="form">

            <div class="input botones">
                <button type="button" onclick="return cancelarModificado('${pageContext.request.contextPath}/personnel-management')" class="btn btn-danger">Cancelar</button>
            </div>
            <div class="input botones">
                <button type="submit" class="btn btn-success">Guardar</button>
            </div>



        </div>

        <input type="hidden" name="alerta" id="alerta" value="<%= (session.getAttribute("alerta") != null) ? session.getAttribute("alerta") : "" %>">
        <% System.out.println("alerta = " + session.getAttribute("alerta")); %>
    </form>
</main>

<script src="${pageContext.request.contextPath}/js/js_general.js"></script>
<script src="${pageContext.request.contextPath}/js/Admin/js_modificarPersonal.js"></script>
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
