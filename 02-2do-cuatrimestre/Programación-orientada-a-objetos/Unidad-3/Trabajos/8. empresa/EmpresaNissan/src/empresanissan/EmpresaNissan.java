/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package empresanissan;

/**
 *
 *
 */
import java.util.Scanner;

public class EmpresaNissan {

    static Scanner leer = new Scanner(System.in);
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Variables
        AyudanteGeneral ayudante = null;
        Supervisor supervisor = null;
        Gerente gerente = null;
        DirectorEjecutivo director = null;
        int opc, opcEmpleado, opcVer;
        
        do{
            System.out.println("\nIngresar como...");
            System.out.println("1) Ayudante general");
            System.out.println("2) Supervisor");
            System.out.println("3) Gerente");
            System.out.println("4) Director ejecutivo");
            System.out.println("5) Salir");
            System.out.print("Opcion: ");
            opc = leer.nextInt();
            leer.nextLine();
            
            switch(opc){
                case 1: //Caso de ayudante
                    if(ayudante == null || ayudante.getStatus().equalsIgnoreCase("Inactivo")){
                        ayudante = new AyudanteGeneral();
                        ayudante.pedirDatos();
                        ayudante.setPuesto("Ayudante general");
                        ayudante.setTarea("Mantenimiento de la maquinaria");
                        ayudante.setDesempeño("Bueno");
                        ayudante.setStatus("Activo");
                        ayudante.setSalario(Empleado.calcularSalario(ayudante));
                    }
                    
                    //Se elige que opcion hara el ayudante
                    do{
                        opcEmpleado = desplegarOpciones(ayudante.consultarOpciones(), "AYUDANTE");
                        
                        switch(opcEmpleado){
                            case 1:
                                System.out.println(ayudante.verInformacionEmpleado(ayudante));
                                System.out.println("Seguro social: " + ayudante.getSeguroSocial());
                                break;
                            case 2:
                                ayudante.Trabajar();
                                break;
                            case 3:
                                ayudante.renunciar();
                                ayudante = null;
                                break;
                            case 4:
                                ayudante.jubilacion();
                                break;
                        }
                        
                        if(ayudante == null)
                            break;
                    }while((opcEmpleado-1) != (ayudante.consultarOpciones().length - 1));
                    
                    
                    break;
                    
                case 2: //Caso de supervisor
                    if(supervisor == null || supervisor.getStatus().equalsIgnoreCase("Inactivo")){
                        supervisor = new Supervisor();
                        supervisor.pedirDatos();
                        supervisor.setPuesto("Supervisor");
                        supervisor.setStatus("Activo");
                        supervisor.setSalario(2500);
                    }
                    
                    //Se elige que opcion hara el supervisor
                    do{
                        opcEmpleado = desplegarOpciones(supervisor.consultarOpciones(), "SUPERVISOR");
                        
                        switch(opcEmpleado){
                            case 1:
                                //Ve la informacion
                                do{
                                    System.out.println("\nVer informacion...");
                                    System.out.println("1) Suya propia");
                                    System.out.println("2) Del empleado");
                                    System.out.print("Opcion: ");
                                    opcVer = leer.nextInt();
                                    if(opcVer == 1)
                                    {
                                        System.out.println(supervisor.verInformacionEmpleado(supervisor));
                                    }else if(opcVer == 2){
                                        if(ayudante != null){
                                            System.out.println(supervisor.verInformacionEmpleado(ayudante));
                                            System.out.println("Tarea: " + ayudante.getTarea());
                                            System.out.println("Desempeño: " + ayudante.getDesempeño());
                                            System.out.println("Seguro social: " + ayudante.getSeguroSocial());
                                        }
                                        else{
                                            System.out.println("\nNo hay empleado actualmente");
                                        }
                                    }
                                    else {
                                        System.out.println("Opcion incorrecta");
                                    }
                                }while(opcVer != 1 && opcVer != 2);
                                break;
                                
                            case 2:
                                String tarea;
                                //Le da una tarea al empleado
                                if(ayudante != null){
                                    tarea = supervisor.definirTareaAyudante(ayudante.getNombre());
                                    ayudante.setTarea(tarea);
                                    ayudante.setSalario(Empleado.calcularSalario(ayudante));
                                }
                                else{
                                    System.out.println("\nNo hay empleado actualmente");
                                }
                                break;
                            case 3: // Le califica su desempeño al empleado
                                ayudante.setDesempeño(supervisor.evaluarDesempeñoAyudante(ayudante.getNombre()));
                                ayudante.setSalario(Empleado.calcularSalario(ayudante));
                                break;
                            case 4:
                                //Renuncia el supervisor y se pasan los valores del empleado al nuevo supervisor
                                supervisor.renunciar();
                                if(ayudante != null){
                                    supervisor.recibirDatosAscenso(ayudante.pasarDatosAscenso());
                                    ayudante = null;
                                }
                                else{
                                    supervisor = null;
                                }
                                break;
                            case 5:
                                supervisor.jubilacion();
                                break;
                        }
                        
                        if(supervisor == null)
                            break;
                        
                    }while((opcEmpleado-1) != (supervisor.consultarOpciones().length - 1));
                    
                    
                    break;
                    
                case 3: //Caso de gerente
                    if(gerente == null || gerente.getStatus().equalsIgnoreCase("Inactivo")){
                        gerente = new Gerente();
                        gerente.pedirDatos();
                        gerente.setPuesto("Gerente");
                        gerente.setStatus("Activo");
                        gerente.setSalario(5000);
                    }
                    
                    //Se elige que opcion hara el gerente
                    do{
                        opcEmpleado = desplegarOpciones(gerente.consultarOpciones(), "GERENTE");
                        
                        switch(opcEmpleado){
                            case 1:
                                //Ve la informacion
                                do{
                                    System.out.println("\nVer informacion...");
                                    System.out.println("1) Suya propia");
                                    System.out.println("2) Del empleado");
                                    System.out.println("3) Del supervisor");
                                    System.out.print("Opcion: ");
                                    opcVer = leer.nextInt();
                                    if(opcVer == 1)
                                    {
                                        System.out.println(gerente.verInformacionEmpleado(gerente));
                                    }
                                    else if(opcVer == 2){
                                        if(ayudante != null){
                                            System.out.println(ayudante.verInformacionEmpleado(ayudante));
                                            System.out.println("Tarea: " + ayudante.getTarea());
                                            System.out.println("Desempeño: " + ayudante.getDesempeño());
                                            System.out.println("Seguro social: " + ayudante.getSeguroSocial());
                                        }
                                        else{
                                            System.out.println("\nNo hay ayudante general actualmente");
                                        }
                                    }
                                    else if(opcVer == 3){
                                        if(supervisor != null){
                                            System.out.println(supervisor.verInformacionEmpleado(supervisor));
                                        }
                                        else{
                                            System.out.println("\nNo hay supervisor actualmente");
                                        }
                                    }
                                    else {
                                        System.out.println("Opcion incorrecta");
                                    }
                                }while(opcVer < 1 || opcVer > 3);
                                break;
                                
                            case 2:
                                //Asciende a un empleado
                                if(ayudante != null){
                                    if(supervisor == null){
                                        gerente.promocion(ayudante);
                                        supervisor = new Supervisor();
                                        supervisor.recibirDatosAscenso(ayudante.pasarDatosAscenso());
                                        ayudante = null;
                                    }
                                    else{
                                        System.out.println("\nActualmente existe supervisor, no puedes ascender al empleado");
                                    }
                                }
                                else{
                                    System.out.println("\nNo hay empleado actualmente");
                                }
                                break;
                            case 3: //Da de alta en el seguro
                                if(ayudante != null){
                                    ayudante.setSeguroSocial(gerente.darDeAltaSeguroSocial(ayudante.getNombre()));
                                }
                                else{
                                    System.out.println("\nNo hay empleado actualmente para dar de alta");
                                }
                                break;
                            case 4: // Despide a los empleados
                                if(ayudante != null){
                                    gerente.despedir(ayudante.getNombre());
                                    ayudante = null;
                                }
                                else{
                                    System.out.println("\nNo hay empleado actualmente para despedir");
                                }
                                break;
                            case 5:
                                //Renuncia el gerente y se pasan los valores del supervisor empleado al nuevo empleado y asi
                                gerente.renunciar();
                                if(supervisor != null){
                                    gerente.recibirDatosAscenso(supervisor.pasarDatosAscenso());
                                    supervisor = null;
                                }
                                else{
                                    gerente = null;
                                }
                                
                                if(ayudante != null){
                                    supervisor.recibirDatosAscenso(ayudante.pasarDatosAscenso());
                                    ayudante = null;
                                }
                                else{
                                    supervisor = null;
                                }
                                break;
                            case 6:
                                gerente.jubilacion();
                                break;
                        }
                        
                        if(gerente == null)
                            break;
                        
                    }while((opcEmpleado-1) != (gerente.consultarOpciones().length - 1));
                    
                    break;
                    
                case 4: //Caso de director
                    if(director == null || director.getStatus().equalsIgnoreCase("Inactivo")){
                        director = new DirectorEjecutivo();
                        director.pedirDatos();
                        director.setPuesto("Director Ejecutivo");
                        director.setStatus("Activo");
                        director.setSalario(20000);
                    }
                    
                    //Se elige que opcion hara el director
                    do{
                        opcEmpleado = desplegarOpciones(director.consultarOpciones(), "DIRECTOR");
                        
                        switch(opcEmpleado){
                            case 1:
                                //Ve la informacion
                                do{
                                    System.out.println("\nVer informacion...");
                                    System.out.println("1) Suya propia");
                                    System.out.println("2) Del empleado");
                                    System.out.println("3) Del supervisor");
                                    System.out.println("4) Del gerente");
                                    System.out.print("Opcion: ");
                                    opcVer = leer.nextInt();
                                    if(opcVer == 1)
                                    {
                                        System.out.println(director.verInformacionEmpleado(director));
                                    }
                                    else if(opcVer == 2){
                                        if(ayudante != null){
                                            System.out.println(director.verInformacionEmpleado(ayudante));
                                            System.out.println("Tarea: " + ayudante.getTarea());
                                            System.out.println("Desempeño: " + ayudante.getDesempeño());
                                            System.out.println("Seguro social: " + ayudante.getSeguroSocial());
                                        }
                                        else{
                                            System.out.println("No hay ayudante general actualmente");
                                        }
                                    }
                                    else if(opcVer == 3){
                                        if(supervisor != null){
                                            System.out.println(director.verInformacionEmpleado(supervisor));
                                        }
                                        else{
                                            System.out.println("No hay supervisor actualmente");
                                        }
                                    }
                                    else if(opcVer == 4){
                                        if(gerente != null){
                                            System.out.println(director.verInformacionEmpleado(gerente));
                                        }
                                        else{
                                            System.out.println("No hay gerente actualmente");
                                        }
                                    }
                                    else {
                                        System.out.println("Opcion incorrecta");
                                    }
                                }while(opcVer < 1 || opcVer > 3);
                                break;
                                
                            case 2: //Asceiende de puesto a alguien
                                System.out.println("\nAscender a...");
                                    System.out.println("1) El empleado");
                                    System.out.println("2) El supervisor");
                                    System.out.print("Opcion: ");
                                    opcVer = leer.nextInt();
                                    if(opcVer == 1){
                                        if(ayudante != null){
                                            if(supervisor == null){
                                                director.promocion(ayudante.getNombre(), "Supervisor");
                                                supervisor = new Supervisor();
                                                supervisor.recibirDatosAscenso(ayudante.pasarDatosAscenso());
                                                ayudante = null;
                                            }
                                            else{
                                                System.out.println("Ya esta ocupado el puesto de supervisor");
                                            }
                                        }
                                        else{
                                            System.out.println("No hay empleado actualmente para ascender");
                                        }
                                    }
                                    else if(opcVer == 2){
                                        if(supervisor != null){
                                            if(gerente == null){
                                                director.promocion(supervisor.getNombre(), "Gerente");
                                                gerente = new Gerente();
                                                gerente.recibirDatosAscenso(supervisor.pasarDatosAscenso());
                                                supervisor = null;
                                            }
                                            else{
                                                System.out.println("Ya esta ocupado el puesto de gerente");
                                            }
                                        }
                                        else{
                                            System.out.println("No hay supervisor actualmente para ascender");
                                        }
                                    }
                                    else {
                                        System.out.println("Opcion incorrecta");
                                    }
                                
                                break;
                            case 3:  // Despide a empleado, gerente o supervisor
                                System.out.println("\nDespedir a...");
                                    System.out.println("1) El empleado");
                                    System.out.println("2) El supervisor");
                                    System.out.println("3) El gerente");
                                    System.out.print("Opcion: ");
                                    opcVer = leer.nextInt();
                                    if(opcVer == 1){
                                        if(ayudante != null){
                                            director.despedir(ayudante.getNombre());
                                            ayudante = null;
                                        }
                                        else{
                                            System.out.println("No hay empleado actualmente para despedir");
                                        }
                                    }
                                    else if(opcVer == 2){
                                        if(supervisor != null){
                                            director.despedir(supervisor.getNombre());
                                            supervisor = null;
                                        }
                                        else{
                                            System.out.println("No hay supervisor actualmente para despedir");
                                        }
                                    }
                                    else if(opcVer == 3){
                                        if(gerente != null){
                                            director.despedir(gerente.getNombre());
                                            gerente = null;
                                        }
                                        else{
                                            System.out.println("No hay gerente actualmente para despedir");
                                        }
                                    }
                                    else {
                                        System.out.println("Opcion incorrecta");
                                    }
                                break;
                            case 4:
                                //Renuncia el director y se pasan los valores del gerente al nuevo director y asi
                                director.renunciar();
                                
                                if(gerente != null){
                                    director.recibirDatosAscenso(supervisor.pasarDatosAscenso());
                                    gerente = null;
                                }
                                else{
                                    director = null;
                                }
                                
                                if(supervisor != null){
                                    gerente.recibirDatosAscenso(supervisor.pasarDatosAscenso());
                                    supervisor = null;
                                }
                                else{
                                    gerente = null;
                                }
                                
                                if(ayudante != null){
                                    supervisor.recibirDatosAscenso(ayudante.pasarDatosAscenso());
                                    ayudante = null;
                                }
                                else{
                                    supervisor = null;
                                }
                                break;
                            case 5:
                                director.jubilacion();
                                break;
                        }
                        
                        if(director == null)
                            break;
                        
                    }while((opcEmpleado-1) != (director.consultarOpciones().length - 1));
                    
                    
                    break;
                    
                default:
                    System.out.println("Opcion incorrecta");
            }
        }while(opc != 5);
        
    }
    
    public static int desplegarOpciones(String[] opciones, String tipoMenu){
        int opcEmpleado;
        
        System.out.println("\nMENU " + tipoMenu + "\nSeleccione una opcion: ");
        
        for(int i = 0; i < opciones.length; i++){
            System.out.println((i+1) + ") " + opciones[i]);
        }
        
        System.out.print("Opcion: ");
        opcEmpleado = leer.nextInt();
        leer.nextLine();
        
        return opcEmpleado;
    }
    
}
