package com.utez.edu.gestion_citas.dao;

import com.utez.edu.gestion_citas.models.DocumentoEstudianteBean;
import com.utez.edu.gestion_citas.utils.MySQLConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DocumentoEstudianteDAO {

    private static final String OBTENER_DOCUMENTOS = "SELECT * FROM documento_estudiante WHERE id_cita = ?;";

    private static final String INSERTAR_NUEVO_DOCUMENTO = "INSERT INTO " +
            "documento_estudiante(id_tipo_documento, nombre_documento, direccion, id_cita) " +
            "VALUES(?,?,?,?);";


    protected Connection getConnection() throws SQLException {
        return MySQLConnection.getConnection();
    }

    public List<DocumentoEstudianteBean> getAllDocumentosEstudiantes(int id_cita){
        List<DocumentoEstudianteBean> documentos = new ArrayList<DocumentoEstudianteBean>();
        try(Connection connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(OBTENER_DOCUMENTOS)){

            ps.setInt(1, id_cita);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                int id_documento = rs.getInt("id_documento");
                int id_tipo_documento = rs.getInt("id_tipo_documento");
                String nombre_documento = rs.getString("nombre_documento");
                String direccion_documento = rs.getString("direccion");
                int id_cita2 = rs.getInt("id_cita");

                documentos.add( new DocumentoEstudianteBean(id_documento, id_tipo_documento, nombre_documento,
                        direccion_documento, id_cita2) );
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return documentos;
    }

    public boolean insertNewDocument(DocumentoEstudianteBean documento) throws SQLException {
        boolean documentoGuardado = false;
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERTAR_NUEVO_DOCUMENTO)) {
            preparedStatement.setInt(1, documento.getId_tipo_documento());
            preparedStatement.setString(2, documento.getNombre_documento());
            preparedStatement.setString(3, documento.getDireccion_documento());
            preparedStatement.setInt(4, documento.getId_cita());

            documentoGuardado = preparedStatement.executeUpdate() > 0;

        } catch (SQLException e) {
            printSQLException(e);
        }

        return documentoGuardado;
    }

    private void printSQLException(SQLException ex) {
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
