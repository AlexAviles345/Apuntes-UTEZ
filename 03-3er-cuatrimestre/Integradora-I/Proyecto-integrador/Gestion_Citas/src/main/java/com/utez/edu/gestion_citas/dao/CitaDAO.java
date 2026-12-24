package com.utez.edu.gestion_citas.dao;

import com.utez.edu.gestion_citas.models.CarreraBean;
import com.utez.edu.gestion_citas.models.CitaBean;
import com.utez.edu.gestion_citas.models.UsuarioBean;
import com.utez.edu.gestion_citas.utils.MySQLConnection;

import java.sql.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class CitaDAO {
    private static final String CITAS_PENDIENTES_ESTUDIANTE = "SELECT c.*, t.tipo_tramite, ec.descripcion, et1.descripcion AS descripcion_documentos, " +
            "et2.descripcion AS descripcion_voucher FROM usuario u \n" +
            "INNER JOIN cita c ON u.id_usuario = c.id_usuario\n" +
            "INNER JOIN tramite t ON c.id_tramite = t.id_tramite \n" +
            "LEFT JOIN estatus_documento et1 ON c.id_estatus_documento = et1.id_estatus_documento\n" +
            "LEFT JOIN estatus_documento et2 ON c.pago_cita = et2.id_estatus_documento\n" +
            "INNER JOIN estatus_cita ec ON c.id_estatus_cita = ec.id_estatus_cita\n" +
            "WHERE c.id_usuario = ? AND ec.descripcion = 'En proceso' ORDER BY c.fecha_cita ASC, c.hora_cita ASC;";
    private static final String ULTIMA_CITA_AGENDADA_USUARIO = "SELECT * FROM cita WHERE " +
            "id_usuario = ? ORDER BY fecha_creacion DESC LIMIT 1";
    private static final String CITA_ESPECIFICA = "SELECT c.*, t.tipo_tramite, ec.descripcion, et1.descripcion AS descripcion_documentos, \n" +
            "et2.descripcion AS descripcion_voucher FROM cita c\n" +
            "INNER JOIN tramite t ON c.id_tramite = t.id_tramite \n" +
            "LEFT JOIN estatus_documento et1 ON c.id_estatus_documento = et1.id_estatus_documento\n" +
            "LEFT JOIN estatus_documento et2 ON c.pago_cita = et2.id_estatus_documento\n" +
            "INNER JOIN estatus_cita ec ON c.id_estatus_cita = ec.id_estatus_cita WHERE c.id_cita = ?;";
    private static final String CITA_ESPECIFICA2 = "SELECT c.*, t.tipo_tramite, ec.descripcion, " +
            "u.nombre, u.apellido_paterno, u.apellido_materno, u.matricula FROM usuario u \n" +
            "INNER JOIN cita c ON u.id_usuario = c.id_usuario\n" +
            "INNER JOIN tramite t ON c.id_tramite = t.id_tramite \n" +
            "INNER JOIN estatus_cita ec ON c.id_estatus_cita = ec.id_estatus_cita\n" +
            "WHERE c.id_cita = ?;";
    private static final String CANCELAR_CITA = "UPDATE cita SET id_estatus_cita = 1 WHERE id_cita = ?;";
    private static final String CITAS_EN_PROCESO = "SELECT c.id_cita, c.fecha_cita, c.hora_cita, " +
            "c.ventanilla_numero_ventanilla ,v.hora_inicio_servicio, v.hora_fin_servicio, " +
            "c.id_estatus_cita, ec.descripcion FROM cita c INNER JOIN ventanilla v ON c.ventanilla_numero_ventanilla = v.numero_ventanilla\n" +
            "INNER JOIN estatus_cita ec ON c.id_estatus_cita = ec.id_estatus_cita\n" +
            "WHERE ec.descripcion = 'En proceso' ORDER BY fecha_cita DESC;";
    private static final String CREAR_NUEVA_CITA = "INSERT INTO cita(id_tramite, id_usuario, " +
            "ventanilla_numero_ventanilla, fecha_creacion, fecha_cita, hora_cita, " +
            "id_estatus_cita, id_estatus_documento, pago_cita) VALUES(?, ?, ?, NOW(), ?, ?, 2, 3, 3);";
    private static final String GET_HISTORIAL_CITAS_ALUMNO = "SELECT c.fecha_cita, c.hora_cita, " +
            "t.tipo_tramite, ec.descripcion, c.fecha_creacion FROM cita c \n" +
            "INNER JOIN tramite t ON c.id_tramite = t.id_tramite \n" +
            "INNER JOIN estatus_cita ec ON ec.id_estatus_cita = c.id_estatus_cita\n" +
            "WHERE c.id_usuario = ? ORDER BY c.fecha_cita DESC, c.hora_cita DESC;";
    private static final String GET_HISTORIAL_CITAS_PERSONAL = "SELECT c.fecha_cita, c.hora_cita, " +
            "t.tipo_tramite, ec.descripcion, c.fecha_creacion FROM cita c \n" +
            "INNER JOIN tramite t ON c.id_tramite = t.id_tramite \n" +
            "INNER JOIN estatus_cita ec ON ec.id_estatus_cita = c.id_estatus_cita\n" +
            "INNER JOIN ventanilla v ON v.numero_ventanilla = c.ventanilla_numero_ventanilla\n" +
            "WHERE v.id_administrador = ? ORDER BY c.fecha_cita DESC, c.hora_cita DESC;";
    private static final String GET_CITAS_PENDIENTES_PERSONAL = "CALL listStaffAppointment(?, ?);";
    private static final String UPDATE_VALIDACION_DOCUMENTOS = "UPDATE cita SET id_estatus_documento = ?, " +
            "pago_cita = ?, observacion = ? WHERE id_cita = ?;";
    private static final String UPDATE_NUEVOS_DOCS = "UPDATE cita SET id_estatus_documento = 3 " +
            " WHERE id_cita = ?;";
    private static final String UPDATE_NUEVO_VOUCHER = "UPDATE cita SET pago_cita = 3 " +
            " WHERE id_cita = ?;";

    protected Connection getConnection() throws SQLException {
        return MySQLConnection.getConnection();
    }

    public CitaBean getCitaEspecifica(int id_cita){
        CitaBean cita = null;
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(CITA_ESPECIFICA)) {
            ps.setInt(1, id_cita);

            ResultSet resultSet = ps.executeQuery();

            if (resultSet.next()) {
                cita = new CitaBean();
                cita.setId_cita(resultSet.getInt("id_cita"));
                cita.setId_usuario(resultSet.getInt("id_usuario"));
                cita.setNumero_ventanilla(resultSet.getInt("ventanilla_numero_ventanilla"));
                cita.setFecha_cita(resultSet.getString("fecha_cita"));
                cita.setHora_cita(resultSet.getString("hora_cita"));
                cita.setId_tipo_tramite(resultSet.getInt("id_tramite"));
                cita.setTipo_tramite(resultSet.getString("tipo_tramite"));
                cita.setId_estatus_cita(resultSet.getInt("id_estatus_cita"));
                cita.setId_estatus_documentos(resultSet.getInt("id_estatus_documento"));
                cita.setEstatus_documentos(resultSet.getString("descripcion_documentos"));
                cita.setEstatus_cita(resultSet.getString("descripcion"));
                cita.setObservacion(resultSet.getString("observacion"));
                cita.setId_Pago_cita(resultSet.getInt("pago_cita"));
                cita.setEstatus_pago_cita(resultSet.getString("descripcion_voucher"));
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return cita;
    }

    public CitaBean getCitaEspecificaConDatosEstudiante(int id_cita){
        CitaBean cita = null;
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(CITA_ESPECIFICA2)) {
            ps.setInt(1, id_cita);

            ResultSet resultSet = ps.executeQuery();

            if (resultSet.next()) {
                cita = new CitaBean();
                cita.setId_cita(resultSet.getInt("id_cita"));
                cita.setId_usuario(resultSet.getInt("id_usuario"));
                cita.setNumero_ventanilla(resultSet.getInt("ventanilla_numero_ventanilla"));
                cita.setFecha_cita(resultSet.getString("fecha_cita"));
                cita.setHora_cita(resultSet.getString("hora_cita"));
                cita.setId_tipo_tramite(resultSet.getInt("id_tramite"));
                cita.setTipo_tramite(resultSet.getString("tipo_tramite"));
                cita.setId_estatus_cita(resultSet.getInt("id_estatus_cita"));
                cita.setEstatus_cita(resultSet.getString("descripcion"));
                cita.setObservacion(resultSet.getString("observacion"));
                cita.setId_Pago_cita(resultSet.getInt("pago_cita"));

                cita.setNombreEstudiante(UsuarioBean.crearNombreCompletoEst(
                        resultSet.getString("nombre"),
                        resultSet.getString("apellido_paterno"),
                        resultSet.getString("apellido_materno")));
                cita.setMatriculaEstudiante(resultSet.getString("matricula"));
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return cita;
    }

    // Este metodo obtiene la ultima cita que se acaba de agendar
    public CitaBean getUltimaCitaAgendada(int id_cita){
        CitaBean cita = null;
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(ULTIMA_CITA_AGENDADA_USUARIO)) {
            ps.setInt(1, id_cita);

            ResultSet resultSet = ps.executeQuery();

            if (resultSet.next()) {
                cita = new CitaBean();
                cita.setId_cita(resultSet.getInt("id_cita"));
                cita.setId_tipo_tramite(resultSet.getInt("id_tramite"));
                cita.setId_usuario(resultSet.getInt("id_usuario"));
                cita.setNumero_ventanilla(resultSet.getInt("ventanilla_numero_ventanilla"));
                cita.setFecha_cita(resultSet.getString("fecha_creacion"));
                cita.setFecha_cita(resultSet.getString("fecha_cita"));
                cita.setHora_cita(resultSet.getString("hora_cita"));
                cita.setId_estatus_cita(resultSet.getInt("id_estatus_cita"));
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return cita;
    }

    public List<CitaBean> getAllCitasPendientes(int id_usuario){
        List<CitaBean> citas = new ArrayList<CitaBean>();

        try(Connection connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(CITAS_PENDIENTES_ESTUDIANTE)) {

            ps.setInt(1, id_usuario);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                int id_cita = rs.getInt("id_cita");
                int ventanilla_numero_ventanilla = rs.getInt("ventanilla_numero_ventanilla");
                String fecha_creacion_cita = rs.getString("fecha_creacion");
                String fecha_cita = rs.getString("fecha_cita");
                String hora_cita = rs.getString("hora_cita");
                int id_tipo_tramite = rs.getInt("id_tramite");
                String tipo_tramite = rs.getString("tipo_tramite");
                String estatus_documento = rs.getString("descripcion_documentos");
                int id_estatus = rs.getInt("id_estatus_cita");
                String estatus = rs.getString("descripcion");
                String estatus_pago = rs.getString("descripcion_voucher");

                citas.add(new CitaBean(id_cita, id_usuario, ventanilla_numero_ventanilla, fecha_creacion_cita,
                        fecha_cita, hora_cita, id_tipo_tramite, tipo_tramite, estatus_documento, id_estatus, estatus, estatus_pago));

            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return citas;
    }

    public boolean cancelarCita(int id_cita) throws SQLException{
        boolean eliminado = false;
        try(Connection connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(CANCELAR_CITA)){
            ps.setInt(1, id_cita);
            eliminado = ps.executeUpdate() > 0;
        }
        return eliminado;
    }

    public List<CitaBean> getAllCitasEnProceso(){
        List<CitaBean> citas = new ArrayList<CitaBean>();

        try(Connection connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(CITAS_EN_PROCESO)) {

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                int id_cita = rs.getInt("id_cita");
                String fecha_cita = rs.getString("fecha_cita");
                String hora_cita = rs.getString("hora_cita");
                int numero_ventanilla = rs.getInt("ventanilla_numero_ventanilla");
                String hora_inicio_servicio = rs.getString("hora_inicio_servicio");
                String hora_fin_servicio = rs.getString("hora_fin_servicio");
                int id_estatus = rs.getInt("id_estatus_cita");
                String estatus = rs.getString("descripcion");

                citas.add(new CitaBean(id_cita, fecha_cita, hora_cita, numero_ventanilla,
                        hora_inicio_servicio, hora_fin_servicio, id_estatus, estatus));

            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return citas;
    }

    public boolean agendarCita( CitaBean cita ){
        boolean agendado = false;
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(CREAR_NUEVA_CITA)) {

            preparedStatement.setInt(1, cita.getId_tipo_tramite());
            preparedStatement.setInt(2, cita.getId_usuario());
            preparedStatement.setInt(3, cita.getNumero_ventanilla());

            preparedStatement.setDate(4, cita.getFecha_citaSQL());
            preparedStatement.setTime(5, cita.getHora_citaSQL());

            agendado = preparedStatement.executeUpdate() > 0;


        } catch (SQLException e) {
            printSQLException(e);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        return agendado;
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

    public List<CitaBean> getHistorialCitasAlumno( int id_usuario, String tipo_usuario ){
        List<CitaBean> citas = new ArrayList<CitaBean>();

        if(tipo_usuario.equalsIgnoreCase("Alumno")){

            try(Connection connection = getConnection();
                PreparedStatement ps = connection.prepareStatement(GET_HISTORIAL_CITAS_ALUMNO)) {

                ps.setInt(1, id_usuario);

                ResultSet rs = ps.executeQuery();

                while(rs.next()){

                    String fecha_cita = rs.getString("fecha_cita");
                    String hora_cita = rs.getString("hora_cita");
                    String tipo_tramite = rs.getString("tipo_tramite");
                    String estatus = rs.getString("descripcion");

                    citas.add(new CitaBean(fecha_cita, hora_cita, tipo_tramite, estatus));

                }
            }catch (SQLException e){
                e.printStackTrace();
            }
        }
        else if(tipo_usuario.equalsIgnoreCase("Personal")){

            try(Connection connection = getConnection();
                PreparedStatement ps = connection.prepareStatement(GET_HISTORIAL_CITAS_PERSONAL)) {

                ps.setInt(1, id_usuario);

                ResultSet rs = ps.executeQuery();

                while(rs.next()){

                    String fecha_cita = rs.getString("fecha_cita");
                    String hora_cita = rs.getString("hora_cita");
                    String tipo_tramite = rs.getString("tipo_tramite");
                    String estatus = rs.getString("descripcion");

                    citas.add(new CitaBean(fecha_cita, hora_cita, tipo_tramite, estatus));

                }
            }catch (SQLException e){
                e.printStackTrace();
            }
        }

        return citas;
    }

    public List<CitaBean> getAllCitasPendientesPersonal(int id_administrador, String estado){
        List<CitaBean> citas = new ArrayList<CitaBean>();

        try(Connection connection = getConnection();
            PreparedStatement ps = connection.prepareStatement(GET_CITAS_PENDIENTES_PERSONAL)) {

            ps.setInt(1, id_administrador);
            ps.setString(2, estado);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                int id_cita = rs.getInt("id_cita");
                String tipo_tramite = rs.getString("tipo_tramite");
                String fecha_cita = rs.getString("fecha_cita");
                String hora_cita = rs.getString("hora_cita");
                String estatus_cita = rs.getString("descripcion");
                int pago_cita = rs.getInt("pago_cita");
                String estatus_documento = rs.getString("descripcion_documentos");
                String estatus_voucher = rs.getString("descripcion_voucher");

                citas.add(new CitaBean(id_cita, fecha_cita, hora_cita, tipo_tramite, estatus_cita, pago_cita, estatus_documento, estatus_voucher));

            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return citas;
    }

    public boolean actualizarValidacionDocumentosCita( CitaBean cita ){
        boolean validado = false;
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_VALIDACION_DOCUMENTOS)) {

            // Si los documentos estan aprobados y esta pagada la cita
            if(cita.getEstatus_documentos().equalsIgnoreCase("aprobados") &&
                    cita.getEstatus_pago_cita().equalsIgnoreCase("aprobado")){
                preparedStatement.setInt(1, 2); // Documentos aceptados
                preparedStatement.setInt(2, 2); // Pagado
                preparedStatement.setNull(3, java.sql.Types.VARCHAR); // Observacion
            }
            // Si los documentos estan aprobados y no esta pagada la cita
            else if(cita.getEstatus_documentos().equalsIgnoreCase("aprobados") &&
                    cita.getEstatus_pago_cita().equalsIgnoreCase("denegado")){
                preparedStatement.setInt(1, 2); // Documentos aceptados
                preparedStatement.setInt(2, 1); // No pagado
                preparedStatement.setString(3, cita.getObservacion()); // Observacion
            }
            // Si los documentos no estan aprobados y ya esta pagada la cita
            else if(cita.getEstatus_documentos().equalsIgnoreCase("denegados") &&
                    cita.getEstatus_pago_cita().equalsIgnoreCase("aprobado")){
                preparedStatement.setInt(1, 1); // Documentos no aceptados
                preparedStatement.setInt(2, 2); // Pagado
                preparedStatement.setString(3, cita.getObservacion()); // Observacion
            }
            // Si no esta ni aprobado ni los documentos estan bien
            else{
                preparedStatement.setInt(1, 1); // Documentos no aceptados
                preparedStatement.setInt(2, 1); // No pagado
                preparedStatement.setString(3, cita.getObservacion()); // Observacion
            }
            preparedStatement.setInt(4, cita.getId_cita());

            validado = preparedStatement.executeUpdate() > 0;

        } catch (SQLException e) {
            printSQLException(e);
        }
        return validado;
    }

    public boolean nuevosDocumentosAdjuntados( int id_cita, boolean docs, boolean voucher ){
        boolean adjuntados = false;
        String CONSULTA = "";

        if(docs){

            try (Connection connection = getConnection();
                 PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_NUEVOS_DOCS)) {

                preparedStatement.setInt(1, id_cita);

                adjuntados = preparedStatement.executeUpdate() > 0;

            } catch (SQLException e) {
                printSQLException(e);
            }

        }

        if(voucher){

            try (Connection connection = getConnection();
                 PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_NUEVO_VOUCHER)) {

                preparedStatement.setInt(1, id_cita);

                adjuntados = preparedStatement.executeUpdate() > 0;

            } catch (SQLException e) {
                printSQLException(e);
            }
        }

        return adjuntados;
    }

}
