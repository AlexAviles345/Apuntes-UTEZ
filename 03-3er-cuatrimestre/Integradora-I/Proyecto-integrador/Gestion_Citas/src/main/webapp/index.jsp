<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <link rel="icon" href="${pageContext.request.contextPath}/img/aguila.png" type="image/x-icon">
  <title>Inicio de Sesión - UTEZ</title>
  <link rel="stylesheet" href="css/external_pages.css">
</head>
<body>
<div class="login-container">

  <!-- Titulo con logo de la UTEZ -->
  <head>
    <img src="img/Logo-utez.png" alt="UTEZ Logo" class="logo">
    <h2 class="titulo-login">Inicio de sesión</h2>

    <%-- Verificar si hay un error de inicio de sesión --%>
    <% if ("true".equals(request.getParameter("error"))) { %>
    <p>Inicio de sesión fallido</p>
    <br/>
    <% } %>

  </head>

  <!-- Recuadro para llenar los datos de inicio de sesión -->
  <main>

    <form action="user-login" method="post">

      <label for="username" class="label-login">Usuario:</label>
      <input type="email" id="username" name="username" class="cuadro-texto" required>

      <label for="password" class="label-login">Contraseña:</label>
      <input type="password" id="password" name="password" class="cuadro-texto" required>

      <a href="recover-account-1" class="forgot-password" >Olvidé mi contraseña</a>

      <button type="submit" class="login-button">Iniciar sesión</button>
    </form>

    <a href="crear-cuenta" class="create-account">Crear nueva cuenta</a>

  </main>

</div>
</body>
</html>
