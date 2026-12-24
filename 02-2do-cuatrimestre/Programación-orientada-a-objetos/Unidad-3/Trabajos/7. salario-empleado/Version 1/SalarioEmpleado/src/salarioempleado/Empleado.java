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
    
    protected double salarioPorHora;
    protected double salarioFinal;
    protected int horasTrabajadas;
    protected int horasExtras;
    
    // 0 = Normales, 1 = Dobles, 2 = Triples
    protected int[] horasArreglo = new int[3];
    
    public abstract double calcularSalario();

    public Empleado(double salarioPorHora, int horasTrabajadas) {
        this.salarioPorHora = salarioPorHora;
        this.horasTrabajadas = horasTrabajadas;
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
        return "Cantidad de horas trabajadas: " + horasTrabajadas + " hrs\n" + 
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
}
