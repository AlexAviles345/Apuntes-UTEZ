
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.sql.CallableStatement;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 *
 */
public class CAlumnos {
    
    int codigo;
    String nombresAlumno;
    String apellidosAlumno;

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombresAlumno() {
        return nombresAlumno;
    }

    public void setNombresAlumno(String nombresAlumno) {
        this.nombresAlumno = nombresAlumno;
    }

    public String getApellidosAlumno() {
        return apellidosAlumno;
    }

    public void setApellidosAlumno(String apellidosAlumno) {
        this.apellidosAlumno = apellidosAlumno;
    }
    
    public void InsertarAlumno(JTextField paramNombres, JTextField paramApellidos){
        setNombresAlumno(paramNombres.getText());
        setApellidosAlumno(paramApellidos.getText());
        
        CConexion objetoConexion = new CConexion();
        
        String consulta = "INSERT INTO Alumnos (nombres, apellidos) VALUES(?,?);";
        
        try{
            CallableStatement cs = objetoConexion.establecerConexion().prepareCall(consulta);
            
            cs.setString(1, getNombresAlumno());
            cs.setString(2, getApellidosAlumno());
            //Minuto 40
            cs.execute();
            
            JOptionPane.showMessageDialog(null, "Se conecto correctamente el alumno");
            
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "No se conecto correctamente el , error: " + e.toString());
        }
        
    }
    
}
