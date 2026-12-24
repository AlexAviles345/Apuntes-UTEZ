/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package salarioempleado;

/**
 *
 *
 */
public abstract class Empleado {
    
    protected String nombre;
    protected double salarioPorHora;
    protected double salarioFinal;
    protected int horasTrabajadas;
    protected int horasExtras;
    
    // 0 = Normales, 1 = Dobles, 2 = Triples
    protected int[] horasArreglo = new int[3];
    
    public abstract double calcularSalario();

    public Empleado(String nombre, double salarioPorHora, int horasTrabajadas) {
        this.nombre = nombre;
        this.salarioPorHora = salarioPorHora;
        this.horasTrabajadas = horasTrabajadas;
    }

    public String getNombre() {
        return nombre;
    }

    public double getSalarioFinal() {
        return salarioFinal;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    
    
    
    public void calcularHoras(){
        if(horasTrabajadas <= 40){
            horasArreglo[0] = horasTrabajadas;
            horasArreglo[1] = 0;
            horasArreglo[2] = 0;
        }
        else if(horasTrabajadas > 40 && horasTrabajadas <= 50){
            horasArreglo[0] = 40;
            horasArreglo[1] = horasTrabajadas - 40;
            horasArreglo[2] = 0;
        }
        else if(horasTrabajadas > 50){
            horasArreglo[0] = 40;
            horasArreglo[1] = 10;
            horasArreglo[2] = horasTrabajadas - 50;
        }
        
        if(horasTrabajadas > 40){
            horasExtras = horasTrabajadas - 40;
        }
        else{
            horasExtras = 0;
        }
    }
    
    public String construirMensajeSalida(){
        return "Nombre: " + nombre + "\n" +
                "Cantidad de horas trabajadas: " + horasTrabajadas + " hrs\n" + 
                "Pago por hora: $" + salarioPorHora + "\n" +
                "Horas extras: " + horasExtras + " hrs\n" +
                "Salario final: $" + salarioFinal;
    }
    
    public static String tipoEmpleado(int horasTrabajadas){
        String tipoEmpleado = "";
        
        if(horasTrabajadas <= 40){
            tipoEmpleado = "EmpleadoHorarioNormal";
        }
        else if(horasTrabajadas > 40 && horasTrabajadas <= 50){
            tipoEmpleado = "EmpleadoHorarioDoble";
        }
        else if(horasTrabajadas > 50){
            tipoEmpleado = "EmpleadoHorarioTriple";
        }
        
        return tipoEmpleado;
    }
    
    public static String[] devolverArregloNombres( String[] nombres, String nombre ){
        String[] arreglo2;
        String[] arregloFinal;
        
        if(nombres == null){
            nombres = new String[1];
            nombres[0] = nombre;
            arregloFinal = nombres;
        }
        else{
            arreglo2 = new String[nombres.length+1];
            for(int i = 0; i < nombres.length; i++){
                arreglo2[i] = nombres[i];
            }
            arreglo2[arreglo2.length-1] = nombre;
            arregloFinal = arreglo2;
        }
        return arregloFinal;
    }
    
    public static int[] devolverArregloHoras( int[] horas, int horasTrabajadas ){
        int[] arreglo2;
        int[] arregloFinal;
        
        if(horas == null){
            horas = new int[1];
            horas[0] = horasTrabajadas;
            arregloFinal = horas;
        }
        else{
            arreglo2 = new int[horas.length+1];
            for(int i = 0; i < horas.length; i++){
                arreglo2[i] = horas[i];
            }
            arreglo2[arreglo2.length-1] = horasTrabajadas;
            arregloFinal = arreglo2;
        }
        return arregloFinal;
    }
    
    public static double[] devolverArregloSalario( double[] salarios, double salario ){
        double[] arreglo2;
        double[] arregloFinal;
        
        if(salarios == null){
            salarios = new double[1];
            salarios[0] = salario;
            arregloFinal = salarios;
        }
        else{
            arreglo2 = new double[salarios.length+1];
            for(int i = 0; i < salarios.length; i++){
                arreglo2[i] = salarios[i];
            }
            arreglo2[arreglo2.length-1] = salario;
            arregloFinal = arreglo2;
        }
        return arregloFinal;
    }
    
    public static String construirMensajeEmpleados(String[] nombres, int[] horas, double[] salarios){
        String msj = "";
        for(int i = 0; i < nombres.length; i++){
            msj += "Nombre: " + nombres[i] + "    horas trabajadas: " + horas[i] + " hrs       Salario: $" + salarios[i] + "\n";
        }
        return msj;
    }
}
