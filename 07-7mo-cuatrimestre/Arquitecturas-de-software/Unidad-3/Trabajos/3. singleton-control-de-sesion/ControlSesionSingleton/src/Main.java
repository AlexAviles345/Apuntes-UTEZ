import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        InicioSesionSingleton control = InicioSesionSingleton.getInstancia();

        int opc = 0;
        String usuario;

        do{
            imprimirMenu();
            System.out.print("Seleccione una opción: ");
            opc = scanner.nextInt();
            scanner.nextLine();

            switch (opc){
                case 1:
                    if(control.mostrarUsuarioActivo() == null){

                        System.out.print("Ingrese su usuario: ");
                        usuario = scanner.nextLine(); // Leer el nombre del usuario

                        if (control.iniciarSesion(usuario)) {
                            System.out.println("Sesión iniciada");
                        } else {
                            System.out.println("No se pudo iniciar sesión");
                        }
                    }
                    else {
                        System.out.println("Ya hay una sesion iniciada previamente");
                    }
                    break;

                case 2:
                    if(control.mostrarUsuarioActivo() != null){
                        System.out.println("Usuario actual: " + control.mostrarUsuarioActivo());
                    }
                    else {
                        System.out.println("No hay ningun usuario con sesion iniciada");
                    }
                    break;

                case 3:
                    if(control.mostrarUsuarioActivo() != null){
                        control.cerrarSesion();
                        System.out.println("Sesion cerrada");
                    }
                    else {
                        System.out.println("No hay ningun usuario con sesion iniciada");
                    }
                    break;

                case 4:
                    System.out.println("nombre mostrado: " + control.mostrarNombre());
                    break;

                case 5:
                    System.out.println("Saliendo del programa");
                    break;

                default:
                    System.out.println("Opción invalida");
            }
        }while(opc != 5);
    }

    public static void imprimirMenu(){
        System.out.println("--------------------------");
        System.out.println("            Menu");
        System.out.println("1. Iniciar sesión");
        System.out.println("2. Mostrar usuario activo");
        System.out.println("3. Cerrar sesión");
        System.out.println("4. Mostrar nombren");
        System.out.println("5. Salir");
        System.out.println("--------------------------");
    }
}