<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="icon" href="${pageContext.request.contextPath}/img/aguila.png" type="image/x-icon">
    <title>Document</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/contra_externa.css">
</head>
<body>
<div>
    <section>
        <head>
            <img src="${pageContext.request.contextPath}/img/Logo-utez.png" alt="UTEZ Logo" class="logo">
        </head>
    </section>

    <section>
        <div class="Contenido">

            <h1>Ingrese su correo electrónico para recuperar su cuenta: </h1>

            <hr>

            <form action="recover-account-1" method="post" class="from">

                <div class="from__email">
                    <input type="email" id="correo" name="correo" placeholder="Ingresa el correo electronico" class="email">
                </div>

                <hr>

                <div class="from_boton">
                    <a class="cancelar" href="${pageContext.request.contextPath}/index.jsp">Cancelar</a>

                    <input type="submit" class="continuar" value="Continuar">
                </div>

            </form>

        </div>
    </section>

</div>
<script src="${pageContext.request.contextPath}/js/js_ingresarCorreo.js"></script>
</body>
</html>