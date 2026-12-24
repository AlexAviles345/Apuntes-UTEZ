<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="icon" href="${pageContext.request.contextPath}/img/aguila.png" type="image/x-icon">
    <title>Citas</title>
    <link rel="stylesheet" href="">
</head>
<body>
<!-- Encabezado de la página-->
<header>
    <nav class="barra-superior">
        <!-- Aqui inicia las opciones del menú desplegable -->
        <ul id="nav" class="nav-list">
            <button id="cerrar" class="cerrar-menu"><img src="${pageContext.request.contextPath}//img/x-lg.svg" class="icono"></img></button>
            <li><a href="">Perfil</a></li>
            <li><a href="">Citas pendientes</a></li>
            <li><a href="">Agendar nueva cita</a></li>
            <li><a href="">Historial de citas</a></li>º
            <li><a href="">Manual de usuario</a></li>
            <li><a href="">Cerrar sesion</a></li>
        </ul>

        <div class="encabezado">
            <button id="abrir" class="abrir-menu"><img src="/img/list.svg" class="icono"></img></button>
            <h1 class="titulo">Citas</h1>
        </div>

        <img src="/img/Logo-utez.png" alt="Logo UTEZ" class="logo">
    </nav>
</header>
<!-------------------------------------------------------------------------->

<h2>Citas programadas</h2>

<section>
    <div class="contenido">
        <div class="caja">
            <div>
                <button class="tramite">
                    <p>Tramite:</p>
                    <p>Fecha:</p>
                    <p>Documentos:</p>
                </button>
                <button class="tramite">
                    <p>Tramite:

                    </p>
                    <p>Fecha:</p>
                    <p>Documentos:</p>
                </button>

                <button class="tramite">
                    <p>Tramite:</p>
                    <p>Fecha:</p>
                    <p>Documentos:</p>
                </button>

                <button class="tramite">
                    <p>Tramite:</p>
                    <p>Fecha:</p>
                    <p>Documentos:</p>
                </button>
            </div>
        </div>
        <div class="caja">
            <div>
                <button class="tramite">
                    <p>Tramite:</p>
                    <p>Fecha:</p>
                    <p>Documentos:</p>
                </button>

                <button class="tramite">
                    <p>Tramite:</p>
                    <p>Fecha:</p>
                    <p>Documentos:</p>
                </button>

                <button class="tramite">
                    <p>Tramite:</p>
                    <p>Fecha:</p>
                    <p>Documentos:</p>
                </button>

                <button class="tramite">
                    <p>Tramite:</p>
                    <p>Fecha:</p>
                    <p>Documentos:</p>
                </button>
            </div>
        </div>


    </div>
</section>

<script src="/js/perfil.js"></script>
</body>
</html>
