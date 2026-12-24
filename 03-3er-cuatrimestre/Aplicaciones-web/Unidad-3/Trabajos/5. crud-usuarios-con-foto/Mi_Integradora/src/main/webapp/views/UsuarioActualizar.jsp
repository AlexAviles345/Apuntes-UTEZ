<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Usuario Actualizar</title>
</head>
<body>
    <h1>Usuario Actualizar</h1>
    <br/>

    <form action="usuario-actualizar" method="post" enctype="multipart/form-data">
        <input type="hidden" name="idUsuario" value="${usuario.idUsuario}">
        <input type="hidden" name="rutaFotoExistente" values="${usuario.foto}">

        <label for="nombre">Nombre: </label>
        <input type="text" id="nombre" name="nombre" value="${usuario.nombre}">
        <br/>

        <label for="correo">Correo: </label>
        <input type="email" id="correo" name="correo" value="${usuario.correo}">
        <br/>

        <label for="contrasena">Contraseña: </label>
        <input type="password" id="contrasena" name="contrasena" value="${usuario.contrasena}">
        <br/>

        <label for="foto">Foto de perfil: </label>
        <br/>
        <img src="${usuario.foto}" alt="Foto del perfil" style="max-width: 200px; max-height: 200px;">
        <br/>

        <input type="file" id="foto" name="foto">
        <br/>

        <input type="submit" value="Actualizar Usuario">
    </form>

</body>
</html>
