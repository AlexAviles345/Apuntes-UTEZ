package utez.edu.mx.integradora4D_EDPAW.modules.box.DTO;


import utez.edu.mx.integradora4D_EDPAW.modules.client.DTO.ClientDTO;

import java.util.List;

public class BoxDTO {

    //ATRIBUTOS
    private int numClients;
    private List<ClientDTO> clients;

    //CONSTRUCTORES
    public BoxDTO() {
    }

    public BoxDTO(int numClients, List<ClientDTO> clients) {
        this.numClients = numClients;
        this.clients = clients;
    }

    //GETTERS and SETTERS
    public int getNumClients() {
        return numClients;
    }

    public void setNumClients(int numClients) {
        this.numClients = numClients;
    }

    public List<ClientDTO> getClients() {
        return clients;
    }

    public void setClients(List<ClientDTO> clients) {
        this.clients = clients;
    }
}
