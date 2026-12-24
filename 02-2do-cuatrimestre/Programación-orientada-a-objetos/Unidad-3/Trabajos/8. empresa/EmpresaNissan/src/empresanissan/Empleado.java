/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package empresanissan;

/**
 *
 *
 */
import java.util.Scanner;
import java.util.Random;

public abstract class Empleado {
    Scanner leer = new Scanner(System.in);
    Random rdn = new Random();
    
    protected String idEmpleado;
    protected String status;
    protected String nombre;
    protected String fechaNacimiento;
    protected String puesto;
    protected double salario;
    protected String seguroSocial = "Inactivo";
    protected boolean existente = false;

    public abstract String[] consultarOpciones();
    
    public String getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(String id_empleado) {
        this.idEmpleado = id_empleado;
    }

    public String getStatus(){
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
    
    public boolean getExistente() {
        return existente;
    }
    
    public void setExistente(boolean existente) {
        this.existente = existente;
    }
    
    public String getSeguroSocial() {
        return seguroSocial;
    }

    public void setSeguroSocial(String seguroSocial) {
        this.seguroSocial = seguroSocial;
    }
    
    public void renunciar(){
        System.out.println("\nHas renunciado");
        status = "Inactivo";
    }
    
    //Se jubila el supervisor y asciende el empleado y el supervisor
    public void jubilacion(){
        System.out.println(nombre + " se ha jubilado");
        status = "Estatus";
    }
    
    public void pedirDatos(){
        System.out.print("Ingrese su nombre: ");
        nombre = leer.nextLine();
        System.out.print("Ingrese su fecha de nacimiento (DD/MM/YYYY): ");
        fechaNacimiento = leer.nextLine();
        
        idEmpleado = rdn.nextInt(9999) + "";
        existente = true;
    }
    
    public static double calcularSalario(AyudanteGeneral ayudante){
        int salario = 0;
        if(ayudante == null){
            salario = 1500;
        }
        else{
            if(ayudante.getTarea().equalsIgnoreCase("Mantenimiento de la maquinaria")){
                salario = 1500;
            }
            else if(ayudante.getTarea().equalsIgnoreCase("Asistencia en la linea de produccion")){
                salario = 2000;
            }
            else if(ayudante.getTarea().equalsIgnoreCase("Manipulacion de materiales")){
                salario = 1800;
            }
            
            if(ayudante.getDesempeño().equalsIgnoreCase("Bueno")){
                salario += 100;
            }
            else if(ayudante.getDesempeño().equalsIgnoreCase("Malo")){
                salario -= 200;
            }
        }
        return salario;
    }
    
    public String verInformacionEmpleado(Empleado e){
        String informacion;
        
        informacion = "\nINFORMACION \nId: " + e.getIdEmpleado()+ 
                "\nNombre: " + e.getNombre() + 
                "\nFecha de nacimiento: " + e.getFechaNacimiento() +
                "\nPuesto: " + e.getPuesto() + 
                "\nEstado: " + e.getStatus() + 
                "\nSalario: $" + e.getSalario();
                
        return informacion;
    }
    
    public String[] pasarDatosAscenso(){
        String[] datos = {idEmpleado,status,nombre,fechaNacimiento,String.valueOf(salario),seguroSocial,String.valueOf(existente)};
        return datos;
    }
    
    public void recibirDatosAscenso(String[] datos){
        idEmpleado = datos[0];
        status = datos[1];
        nombre = datos[2];
        fechaNacimiento = datos[3];
        salario = Double.parseDouble(datos[4]);
        seguroSocial = datos[5];
        existente = Boolean.parseBoolean(datos[6]);
    }
}
