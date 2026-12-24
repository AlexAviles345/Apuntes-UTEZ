<%@ page import="com.utez.edu.gestion_citas.models.UsuarioBean" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="icon" href="${pageContext.request.contextPath}/img/aguila.png" type="image/x-icon">
    <title>Código de seguridad</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/contra_externa.css">
</head>
<body>
<% UsuarioBean user = (UsuarioBean) session.getAttribute("usuarioApoyo"); %>

<div>
    <!-- Estos input sirven para guardar los valores correspondientes del usuario y mandarlos despues -->
    <input type="hidden" id="correo" name="correo" value="<%= user.getCorreo_electronico() %>">
    <input type="hidden" id="id_usuario" name="id_usuario" value="<%= user.getId_usuario() %>">

    <input type="hidden" id="error_codigo" name="error_codigo" value="<%= request.getParameter("error") != null && request.getParameter("error").equals("true") ? "true" : "false"%>">

    <section>
        <head>
            <img src="${pageContext.request.contextPath}/img/Logo-utez.png" alt="UTEZ Logo" class="logo">
        </head>
    </section>

    <section>
        <div class="Contenido">

            <h1>Ingresa  el código de seguridad</h1>

            <hr>

            <h2>Se envió un código a tu correo electrónico: <%= user.getCorreo_electronico() %></h2>

            <form id="form_codigo_seguridad" class="from" method="post">

                <div class="from__codigo">
                    <input id="code" name="code" type="text" placeholder="Ingresa el codigo" class="codigo" maxlength="6" pattern="\d{6}" required>

                    <div class="enviar_codigo">
                        <h3 class="no_recivio">¿No recibiste el código?</h3>
                        <a class="volver_enviar" href="#" onclick="submitForm('recover-account-1?correo=<%= user.getCorreo_electronico() %>', 'POST', 'form_codigo_seguridad'); return false;">Volver a enviar el codigo</a>
                    </div>

                </div>

                <hr>

                <div class="from_boton">
                    <a class="cancelar" href="${pageContext.request.contextPath}/index.jsp">Cancelar</a>
                    <input type="submit" class="continuar" value="Continuar" onclick="submitForm('recover-account-2', 'POST', 'form_codigo_seguridad');">
                </div>

            </form>

        </div>
    </section>

</div>
<script src="${pageContext.request.contextPath}/js/js_codigoSeguridad.js"></script>
</body>
</html>