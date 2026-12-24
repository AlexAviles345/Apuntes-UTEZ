/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajofechas;

/**
 *
 *
 */
import java.util.Scanner;
public class TrabajoFechas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Definir variables
        Scanner leer = new Scanner(System.in);
        Fecha fecha = new Fecha(1,1,1900);
        int opc, años, dias, meses;
        boolean correcto = false;
        
        
        do{
            System.out.println("\n1. Reiniciar fecha");
            System.out.println("2. Avanzar a fecha especifica");
            System.out.println("3. Avanzar tiempo");
            System.out.println("4. Visualizar fecha");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");
            opc = leer.nextInt();
            
            switch(opc){
                case 1:
                    fecha.reiniciarFecha();
                    break;
                    
                case 2:
                    do{
                        System.out.print("Ingrese el año: ");
                        años = leer.nextInt();
                        correcto = fecha.rangoCorrecto(años, fecha.año, 99999999, "años");
                    }while(correcto == false);
                    
                    do{
                        System.out.print("Ingrese el mes: ");
                        meses = leer.nextInt();
                        correcto = fecha.rangoCorrecto(meses, (años>fecha.año) ? 1 : fecha.mes, 12, "meses");
                    }while(correcto == false);
                    correcto = false;
                    
                    do{
                        System.out.print("Ingrese el dia: ");
                        dias = leer.nextInt();
                        correcto = fecha.rangoCorrecto(dias, (meses>fecha.mes || años>fecha.año) ? 1 : fecha.dia, fecha.numDiasMes[meses-1], "dias");
                    }while(correcto == false);
                    correcto = false;
                    
                    fecha.setFecha(dias, meses, años);
                    break;
                    
                case 3:
                    do{
                        System.out.print("Ingrese el numero de años: ");
                        años = leer.nextInt();
                        correcto = fecha.rangoCorrecto(años, 0, 9999999, "años");
                    }while(correcto == false);
                    
                    do{
                        System.out.print("Ingrese el numero de meses: ");
                        meses = leer.nextInt();
                        correcto = fecha.rangoCorrecto(meses, 0, (años > 0) ? 11 : 9999999, "meses");
                    }while(correcto == false);
                    correcto = false;
                    
                    do{
                        System.out.print("Ingrese el numero de dias: ");
                        dias = leer.nextInt();
                        correcto = fecha.rangoCorrecto(dias, 0, (años > 0 || meses > 0) ? 31 : 9999999, "dias");
                    }while(correcto == false);
                    correcto = false;

                    fecha.avanzarFecha(dias, meses, años);
                    break;
                    
                case 4:
                    fecha.visualizarFecha();
                    break;
                    
                default:
                    System.out.println("Saliendo del programa");
            }
        }while(opc != 5 && (opc >= 1 && opc < 5));
    }
}
