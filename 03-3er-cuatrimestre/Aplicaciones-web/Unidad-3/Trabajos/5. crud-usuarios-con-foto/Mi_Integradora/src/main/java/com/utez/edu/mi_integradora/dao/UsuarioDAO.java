package com.utez.edu.mi_integradora.dao;

import com.utez.edu.mi_integradora.models.UsuarioBean;
import com.utez.edu.mi_integradora.utils.MySQLConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// Aqui se tienen las sentencias sql
public class UsuarioDAO {
    private static final String USUARIO_LISTA = "SELECT * FROM usuario";
    private static final String USUARIO_AGREGAR = "INSERT INTO usuario (nombre, correo, contrasena, foto) VALUES(?, ?, ?, ?);";
    private static final String USUARIO_ELIMINAR = "DELETE FROM usuario WHERE idUsuario = ?";
    private static final String USUARIO_OBTENER = "SELECT * FROM usuario WHERE idUsuario = ?";
    private static final String USUARIO_ACTUALIZAR = "UPDATE usuario SET nombre = ?, correo = ?, contrasena = ?, foto = ? WHERE idUsuario = ?";

    protected Connection getConnection() throws SQLException {
        return MySQLConnection.getConnection();
    }

    public List<UsuarioBean> getAllUsuarios(){
        List<UsuarioBean> usuarios = new ArrayList<UsuarioBean>();
        try(Connection connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(USUARIO_LISTA)) {

            // Trae el preparestatement cuando se ejecute y guarda aqui
            ResultSet rs = ps.executeQuery();

            while(rs.next()) {
                int idUsuario = rs.getInt("idUsuario");
                String nombre = rs.getString("nombre");
                String correo = rs.getString("correo");
                String contrasena = rs.getString("contrasena");
                String foto = rs.getString("foto");

                usuarios.add( new UsuarioBean(idUsuario, nombre, correo, contrasena, foto));
            }
        } catch(SQLException e){
            e.printStackTrace();
        }
        return usuarios;
    }

    public boolean agregarUsuario(UsuarioBean usuario){
        try(Connection connection = getConnection();
        PreparedStatement ps = connection.prepareStatement(USUARIO_AGREGAR)) {
            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getCorreo());
            ps.setString(3, usuario.getContrasena());
            ps.setString(4, usuario.getFoto());
            return ps.executeUpdate() > 0;
        } catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    public boolean eliminarUsuario(int idUsuario) throws SQLException{
        boolean eliminado = false;
        try(Connection connection = getConnection();
        PreparedStatement ps = connection.prepareStatement(USUARIO_ELIMINAR)){
            ps.setInt(1, idUsuario);
            eliminado = ps.executeUpdate() > 0;
        }
        return eliminado;
    }

    public UsuarioBean selectUsuario(int idUsuario){
        UsuarioBean usuario = null;
        try(Connection connection = getConnection();
        PreparedStatement ps = connection.prepareStatement(USUARIO_OBTENER)){
            ps.setInt(1, idUsuario);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                String nombre = rs.getString("nombre");
                String correo = rs.getString("correo");
                String contrasena = rs.getString("contrasena");
                String foto = rs.getString("foto");

                usuario = new UsuarioBean(idUsuario, nombre, correo, contrasena, foto);
            }
        }catch (SQLException e) {
            e.printStackTrace();
        }
        return usuario;
    }

    public boolean updateUsuario(UsuarioBean usuario) throws SQLException{
        boolean actualizado = false;
        try(Connection connection = getConnection();
        PreparedStatement ps = connection.prepareStatement(USUARIO_ACTUALIZAR)){
            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getCorreo());
            ps.setString(3, usuario.getContrasena());
            ps.setString(4, usuario.getFoto());
            ps.setInt(5, usuario.getIdUsuario());
            actualizado = ps.executeUpdate() > 0;
        }
        return actualizado;
    }
}
