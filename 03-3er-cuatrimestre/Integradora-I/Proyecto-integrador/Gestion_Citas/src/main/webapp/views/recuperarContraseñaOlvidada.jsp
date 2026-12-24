<%@ page import="com.utez.edu.gestion_citas.models.UsuarioBean" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="icon" href="${pageContext.request.contextPath}/img/aguila.png" type="image/x-icon">
    <title>Cambiar contraseña</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/contra_interna.css">
</head>
<body>

<!-- Encabezado de la página-->
<header>
    <nav class="barra-superior">
        <!-- Aqui inicia las opciones del menú desplegable -->
        <ul id="nav" class="nav-list">
            <button id="cerrar" class="cerrar-menu"><img src="/img/x-lg.svg" class="icono"></img></button>
            <li><a href="">Perfil</a></li>
            <li><a href="">Citas pendientes</a></li>
            <li><a href="">Agendar nueva cita</a></li>
            <li><a href="">Historial de citas</a></li>
            <li><a href="">Manual de usuario</a></li>
            <li><a href="">Cerrar sesion</a></li>
        </ul>

        <div class="encabezado">
            <button id="abrir" class="abrir-menu"><img src="/img/list.svg" class="icono"></img></button>
            <h1 class="titulo">Contraseña</h1>
        </div>

        <img src="${pageContext.request.contextPath}/img/Logo-utez.png" alt="Logo UTEZ" class="logo">
    </nav>
</header>

<form action="recover-account-3" method="post" class="form">



    <section>
        <input type="text">
    </section>
</form>

<section>
    <div class="contenido">
        <h2>Cambiar contraseña</h2>

        <form action="recover-account-3" method="post" class="from">

            <div class="from__contraseña">

                <div>
                    <input id="contraseña_nueva1" name="contraseña_nueva1" type="password" placeholder="Contraseña nueva" class="new_contraseña" required>
                </div>
                <div>
                    <input id="contraseña_nueva2" name="contraseña_nueva2" type="password" placeholder="Repetir contraseña nueva" class="repeat_contraseña" required>
                </div>

            </div>

            <div class="from_boton">
                <input type="submit" class="cambiar" value="Cambiar contraseña">
            </div>

        </form>

    </div>
</section>

<script src="/js/js_general.js"></script>
<script src="${pageContext.request.contextPath}/js/js_recuperarContraseñaOlvidada.js"></script>
</body>
</html>