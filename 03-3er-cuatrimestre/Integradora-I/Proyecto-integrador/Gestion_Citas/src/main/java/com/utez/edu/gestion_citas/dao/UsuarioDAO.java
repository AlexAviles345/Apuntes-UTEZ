package com.utez.edu.gestion_citas.dao;

import com.utez.edu.gestion_citas.models.CitaBean;
import com.utez.edu.gestion_citas.models.UsuarioBean;
import com.utez.edu.gestion_citas.utils.MySQLConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;



public class UsuarioDAO {
    private static final String USUARIO_LISTA = "SELECT * FROM usuario";
    private static final String LOGIN_USER = "SELECT u.*, t.nombre_tipo_usuario, c.nombre_carrera FROM carrera c RIGHT JOIN usuario u ON c.id_carrera = u.id_carrera\n" +
            "INNER JOIN tipo_usuario t ON u.id_tipo_usuario = t.id_tipo_usuario WHERE u.correo_electronico = ? AND u.contraseña = sha2( ?, 256);";
    private static final String GET_VENTANILLA = "SELECT numero_ventanilla FROM ventanilla WHERE id_administrador = ?;";
    private static final String INSERT_STUDENTS_SQL = "INSERT INTO usuario(matricula, nombre, apellido_paterno, apellido_materno, id_carrera, cuatrimestre, grupo, numero_telefono, correo_electronico, contraseña, id_tipo_usuario, estado,fecha_creacion)" +
            " VALUES (?, ?, ?, ?, ?, ?, ?, null, ?, sha2( ?, 256), 3, 2, NOW());";
    private static final String VERIFICAR_USO_CORREO = "SELECT id_usuario, correo_electronico FROM usuario WHERE correo_electronico = ?;";
    private static final String ACTUALIZAR_CONTRASEÑA_USUARIO = "UPDATE usuario SET contraseña = ? WHERE id_usuario = ?;";
    private static final String GET_USER_EMAIL = "SELECT id_usuario, correo_electronico, contraseña " +
            "FROM usuario WHERE correo_electronico = ?;";
    private static final String CREATE_NEW_CODE_RECUPERATION = "INSERT INTO codigo_recuperacion(id_usuario, fecha_codigo, codigo) VALUES(?, NOW(), ?);";
    private static final String DELETE_OLD_CODE_RECUPERATION = "DELETE FROM codigo_recuperacion WHERE id_usuario = ?; ";
    private static final String VERIFICAR_CODIGO_RECUPERACION = "SELECT * FROM codigo_recuperacion WHERE id_usuario = ?;";
    private static final String GET_ALL_EMPLEADOS = "SELECT u.id_usuario, u.nombre, u.apellido_paterno, " +
            "u.apellido_materno, v.numero_ventanilla FROM usuario u LEFT JOIN ventanilla v " +
            "ON u.id_usuario = v.id_administrador WHERE id_tipo_usuario = 2 AND estado = 1;\n";
    private static final String QUIT_ADMIN_VENTANILLA = "UPDATE ventanilla SET id_administrador = null " +
            "WHERE id_administrador = ?;";
    private static final String DELETE_PERSONNEL = "UPDATE usuario SET estado = 0 " +
            "WHERE id_tipo_usuario = 2 AND id_usuario = ?;\n";
    private static final String GET_PERSONNEL_BY_ID = "SELECT u.*, tu.nombre_tipo_usuario, v.numero_ventanilla FROM usuario u \n" +
            "INNER JOIN tipo_usuario tu ON u.id_tipo_usuario = tu.id_tipo_usuario\n" +
            "LEFT JOIN ventanilla v ON u.id_usuario = v.id_administrador\n" +
            "WHERE u.id_usuario = ? AND tu.id_tipo_usuario = 2;";
    private static final String UPDATE_DATA_PERSONNEL = "UPDATE usuario SET nombre = ?, apellido_paterno = ?, \n" +
            "apellido_materno = ?, hora_descanso_personal = ?, correo_electronico = ?,\n" +
            "contraseña = ? WHERE id_usuario = ?;";
    private static final String UPDATE_ADMIN_VENTANILLA = "UPDATE ventanilla " +
            "SET id_administrador = ? WHERE numero_ventanilla = ?;";
    private static final String SEARCH_PERSONNEL_BY_NAME = "SELECT u.id_usuario, u.nombre, u.apellido_paterno, u.apellido_materno, u.id_tipo_usuario, tu.nombre_tipo_usuario, v.numero_ventanilla\n" +
            "FROM usuario u INNER JOIN tipo_usuario tu ON u.id_tipo_usuario = tu.id_tipo_usuario\n" +
            "LEFT JOIN ventanilla v ON u.id_usuario = v.id_administrador\n" +
            "WHERE CONCAT( u.nombre, ' ' , u.apellido_paterno, ' ', u.apellido_materno ) LIKE ? \n" +
            "AND tu.nombre_tipo_usuario = ?;";
    private static final String INSERT_NEW_PERSONNEL = "INSERT INTO usuario(nombre, apellido_paterno, " +
            "apellido_materno, correo_electronico, contraseña, \n" +
            "id_tipo_usuario, estado, hora_descanso_personal, fecha_creacion) VALUES(\n" +
            "?, ?, ?, ?, SHA2(?, 256), 2, 1, ?, NOW());";
    private static final String SEARCH_STUDENT_BY_MATRICULA = "SELECT u.*, tu.nombre_tipo_usuario, " +
            "c.nombre_carrera FROM carrera c RIGHT JOIN usuario u ON c.id_carrera = u.id_carrera\n" +
            "INNER JOIN tipo_usuario tu ON u.id_tipo_usuario = tu.id_tipo_usuario \n" +
            "WHERE LOWER(u.matricula) LIKE ? \n" +
            "AND tu.nombre_tipo_usuario = ?;";
    private static final String VIEW_STUDENT = "SELECT u.*, t.nombre_tipo_usuario, c.nombre_carrera " +
            "FROM carrera c RIGHT JOIN usuario u ON c.id_carrera = u.id_carrera \n" +
            "INNER JOIN tipo_usuario t ON u.id_tipo_usuario = t.id_tipo_usuario \n" +
            "WHERE u.id_usuario = ?;";
    private static final String UPDATE_STATUS_USER= "UPDATE usuario SET estado = ? WHERE id_usuario = ?;";

