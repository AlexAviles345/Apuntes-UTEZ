import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner leer = new Scanner(System.in);
        Agenda agenda;
        int capacidad, opc;

        do{
            System.out.print("Ingrese la capacidad de la agenda: ");
            capacidad = leer.nextInt();

            if(capacidad <= 0) System.out.println("Capacidad no válida");
        }while(capacidad <= 0);

        agenda = new Agenda(capacidad);
        
        do {
            System.out.println("---------------");
            System.out.println("     AGENDA");
            System.out.println("---------------");
            System.out.println("1.- Agregar contacto");
            System.out.println("2.- Eliminar contacto");
            System.out.println("3.- Buscar contacto");
            System.out.println("4.- Listar contactos");
            System.out.println("5.- Salir");
            System.out.print("Elija una opción: ");
            opc = leer.nextInt();

            switch (opc) {
                case 1:
                    /* Se verifica que haya espacio para agregar */
                    if( (agenda.getContactos().length-agenda.getContador()) > 0){
                        System.out.print("\nNombre: ");
                        leer.nextLine();
                        String nombre = leer.nextLine();

                        System.out.print("Numero: ");
                        long numero = leer.nextLong();

                        agenda.agregarContacto(nombre, numero);
                    }
                    else{
                        System.out.println("\nNo tienes mas capacidad para agregar contactos\n");
                    }
                    break;
                    
                case 2:
                    /* Se verifica que haya contactos para eliminar */
                    if( agenda.getContador() > 0){
                        System.out.print("\nNombre del contacto a eliminar: ");
                        leer.nextLine();
                        String nombre = leer.nextLine();

                        agenda.eliminarContacto(nombre);
                    }
                    else{
                        System.out.println("\nNo tienes contactos para eliminar\n");
                    }
                    break;

                case 3:
                    /* Se verifica que haya contactos para buscar */
                    if( agenda.getContador() > 0){
                        System.out.print("\nNombre del contacto: ");
                        leer.nextLine();
                        String nombre = leer.nextLine();

                        agenda.buscarContacto(nombre);
                    }
                    else{
                        System.out.println("\nNo tienes contactos para buscar\n");
                    }
                    break;

                case 4:
                    agenda.listarContactos();
                    break;

                case 5:
                    System.out.println("\nSaliendo del programa...");
                    break;

                default:
                    System.out.println("\nOpcion inválida");
            }
        } while (opc != 5);


    }
}
