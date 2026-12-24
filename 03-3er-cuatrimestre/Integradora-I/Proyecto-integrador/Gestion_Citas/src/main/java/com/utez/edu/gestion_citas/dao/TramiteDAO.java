package com.utez.edu.gestion_citas.dao;

import com.utez.edu.gestion_citas.models.TramiteBean;
import com.utez.edu.gestion_citas.models.UsuarioBean;
import com.utez.edu.gestion_citas.utils.MySQLConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TramiteDAO {
    private static final String OBTENER_TRAMITES = "SELECT t.id_tramite, t.tipo_tramite, dr.id_documento_requerido, dr.nombre_documento \n" +
            "FROM tramite t LEFT JOIN tramite_has_documento_requerido tdr ON t.id_tramite = tdr.id_tramite \n" +
            "LEFT JOIN documento_requerido dr ON tdr.id_documento_requerido = dr.id_documento_requerido \n" +
            "ORDER BY t.id_tramite ASC;";


    protected Connection getConnection() throws SQLException {
        return MySQLConnection.getConnection();
    }


    public List<TramiteBean> getAllTramites(){
        List<TramiteBean> tramites = new ArrayList<TramiteBean>();
        try(Connection connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(OBTENER_TRAMITES)) {

            ResultSet rs = ps.executeQuery();

            int contador = 0;

            int id_tramite = 0;
            String tipo_tramite = "";
            List<Integer> id_documentos = null;
            List<String> documentos = null;

            while(rs.next()){

                //Inicializa todo la primera vez
                if(contador == 0){
                    id_tramite = rs.getInt("id_tramite");
                    tipo_tramite = rs.getString("tipo_tramite");
                    id_documentos = new ArrayList<Integer>();
                    documentos = new ArrayList<String>();
                }
                contador++;

                // Si el id es el mismo entonces solo se le agrega el nuevo documento al tipo del tramite
                if(id_tramite == rs.getInt("id_tramite")){
                    id_documentos.add(rs.getInt("id_documento_requerido"));
                    documentos.add(rs.getString("nombre_documento"));
                }
                // Si no, se manda toda a un arreglo de tipo tramite y se crea uno nuevo
                else{
                    tramites.add(new TramiteBean(id_tramite, tipo_tramite, id_documentos, documentos));

                    // Se adapta todo para el nuevo arreglo
                    id_documentos = new ArrayList<Integer>();
                    documentos = new ArrayList<String>();
                    id_tramite = rs.getInt("id_tramite");
                    tipo_tramite = rs.getString("tipo_tramite");
                }

            }

            // Ya que se terminó de recorrer todas las filas, se toma el tramite que quedó pendiente por agregar
            tramites.add(new TramiteBean(id_tramite, tipo_tramite, id_documentos, documentos));

        }catch (SQLException e){
            e.printStackTrace();
        }
        return tramites;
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
