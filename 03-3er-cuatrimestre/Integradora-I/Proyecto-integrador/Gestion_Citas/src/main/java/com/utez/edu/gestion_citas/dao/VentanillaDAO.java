package com.utez.edu.gestion_citas.dao;

import com.utez.edu.gestion_citas.models.CitaBean;
import com.utez.edu.gestion_citas.models.UsuarioBean;
import com.utez.edu.gestion_citas.models.VentanillaBean;
import com.utez.edu.gestion_citas.utils.MySQLConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VentanillaDAO {
    private static final String VENTANILLAS = "SELECT * FROM ventanilla;";
    private static final String VENTANILLA_CITA = "SELECT * FROM ventanilla WHERE numero_ventanilla = ?;";
    private static final String GET_ADMINISTRADOR = "SELECT nombre, apellido_paterno, apellido_materno FROM usuario WHERE id_usuario = ?;";
    private static final String VENTANILLAS_PERSONAL_DISPONIBLES = "SELECT numero_ventanilla " +
            "FROM ventanilla WHERE id_administrador IS NULL;";

    protected Connection getConnection() throws SQLException {
        return MySQLConnection.getConnection();
    }

    public VentanillaBean getVentanillaCita(int numero_ventanilla){
        VentanillaBean ventanilla = null;
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(VENTANILLA_CITA)) {
            ps.setInt(1, numero_ventanilla);

            ResultSet resultSet = ps.executeQuery();

            if (resultSet.next()) {
                ventanilla = new VentanillaBean();
                ventanilla.setNumero_ventanilla(resultSet.getInt("numero_ventanilla"));
                ventanilla.setHora_inicio_servicio(resultSet.getString("hora_inicio_servicio"));
                ventanilla.setHora_fin_servicio(resultSet.getString("hora_fin_servicio"));
                ventanilla.setId_administrador(resultSet.getInt("id_administrador"));

                // Se hace una nueva conexion para obtener el nombre de la persona que atiende la ventanilla
                try (Connection connection2 = getConnection();
                     PreparedStatement preparedStatement2 = connection2.prepareStatement(GET_ADMINISTRADOR)) {
                    preparedStatement2.setInt(1, ventanilla.getId_administrador());
                    ResultSet resultSet2 = preparedStatement2.executeQuery();

                    if (resultSet2.next()){
                        UsuarioBean administrador = new UsuarioBean();
                        administrador.setNombre(resultSet2.getString("nombre"));
                        administrador.setApellido_paterno(resultSet2.getString("apellido_paterno"));
                        administrador.setApellido_materno(resultSet2.getString("apellido_materno"));
                        administrador.crearNombreCompleto();

                        ventanilla.setNombre_administrador(administrador.getNombreCompleto());
                    }
                }
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return ventanilla;
    }

    public List<VentanillaBean> getAllVentanillas(){
        List<VentanillaBean> ventanillas = new ArrayList<VentanillaBean>();

        try(Connection connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(VENTANILLAS)) {

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                int numero_ventanilla = rs.getInt("numero_ventanilla");
                String hora_inicio_servicio = rs.getString("hora_inicio_servicio");
                String hora_fin_servicio = rs.getString("hora_fin_servicio");
                int id_administrador = rs.getInt("id_administrador");


                ventanillas.add(new VentanillaBean(numero_ventanilla, hora_inicio_servicio,
                        hora_fin_servicio, id_administrador));

            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return ventanillas;
    }

    // Este metodo se ocupa para traer las ventanillas disponibles mas la ventanilla que esta ocupando el empleado
    public List<Integer> getAllVentanillasPersonalDisponibles(int id_empleado){
        List<Integer> ventanillasDisponibles = new ArrayList<Integer>();

        try(Connection connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(VENTANILLAS)) {

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                // En la misma consulta se trae las ventanillas disponibles y la ventanilla del personal
                // seleccionado, por si tiene una
                if( id_empleado == rs.getInt("id_administrador" )
                        || rs.getInt("id_administrador") == 0){

                    int numero_ventanilla = rs.getInt("numero_ventanilla");

                    ventanillasDisponibles.add(numero_ventanilla);

                }

            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return ventanillasDisponibles;
    }

    public List<Integer> getAllVentanillasPersonalDisponibles(){
        List<Integer> ventanillasDisponibles = new ArrayList<Integer>();

        try(Connection connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(VENTANILLAS)) {

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                // En la misma consulta se trae las ventanillas disponibles y la ventanilla del personal
                // seleccionado, por si tiene una
                if( rs.getInt("id_administrador") == 0){

                    int numero_ventanilla = rs.getInt("numero_ventanilla");

                    ventanillasDisponibles.add(numero_ventanilla);

                }

            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return ventanillasDisponibles;
    }

}
