
<%@ page import="com.utez.edu.gestion_citas.models.CarreraBean" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>


<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="icon" href="${pageContext.request.contextPath}/img/aguila.png" type="image/x-icon">
    <title>Crear cuenta</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/internal_pages.css">
</head>
<body>
<!-- Encabezado de la página -->
<header>
    <nav class="barra-superior">

        <div class="encabezado">
            <h1 class="titulo">Crear cuenta</h1>
        </div>

        <img src="${pageContext.request.contextPath}/img/Logo-utez.png" alt="Logo UTEZ" class="logo">
    </nav>
</header>

<!-- Lugar donde el usuario llena sus datos para crear su cuenta -->
<main>
    <form action="crear-cuenta" method="post" class="contenido primer-contenido separacion1 texto">
        <p class="contenido-centrado titulo-texto">Datos personales</p>
        <hr>
        <div class="campos">
            <div>
                <label for="name">Nombre(s):</label>
                <input type="text" id="name" name="name" required>
            </div>

            <div>
                <label for="last_name1">Apellido paterno:</label>
                <input type="text" id="last_name1" name="last_name1" required>
            </div>

            <div>
                <label for="last_name2">Apellido materno:</label>
                <input type="text" id="last_name2" name="last_name2">
            </div>
        </div>


        <p class="contenido-centrado titulo-texto nuevo-contenido">Datos escolares</p>

        <div class="campos">

            <div>
                <label for="studies">Grado de estudios: </label>
                <select name="studies" id="studies" onchange="filterOption()">
                    <option value="" disabled selected></option>
                    <option value="TSU">Técnico Superior Universitario</option>
                    <option value="Ingenieria/Licenciatura">Ingenieria/Licenciatura</option>
                </select>
            </div>

            <div>
                <label for="career">Carrera:</label>
                <select name="career" id="career">
                    <option value="" disabled selected></option>
                    <%
                        List<CarreraBean> listaCarreras = (List<CarreraBean>) request.getAttribute("listaCarreras");
                        if (listaCarreras != null) {
                            for (CarreraBean carrera : listaCarreras){
                    %>
                    <option value="<%= carrera.getId_carrera() %>"><%= carrera.getNombre_carrera() %></option>
                    <% }
                    }%>
                </select>
            </div>

            <div>
                <label for="quarter">Cuatrimestre:</label>
                <select name="quarter" id="quarter">
                    <option value="" disabled selected></option>
                </select>
            </div>

            <div>
                <label for="group">Grupo:</label>
                <select name="group" id="group">
                    <option value="" disabled selected></option>
                    <option value="A">A</option>
                    <option value="B">B</option>
                    <option value="C">C</option>
                    <option value="D">D</option>
                    <option value="E">E</option>
                    <option value="F">F</option>
                    <option value="G">G</option>
                    <option value="H">H</option>
                </select>
            </div>

        </div>

        <div class="campos">
            <div>
                <label for="tuition">Matrícula:</label>
                <input type="text" id="tuition" name="tuition" required>
            </div>

            <div>
                <label for="email">Correo institucional:</label>
                <input type="text" id="email" name="email" required>
            </div>
            <div>
                <label for="password">Contraseña:</label>
                <input type="password" id="password" name="password" required>
            </div>
            <div>
                <label for="password2">Repite la contraseña:</label>
                <input type="password" id="password2" name="password2" required>
            </div>
        </div>

        <div class="contenido-centrado">
            <input type="submit" name="crear_cuenta" id="crear_cuenta" class="boton1" value="Crear cuenta">
        </div>

        <input type="hidden" name="alerta" id="alerta" value="<%= (session.getAttribute("alerta") != null) ? session.getAttribute("alerta") : "" %>">
        <% System.out.println("notificacion = " + request.getAttribute("alerta")); %>

    </form>
</main>

<script src="${pageContext.request.contextPath}/js/js_crearCuenta.js"></script>
<%
    if (session != null && session.getAttribute("alerta") != null) {
        session.removeAttribute("alerta");
        session.invalidate(); // Invalidar la sesión que sirvio para mandar la notificacion
    }
%>

</body>
</html>