
package utez.edu.mx.integradora4D_EDPAW.modules.box;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import utez.edu.mx.integradora4D_EDPAW.modules.box.DTO.BoxDTO;
import utez.edu.mx.integradora4D_EDPAW.modules.client.Client;
import utez.edu.mx.integradora4D_EDPAW.modules.client.ClientRepository;
import utez.edu.mx.integradora4D_EDPAW.modules.client.ClientService;
import utez.edu.mx.integradora4D_EDPAW.modules.client.DTO.ClientDTO;
import utez.edu.mx.integradora4D_EDPAW.modules.product_cart.ProductCartRepository;
import utez.edu.mx.integradora4D_EDPAW.utils.CustomResponseEntity;
import utez.edu.mx.integradora4D_EDPAW.utils.Queue;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Service
public class BoxService {

    @Autowired
    private CustomResponseEntity customResponseEntity;

    @Autowired
    private ClientService clientService;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private ProductCartRepository productCartRepository;

    // Client actualmente atendido
    private Client clientAttended = null;

    // Esta cola es la que simula la cola del supermercado
    Queue<Client> rowToBuy = null;


    public List<ClientDTO> transformQueueClientToListClientDTO(Queue<Client> clientsQueue){
        List<ClientDTO> clientDTOs = new ArrayList<>(); // Lista que contendra la cola para imprimir
        Queue<Client> clientsTemp = new Queue<>(clientsQueue.itemsNumber);

        // Se llena las pilas, la temp que servira para llenar la pila original
        while(!clientsQueue.isEmpty()){
            clientsTemp.offer(clientsQueue.poll());
        }

        // Se llena la pila original y se transforma a DTOs
        while(!clientsQueue.isFull()){
            clientsQueue.offer(clientsTemp.peek()); // Se rellena laa pila original
            // La que sirve de copia llena la lista
            clientDTOs.add(clientService.transformClientToClientDTO(clientsTemp.poll()));
        }

        return clientDTOs;
    }


    // - POST /caja/agregar: Agrega un cliente a la fila.
    public ResponseEntity<?> addToRow(Client client){
        client = clientRepository.findById(client.getId());

        // Se verifica que el cliente exista en la base de datos
        if(client == null){
            return customResponseEntity.get400Response("El cliente especificado no existe");
        }

        try {

            // Si la fila no se ha inicializado, se inicializa y entra el primer cliente
            if(rowToBuy == null || rowToBuy.isEmpty()){
                rowToBuy = new Queue<>(1);
            }
            else{

                // Se verifica primero que no haya sido agregado a la fila el cliente
                List<ClientDTO> clients = transformQueueClientToListClientDTO(rowToBuy);
                for(ClientDTO clientDTO : clients){
                    if(clientDTO.getId() == client.getId()){
                        return customResponseEntity.get400Response("Este cliente ya fue agregado a la fila");
                    }
                }

                // Si no se agrego previamente, entonces se agrega el cliente a la fila
                Queue<Client> rowToBuyRespaldo = new Queue<>(rowToBuy.itemsNumber + 1); // Se crea la cola con un tamaño mas grande
                while(!rowToBuy.isEmpty()){ // Se pasan todos los elementos a la nueva Cola
                    rowToBuyRespaldo.offer(rowToBuy.poll());
                }
                rowToBuy = rowToBuyRespaldo;
            }
            rowToBuy.offer(client); // Se le agrega el ultimo elemento

            return customResponseEntity.getOkResponse("Se agrego correctamente al cliente a la cola", null);

        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
            return customResponseEntity.get400Response("Error al agregar cliente a la cola para pagar en caja");
        }

    }

    //- GET /caja/atender: Atiende al siguiente cliente.
    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> attendNextClient(){
        Client attendedClient;

        try {

            // Si la fila no se ha inicializado o esta vacia
            if(rowToBuy == null || rowToBuy.isEmpty()){
                return customResponseEntity.get400Response("Actualmente no hay clientes para atender en la fila ");
            }
            else{

                // Si no hay un cliente siendo atendido
                if(clientAttended == null){

                    Queue<Client> rowToBuyRespaldo = new Queue<>(rowToBuy.itemsNumber - 1); // Se crea la cola con un tamaño mas pequeño
                    attendedClient = rowToBuy.poll(); // Se elimina el cliente de la cola

                    while(!rowToBuyRespaldo.isFull()){ // Se pasan todos los elementos a la nueva Cola
                        rowToBuyRespaldo.offer(rowToBuy.poll());
                    }

                    rowToBuy = rowToBuyRespaldo;

                    clientAttended = attendedClient; // Se determina que cliente esta siendo atendido

                    return customResponseEntity.getOkResponse("Se atendió correctamente al cliente", attendedClient);
                }
                else {
                    return customResponseEntity.get400Response("Error, el cliente " + clientAttended.getName() + " esta siendo atendido");
                }

            }


        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
            return customResponseEntity.get400Response("Error al atender al siguiente cliente en la caja");
        }

    }


    //- GET /caja/obtenerFila: Obtiene la fila actual de clientes.
    public ResponseEntity<?> getRow(){
        // Se verifica si la cola esta vacia
        if(rowToBuy == null || rowToBuy.isEmpty()){
            return customResponseEntity.getOkResponse("La fila esta vacia", null);

        }
        else{
            // Si no esta vacia, se imprime una lista con la cola de clientes
            List<ClientDTO> rowPrint = transformQueueClientToListClientDTO(rowToBuy);

            BoxDTO box = new BoxDTO(rowPrint.size(), rowPrint); // Se obtiene la caja como DTO

            return customResponseEntity.getOkResponse("Operacion exitosa", box);
        }
    }

    // Getter y Setter para el cliente que se esta atendiendo
    public Client getClientAttended() {
        return clientAttended;
    }

    public void setClientAttended(Client clientAttended) {
        this.clientAttended = clientAttended;
    }
}
