
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 *
 */
import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class CConexion {
    Connection conectar = null;
    String usuario = System.getenv("DB_USER");
    String contrasenia = System.getenv("DB_PASSWORD");
    String bd = System.getenv("DB_NAME");
    String ip = System.getenv("DB_HOST");
    String puerto = System.getenv("DB_PORT");
    
    String cadena = "jdbc:mysql://" + ip + ":" + puerto + "/" + bd;
    
    public Connection establecerConexion(){
        if(usuario == null || contrasenia == null || bd == null || ip == null || puerto == null){
            JOptionPane.showMessageDialog(null, "Faltan variables de entorno, revisa el archivo .env.example");
            return null;
        }

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            conectar = DriverManager.getConnection(cadena, usuario, contrasenia);
            JOptionPane.showMessageDialog(null, "Se ha conectado correctamente a la base de datos");
            
        }catch(Exception e){
           JOptionPane.showMessageDialog(null, "Error al conectarse a la base de datos, error " + e.toString());
        }
        
        return conectar;
    }
    
    
}
