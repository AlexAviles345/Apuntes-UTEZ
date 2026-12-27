public class InicioSesionSingleton {

    private static InicioSesionSingleton unicaInstancia;

    private String usuario;

    private InicioSesionSingleton(){
        this.usuario = null;
    }

    public static InicioSesionSingleton getInstancia(){
        if(unicaInstancia == null){
            unicaInstancia = new InicioSesionSingleton();
        }
        return unicaInstancia;
    }

    public boolean iniciarSesion(String usuario) {
        if (usuario != null && this.usuario == null) { // Solo iniciar sesión si no hay usuario activo
            this.usuario = usuario;
            return true;
        }
        return false; // Si ya hay un usuario o el usuario es nulo, no se puede iniciar sesión
    }

    public String mostrarUsuarioActivo(){
        return usuario;
    }

    public boolean cerrarSesion(){
        if(usuario != null){
            this.usuario = null;
            return true;
        }

        return false;
    }

    public String mostrarNombre(){
        return "Alexandro";
    }

}
