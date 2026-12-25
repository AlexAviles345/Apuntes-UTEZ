public class InicioSesion {
    String email = "persona@example.com";
    String password = "contraseña123";

    public boolean iniciarSesion(String usuario, String contraseña){
        if(usuario.equalsIgnoreCase(email) && contraseña.equals(password)){
            System.out.println("Has iniciado sesion correctamente");
            return true;
        }

        System.out.println("Error de inicio de sesión");
        return false;
    }
}