    protected Connection getConnection() throws SQLException {
        return MySQLConnection.getConnection();
    }

    public List<UsuarioBean> getAllUsuarios(){
        List<UsuarioBean> usuarios = new ArrayList<UsuarioBean>();
        try(Connection connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(USUARIO_LISTA)){
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                int id_usuario = rs.getInt("id_usuario");
                String matricula = rs.getString("matricula");
                String nombre = rs.getString("nombre");
                String apellido_paterno = rs.getString("apellido_paterno");
                String apellido_materno = rs.getString("apellido_materno");
                int id_carrera = rs.getInt("id_carrera");
                String carrera = rs.getString("nombre_carrera");
                int cuatrimestre = rs.getInt("cuatrimestre");
                String grupo = rs.getString("grupo");
                String numero_telefono = rs.getString("numero_telefono");
                String correo_electronico = rs.getString("correo_electronico");
                String contraseña = rs.getString("contraseña");
                int id_tipo_usuario = rs.getInt("id_tipo_usuario");
                String tipo_usuario = rs.getString("nombre_tipo_usuario");
                int estado = rs.getInt("estado");
                String fecha_creacion = rs.getString("fecha_creacion");

                usuarios.add(new UsuarioBean(id_usuario, matricula, nombre, apellido_paterno,
                        apellido_materno, id_carrera, carrera,
                        cuatrimestre, grupo, numero_telefono, correo_electronico,
                        contraseña, id_tipo_usuario, tipo_usuario, estado, fecha_creacion));

            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return usuarios;
    }

    public UsuarioBean getUserByEmailAndPassword(String correo, String contrasena) throws SQLException {
        UsuarioBean usuario = null;
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(LOGIN_USER)) {
            preparedStatement.setString(1, correo);
            preparedStatement.setString(2, contrasena);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                usuario = new UsuarioBean();
                usuario.setId_usuario(resultSet.getInt("id_usuario"));
                usuario.setMatricula(resultSet.getString("matricula"));
                usuario.setNombre(resultSet.getString("nombre"));
                usuario.setApellido_paterno(resultSet.getString("apellido_paterno"));
                usuario.setApellido_materno(resultSet.getString("apellido_materno"));
                usuario.setCorreo_electronico(resultSet.getString("correo_electronico"));
                usuario.setId_tipo_usuario(resultSet.getInt("id_tipo_usuario"));
                usuario.setTipo_usuario(resultSet.getString("nombre_tipo_usuario"));
                usuario.setNumero_telefono(resultSet.getString("numero_telefono"));
                usuario.setContraseña(resultSet.getString("contraseña"));
                usuario.setEstado(resultSet.getInt("estado"));
                usuario.crearNombreCompleto();

                // Si el usuario es alumno, se trae los datos que le faltan
                if(usuario.getTipo_usuario().equals("alumno")){
                    usuario.setId_carrera(resultSet.getInt("id_carrera"));
                    usuario.setCarrera(resultSet.getString("nombre_carrera"));
                    usuario.setCuatrimestre(resultSet.getInt("cuatrimestre"));
                    usuario.setGrupo(resultSet.getString("grupo"));
                }
                // Si el usuario es personal, manda a traer la ventanilla la cual ocupa
                else if(usuario.getTipo_usuario().equals("personal")){
                    // Se trae tambien su hora de descanso
                    usuario.setHora_descanso_personal(resultSet.getString("hora_descanso_personal"));
                    try (Connection connection2 = getConnection();
                         PreparedStatement preparedStatement2 = connection2.prepareStatement(GET_VENTANILLA)) {
                        preparedStatement2.setString(1, usuario.getId_usuario() + "");
                        ResultSet resultSet2 = preparedStatement2.executeQuery();
                        if (resultSet2.next()){
                            usuario.setNumero_Ventanilla(resultSet2.getInt("numero_ventanilla"));
                        }
                    }
                }

            }
        }
        return usuario;
    }

    public void insertUser(UsuarioBean usuario) throws SQLException {
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_STUDENTS_SQL)) {
            preparedStatement.setString(1, usuario.getMatricula());
            preparedStatement.setString(2, usuario.getNombre());
            preparedStatement.setString(3, usuario.getApellido_paterno());

            // If para determinar si la hora de descanso queda nula o no
            if(usuario.getApellido_materno() == null || usuario.getApellido_materno().equals("")){
                preparedStatement.setNull(4, java.sql.Types.TIME);
            }
            else{
                preparedStatement.setString(4, usuario.getApellido_materno() );
            }

            preparedStatement.setInt(5, usuario.getId_carrera());
            preparedStatement.setInt(6, usuario.getCuatrimestre());
            preparedStatement.setString(7, usuario.getGrupo());
            preparedStatement.setString(8, usuario.getCorreo_electronico());
            preparedStatement.setString(9, usuario.getContraseña());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            printSQLException(e);
        }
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

    public boolean actualizarContraseñaUsuario(int id_usuario, String contraseñaEncriptada) throws SQLException{
        boolean actualizada = false;
        try(Connection connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(ACTUALIZAR_CONTRASEÑA_USUARIO)){
            ps.setString(1, contraseñaEncriptada);
            ps.setInt(2, id_usuario);
            actualizada = ps.executeUpdate() > 0;
        }
        return actualizada;
    }

    public UsuarioBean getUserByEmail(String correo) throws SQLException {
        UsuarioBean usuario = null;
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(GET_USER_EMAIL)) {

            preparedStatement.setString(1, correo);

            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                usuario = new UsuarioBean();
                usuario.setCorreo_electronico(correo);
                usuario.setId_usuario(resultSet.getInt("id_usuario"));
                usuario.setCorreo_electronico(resultSet.getString("correo_electronico"));
                usuario.setContraseña(resultSet.getString("contraseña"));
            }
        }
        return usuario;
    }

    public void setUserWithCode(int id_usuario, int codigo_recuperacion) throws SQLException {
        // Primero se borra en la base de datos algun codigo que se haya generado anteriormente
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(DELETE_OLD_CODE_RECUPERATION)) {
            preparedStatement.setInt(1, id_usuario);

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            printSQLException(e);
        }

        // luego se inserta el nuevo codigo generado
        try (Connection connection2 = getConnection();
             PreparedStatement preparedStatement2 = connection2.prepareStatement(CREATE_NEW_CODE_RECUPERATION)) {
            preparedStatement2.setInt(1, id_usuario);
            preparedStatement2.setInt(2, codigo_recuperacion);

            preparedStatement2.executeUpdate();
        } catch (SQLException e) {
            printSQLException(e);
        }
    }

    public boolean comprobarCodigoRecuperacion(int id_usuario, int codigo1) throws SQLException {

        boolean codigo_comprobado = false;

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(VERIFICAR_CODIGO_RECUPERACION)) {

            preparedStatement.setInt(1, id_usuario);

            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                int codigo2 = resultSet.getInt("codigo");
                if (codigo1 == codigo2) {
                    codigo_comprobado = true;
                }
            }
        }
        return codigo_comprobado;
    }

    public List<UsuarioBean> getAllEmpleados(){
        List<UsuarioBean> empleados = new ArrayList<UsuarioBean>();

        try(Connection connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(GET_ALL_EMPLEADOS)) {

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                int id_usuario = rs.getInt("id_usuario");
                String nombre = rs.getString("nombre");
                String apellido_paterno = rs.getString("apellido_paterno");
                String apellido_materno = rs.getString("apellido_materno");
                int numero_ventanilla = rs.getInt("numero_ventanilla");

                empleados.add(new UsuarioBean(id_usuario, nombre, apellido_paterno, apellido_materno,
                        numero_ventanilla));

            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return empleados;
    }

    public boolean deletePersonnel(int id_empleado) throws SQLException {
        boolean eliminado = false;

        // Primero se actualiza la tabla de ventanilla para quitarle el id del usuario
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(QUIT_ADMIN_VENTANILLA)) {

            preparedStatement.setInt(1, id_empleado);

            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            printSQLException(e);
        }

        // Despues se elimina el empleado en la tabla de usuario
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(DELETE_PERSONNEL)) {

            preparedStatement.setInt(1, id_empleado);

            eliminado = preparedStatement.executeUpdate() > 0;

        } catch (SQLException e) {
            printSQLException(e);
        }

        return eliminado;
    }

    // Este metodo obtiene toda la informacion del alumno
    public UsuarioBean getPersonnelByID(int id_usuario) {
        UsuarioBean empleado = null;
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(GET_PERSONNEL_BY_ID)) {
            ps.setInt(1, id_usuario);

            ResultSet resultSet = ps.executeQuery();

            if (resultSet.next()) {
                empleado = new UsuarioBean();
                empleado.setId_usuario(resultSet.getInt("id_usuario"));
                empleado.setNombre(resultSet.getString("nombre"));
                empleado.setApellido_paterno(resultSet.getString("apellido_paterno"));
                empleado.setApellido_materno(resultSet.getString("apellido_materno"));
                empleado.crearNombreCompleto();
                empleado.setNumero_telefono(resultSet.getString("numero_telefono"));
                empleado.setCorreo_electronico(resultSet.getString("correo_electronico"));
                empleado.setContraseña(resultSet.getString("contraseña"));
                empleado.setId_tipo_usuario(resultSet.getInt("id_tipo_usuario"));
                empleado.setTipo_usuario(resultSet.getString("nombre_tipo_usuario"));
                empleado.setEstado(resultSet.getInt("estado"));
                empleado.setFecha_creacion(resultSet.getString("fecha_creacion"));
                empleado.setHora_descanso_personal(resultSet.getString("hora_descanso_personal"));
                empleado.setNumero_Ventanilla(resultSet.getInt("numero_ventanilla"));
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return empleado;
    }

    public boolean updateDatosPersonal(UsuarioBean empleadoDatosNuevos, UsuarioBean empleadoDatosViejos){

        boolean actualizado = false;

        try(Connection connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(UPDATE_DATA_PERSONNEL)) {

            ps.setString(1, empleadoDatosNuevos.getNombre());
            ps.setString(2, empleadoDatosNuevos.getApellido_paterno());

            // If para determinar si el apellido materno queda nulo o no
            if(empleadoDatosNuevos.getApellido_materno() == null || empleadoDatosNuevos.getApellido_materno().equals("")){
                ps.setNull(3, java.sql.Types.VARCHAR);
            }
            else{
                ps.setString(3, empleadoDatosNuevos.getApellido_materno());
            }

            // If para determinar si la hora de descanso queda nula o no
            if(empleadoDatosNuevos.getHora_descanso_personal() == null || empleadoDatosNuevos.getHora_descanso_personal().equals("")){
                ps.setNull(4, java.sql.Types.TIME);
            }
            else{
                ps.setString(4, empleadoDatosNuevos.getHora_descanso_personal());
            }

            ps.setString(5, empleadoDatosNuevos.getCorreo_electronico());
            ps.setString(6, empleadoDatosNuevos.getContraseña());
            ps.setInt(7, empleadoDatosNuevos.getId_usuario());

            actualizado = ps.executeUpdate() > 0;

        }catch (SQLException e) {
            e.printStackTrace();
        }

        // Si se le asignó un numero de ventanilla
        if( empleadoDatosNuevos.getNumero_Ventanilla() != empleadoDatosViejos.getNumero_Ventanilla()){
            if(empleadoDatosNuevos.getNumero_Ventanilla() > 0){

                // Primero, se quita el id de administrador donde ya estuviera puesto
                try(Connection connection2 = getConnection();
                    PreparedStatement ps2 = connection2.prepareStatement(UPDATE_ADMIN_VENTANILLA)) {

                    ps2.setNull(1, java.sql.Types.INTEGER);
                    ps2.setInt(2, empleadoDatosViejos.getNumero_Ventanilla());

                    ps2.executeUpdate();

                }catch (SQLException e) {
                    e.printStackTrace();
                }

                // Luego se pone en la nueva ventaniilla
                try(Connection connection2 = getConnection();
                    PreparedStatement ps2 = connection2.prepareStatement(UPDATE_ADMIN_VENTANILLA)) {

                    ps2.setInt(1, empleadoDatosNuevos.getId_usuario());
                    ps2.setInt(2, empleadoDatosNuevos.getNumero_Ventanilla());

                    actualizado = ps2.executeUpdate() > 0;

                }catch (SQLException e) {
                    e.printStackTrace();
                }

            }else{

                try(Connection connection2 = getConnection();
                    PreparedStatement ps2 = connection2.prepareStatement(UPDATE_ADMIN_VENTANILLA)) {

                    ps2.setNull(1, java.sql.Types.INTEGER);
                    ps2.setInt(2, empleadoDatosViejos.getNumero_Ventanilla());

                    actualizado = ps2.executeUpdate() > 0;

                }catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

        return actualizado;
    }

    public List<UsuarioBean> getEmpleadosBuscados( String personaBuscada, String tipoUsuario ){
        List<UsuarioBean> usuariosEncontrados = new ArrayList<UsuarioBean>();

        try(Connection connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(SEARCH_PERSONNEL_BY_NAME)) {

            // Se hace la busqueda de esta manera ya que la consulta está usando un like be
            ps.setString(1, "%" + personaBuscada.toLowerCase() + "%");
            ps.setString(2, tipoUsuario);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                int id_usuario = rs.getInt("id_usuario");
                String nombre = rs.getString("nombre");
                String apellido_paterno = rs.getString("apellido_paterno");
                String apellido_materno = rs.getString("apellido_materno");
                int numero_ventanilla = rs.getInt("numero_ventanilla");

                usuariosEncontrados.add(new UsuarioBean(id_usuario, nombre, apellido_paterno, apellido_materno,
                        numero_ventanilla));

            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return usuariosEncontrados;
    }

    public boolean verificarExistenciaCorreo(String correo) {
        boolean existencia = false;
        UsuarioBean usuario = null;
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(VERIFICAR_USO_CORREO)) {

            preparedStatement.setString(1, correo);

            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                usuario = new UsuarioBean();
                usuario.setId_usuario(resultSet.getInt("id_usuario"));
                usuario.setCorreo_electronico(resultSet.getString("correo_electronico"));
            }

            if(usuario != null){
                existencia = true;
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return existencia;
    }

    public void insertNewPersonnel(UsuarioBean empleado) {

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_NEW_PERSONNEL)) {
            preparedStatement.setString(1, empleado.getNombre());
            preparedStatement.setString(2, empleado.getApellido_paterno());

            if(empleado.getApellido_materno() == null || empleado.getApellido_materno().equals("")){
                preparedStatement.setNull(3, java.sql.Types.VARCHAR);
            }
            else{
                preparedStatement.setString(3, empleado.getApellido_materno());
            }

            preparedStatement.setString(4, empleado.getCorreo_electronico());
            preparedStatement.setString(5, empleado.getContraseña());

            if(empleado.getHora_descanso_personal() == null || empleado.getHora_descanso_personal().equals("")){
                preparedStatement.setNull(6, java.sql.Types.TIME);
            }
            else{
                preparedStatement.setTime(6, empleado.getHora_descanso_personalSQL());
            }

            preparedStatement.executeUpdate();



        } catch (SQLException e) {
            printSQLException(e);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }



        // Si se le asigno una ventanilla, se actualaliza la tabla de ventanilla en la base de datos
        if(empleado.getNumero_Ventanilla() > 0){

            // Nueva conexion para obtener el id que se le fue asignado al usuario
            try (Connection connection2 = getConnection();
                 PreparedStatement preparedStatement2 = connection2.prepareStatement(GET_USER_EMAIL)) {

                preparedStatement2.setString(1, empleado.getCorreo_electronico());

                ResultSet resultSet = preparedStatement2.executeQuery();
                if (resultSet.next()) {
                    empleado.setId_usuario(resultSet.getInt("id_usuario"));
                }

            }
            catch (SQLException e){
                e.printStackTrace();
            }


            // A la ventanilla se le asigna el nuevo administrador en la bd
            try(Connection connection2 = getConnection();
                PreparedStatement ps2 = connection2.prepareStatement(UPDATE_ADMIN_VENTANILLA)) {

                ps2.setInt(1, empleado.getId_usuario());
                ps2.setInt(2, empleado.getNumero_Ventanilla());

                ps2.executeUpdate();

            }catch (SQLException e) {
                e.printStackTrace();
            }

        }


    }

    public List<UsuarioBean> getAlumnosBuscados( String matriculaBuscada, String tipoUsuario ){
        List<UsuarioBean> alumnosEncontrados = new ArrayList<UsuarioBean>();

        try(Connection connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(SEARCH_STUDENT_BY_MATRICULA)) {

            // Se hace la busqueda de esta manera ya que la consulta está usando un like be
            ps.setString(1, "%" + matriculaBuscada.toLowerCase() + "%");
            ps.setString(2, tipoUsuario);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                int id_usuario = rs.getInt("id_usuario");
                String nombre = rs.getString("nombre");
                String apellido_paterno = rs.getString("apellido_paterno");
                String apellido_materno = rs.getString("apellido_materno");
                String matricula = rs.getString("matricula");
                int cuatrimestre = rs.getInt("cuatrimestre");
                String grupo = rs.getString("grupo");
                String correo = rs.getString("correo_electronico");
                int estado = rs.getInt("estado");
                String carrera = rs.getString("nombre_carrera");


                alumnosEncontrados.add(new UsuarioBean(id_usuario, nombre, apellido_paterno, apellido_materno,
                        matricula, cuatrimestre, grupo, correo, estado, carrera));

            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return alumnosEncontrados;
    }

    public UsuarioBean getAlumnoPerfil(int id_alumno) throws SQLException {
        UsuarioBean usuario = null;
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(VIEW_STUDENT)) {

            preparedStatement.setInt(1, id_alumno);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                usuario = new UsuarioBean();
                usuario.setId_usuario(resultSet.getInt("id_usuario"));
                usuario.setMatricula(resultSet.getString("matricula"));
                usuario.setNombre(resultSet.getString("nombre"));
                usuario.setApellido_paterno(resultSet.getString("apellido_paterno"));
                usuario.setApellido_materno(resultSet.getString("apellido_materno"));
                usuario.setCorreo_electronico(resultSet.getString("correo_electronico"));
                usuario.setId_tipo_usuario(resultSet.getInt("id_tipo_usuario"));
                usuario.setTipo_usuario(resultSet.getString("nombre_tipo_usuario"));
                usuario.setNumero_telefono(resultSet.getString("numero_telefono"));
                usuario.setEstado(resultSet.getInt("estado"));
                usuario.crearNombreCompleto();
                usuario.setId_carrera(resultSet.getInt("id_carrera"));
                usuario.setCarrera(resultSet.getString("nombre_carrera"));
                usuario.setCuatrimestre(resultSet.getInt("cuatrimestre"));
                usuario.setGrupo(resultSet.getString("grupo"));

            }
        }
        return usuario;
    }

    public boolean updateEstadoUsuario(int id_usuario, int estado){

        boolean actualizado = false;

        try(Connection connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(UPDATE_STATUS_USER)) {

            ps.setInt(1, estado);
            ps.setInt(2, id_usuario);

            actualizado = ps.executeUpdate() > 0;

        }catch (SQLException e) {
            e.printStackTrace();
        }


        return actualizado;
    }

}
