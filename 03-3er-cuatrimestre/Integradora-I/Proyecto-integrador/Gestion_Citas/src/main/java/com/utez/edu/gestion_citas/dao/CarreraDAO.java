package com.utez.edu.gestion_citas.dao;

import com.utez.edu.gestion_citas.models.CarreraBean;
import com.utez.edu.gestion_citas.models.UsuarioBean;
import com.utez.edu.gestion_citas.utils.MySQLConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CarreraDAO {

    private static final String CARRERAS_LISTA = " SELECT * FROM carrera;";

    protected Connection getConnection() throws SQLException {
        return MySQLConnection.getConnection();
    }

    public List<CarreraBean> getAllCarreras(){
        List<CarreraBean> carreras = new ArrayList<CarreraBean>();

        try(Connection connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(CARRERAS_LISTA)) {

            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                int id_carrera = rs.getInt("id_carrera");
                String carrera = rs.getString("nombre_carrera");
                String tipo_carrera = rs.getString("tipo_carrera");

                carreras.add(new CarreraBean(id_carrera, carrera, tipo_carrera));

            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return carreras;
    }
}
