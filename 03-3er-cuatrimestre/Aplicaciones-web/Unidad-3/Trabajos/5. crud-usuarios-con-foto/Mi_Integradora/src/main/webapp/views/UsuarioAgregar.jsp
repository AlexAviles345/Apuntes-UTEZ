
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Agregar Usuario</title>
</head>
<body>
    <h1>Agregar usuario</h1>
    <br/>
    <!-- Como se maneja la parte de multimedia se pone la parte de enctype -->
    <form action="../usuario-agregar" method="post" enctype="multipart/form-data">
        <label for="nombre">Nombre: </label>
        <input type="text" id="nombre" name="nombre" placeholder="Nombre">
        <br/>
        <label for="correo">Correo: </label>
        <input type="email" id="correo" name="correo" placeholder="Correo">
        <br/>
        <label for="contrasena">Contraseña: </label>
        <input type="password" id="contrasena" name="contrasena" placeholder="Contraseña">
        <br/>
        <label for="foto">Foto:</label>
        <input type="file" id="foto" name="foto">
        <br/>
        <input type="submit" value="Agregar Usuario">
    </form>
</body>
</html>
