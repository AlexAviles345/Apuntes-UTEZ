package utez.edu.mx.integradora4D_EDPAW.modules.client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cliente")
public class ClientController {
   @Autowired
    private ClientService clientService;

    @GetMapping("")
    public ResponseEntity<?> findAll(){
        return clientService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable("id") long id){
        return clientService.findById(id);
    }

    @PostMapping("/agregarCliente")
    public ResponseEntity<?> save(@RequestBody Client client){
        return clientService.save(client);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable("id") long id) {
        return clientService.deleteById(id);
    }

}
