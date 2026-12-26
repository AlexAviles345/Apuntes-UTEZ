package utez.edu.mx.API_AnimalesBD.modules.auth.DTO;


public class AuthLoginDTO {

    // ATRIBUTOS
    private String password, username;

    // CONSTRUCTORES
    public AuthLoginDTO() {}

    public AuthLoginDTO(String password, String username) {
        this.password = password;
        this.username = username;
    }

    // GETTERS Y SETTERS
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
