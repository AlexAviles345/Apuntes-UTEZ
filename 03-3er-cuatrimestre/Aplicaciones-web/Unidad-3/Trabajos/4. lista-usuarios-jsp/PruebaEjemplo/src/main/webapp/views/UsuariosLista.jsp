<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, com.utez.edu.pruebaejemplo.models.UsuarioBean" %>
<html>
<head>
    <title>Lista de Usuarios</title>
</head>
<body>
<h1>Lista de Usuarios</h1>

<%-- Obtener el usuario desde la sesión --%>
<% UsuarioBean user = (UsuarioBean) session.getAttribute("user"); %>

<%-- Verificar si el usuario está en sesión --%>
<a href="views/userAdd.jsp">Agregar Nuevo Usuario</a>
<table border="1" cellpadding="10">
    <tr>
        <th>ID</th>
        <th>Nombre</th>
        <th>Edad</th>
        <th>Acciones</th>

    </tr>
    <%
        List<UsuarioBean> listUser = (List<UsuarioBean>) request.getAttribute("listUser");
        if (listUser != null) {
            for (UsuarioBean usuario : listUser) {
    %>
    <tr>

        <td><%= usuario.getIdusuario() %></td>
        <td><%= usuario.getNombre() %></td>
        <td><%= usuario.getEdad() %></td>
        <td>
            <a href="user-data-to-update?idUser=<%= usuario.getIdusuario() %>">Editar</a>
            <a href="user-delete?idUser=<%= usuario.getIdusuario() %>">Eliminar</a>
        </td>
    </tr>
    <%
            }
        }
    %>
</table>
</body>
</html>