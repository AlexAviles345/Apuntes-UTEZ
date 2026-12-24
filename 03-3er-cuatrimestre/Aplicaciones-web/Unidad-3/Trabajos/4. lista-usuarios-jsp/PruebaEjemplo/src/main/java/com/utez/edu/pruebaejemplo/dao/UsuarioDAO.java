package com.utez.edu.pruebaejemplo.dao;

import com.utez.edu.pruebaejemplo.models.UsuarioBean;
import com.utez.edu.pruebaejemplo.utils.MySQLConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    private static final String SELECT_ALL_USERS = "SELECT * FROM  Usuario";

    protected Connection getConnection() throws SQLException {
        return MySQLConnection.getConnection();
    }


    public List<UsuarioBean> selectAllUsers() {
        List<UsuarioBean> usuarios = new ArrayList<>();
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_USERS)) {
            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {
                int idUser = rs.getInt("idUser");
                String nombre = rs.getString("nombre");
                int edad = rs.getInt("edad");
                usuarios.add(new UsuarioBean(idUser, nombre, edad));
            }
        } catch (SQLException e) {
            printSQLException(e);
        }
        return usuarios;
    }

    private void printSQLException (SQLException ex){
        for (Throwable e : ex) {
            if (e instanceof SQLException) {
                e.printStackTrace(System.err);
                System.err.println("SQLState: " + ((SQLException) e).getSQLState());
                System.err.println("Error Code: " + ((SQLException) e).getErrorCode());
                System.err.println("Message: " + e.getMessage());
                Throwable t = ex.getCause();
                while (t != null) {
                    System.out.println("Cause: " + t);
                    t = t.getCause();
                }
            }
        }
    }
}

