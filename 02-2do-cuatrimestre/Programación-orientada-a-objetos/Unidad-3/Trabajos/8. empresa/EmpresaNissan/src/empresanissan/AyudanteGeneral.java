/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package empresanissan;

/**
 *
 *
 */
public class AyudanteGeneral extends Empleado{
    private String desempeño;
    private String tarea;
    String puesto = "Ayudante General";
    String[] opcionesAyudante = {"Consultar su informacion", "Trabajar", "Renunciar", "Jubilarse", "Salir"};
    
    @Override
    public String[] consultarOpciones(){
        return opcionesAyudante;
    }

    public String getDesempeño() {
        return desempeño;
    }

    public void setDesempeño(String desempeño) {
        this.desempeño = desempeño;
    }

    public String getTarea() {
        return tarea;
    }

    public void setTarea(String tarea) {
        this.tarea = tarea;
    }
    
    public void Trabajar(){
        System.out.println("\n" + nombre + " realiza " + tarea);
    }
    
}
