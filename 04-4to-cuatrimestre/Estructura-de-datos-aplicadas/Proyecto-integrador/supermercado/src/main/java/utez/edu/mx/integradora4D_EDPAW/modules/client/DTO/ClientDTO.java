package utez.edu.mx.integradora4D_EDPAW.modules.client.DTO;

public class ClientDTO {

    //ATRIBUTOS
    private long id;
    private String name;

    //CONSTRUCTORES
    public ClientDTO() {
    }

    public ClientDTO(long id, String name) {
        this.id = id;
        this.name = name;
    }

    //GETTERS and SETTERS
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
