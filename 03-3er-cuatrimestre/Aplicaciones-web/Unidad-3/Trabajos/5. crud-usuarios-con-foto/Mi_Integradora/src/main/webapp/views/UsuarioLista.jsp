<%@ page import="com.utez.edu.mi_integradora.models.UsuarioBean" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Usuario Lista</title>
</head>
<body>
    <h1>Lista Usuarios</h1>
    <br/>
    <a href="views/UsuarioAgregar.jsp">Agregar usuario</a>
    <br/>
    <table border="1">
        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Correo</th>
            <th>Contraseña</th>
            <th>Foto</th>
            <th>Editar</th>
            <th>Eliminar</th>
        </tr>
        <%
            List<UsuarioBean> listaUsuarios = (List<UsuarioBean>) request.getAttribute("listaUsuarios");
            if(listaUsuarios != null){
                for (UsuarioBean usuario : listaUsuarios) {

        %>
            <tr>
                <td><%= usuario.getIdUsuario() %></td>
                <td><%= usuario.getNombre() %></td>
                <td><%= usuario.getCorreo() %></td>
                <td><%= usuario.getContrasena() %></td>
                <td><%= usuario.getFoto() %></td>
                <td><a href="usuario-data-actualizar?idUsuario=<%= usuario.getIdUsuario() %>">Editar</a></td>
                <td><a href="usuario-eliminar?idUsuario=<%= usuario.getIdUsuario() %>">Eliminar</a></td>
            </tr>
        <%
                }
            }
        %>
    </table>
</body>
</html>
