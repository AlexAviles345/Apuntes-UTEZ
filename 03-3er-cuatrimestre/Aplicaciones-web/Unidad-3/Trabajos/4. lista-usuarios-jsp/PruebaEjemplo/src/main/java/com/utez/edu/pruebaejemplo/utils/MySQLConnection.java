package com.utez.edu.pruebaejemplo.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class MySQLConnection {
    private static final String BUNDLE_NAME = "db_connection";
    private static final ResourceBundle RESOURCE_BUNDLE = ResourceBundle.getBundle(BUNDLE_NAME);

    public static Connection getConnection() {
        Connection connection = null;
        try {
            String jdbcURL = RESOURCE_BUNDLE.getString("jdbc.url");
            String jdbcUsername = RESOURCE_BUNDLE.getString("jdbc.username");
            String jdbcPassword = RESOURCE_BUNDLE.getString("jdbc.password");
            Class.forName(RESOURCE_BUNDLE.getString("jdbc.driver"));
            connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return connection;
    }
}