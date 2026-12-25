package utez.edu.mx.integradora4D_EDPAW.modules.client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import utez.edu.mx.integradora4D_EDPAW.modules.client.DTO.ClientDTO;
import utez.edu.mx.integradora4D_EDPAW.utils.CustomResponseEntity;

import java.sql.SQLException;
import java.util.List;

@Service
public class ClientService {
    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private CustomResponseEntity customResponseEntity;

    public ClientDTO transformClientToClientDTO(Client client) {
        return new ClientDTO(
                client.getId(),
                client.getName()
        );
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> findAll(){
        List<Client> list = clientRepository.findAll();
        String message = list.isEmpty() ? "Aun no hay registros" : "Operacion exitosa";

        return customResponseEntity.getOkResponse(message, list);
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> findById(long id){
        Client found = clientRepository.findById(id);

        if(found == null){
            return customResponseEntity.get404Response("Recurso no encontrado");
        } else {
            return customResponseEntity.getOkResponse("Operacion exitosa", found);
        }
    }

    // - POST /cliente/agregarCliente: Registra un nuevo cliente.
    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> save(Client client){
        try{
            clientRepository.save(client);
            return  customResponseEntity.getOkResponse("Operacion exitosa", null);

        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
            return customResponseEntity.get400Response("Error al realizar la operacion");
        }
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> deleteById(long id) {

        if (clientRepository.findById(id) != null) {
            try {
                clientRepository.deleteById(id);
                return customResponseEntity.getOkResponse("Registro eliminado correctamente", null);

            } catch (Exception e) {
                e.printStackTrace();
                System.out.println(e.getMessage());
                return customResponseEntity.get400Response("Error al eliminar el registro");
            }
        } else {
            return customResponseEntity.get404Response("Registro no encontrado");
        }
    }

}
