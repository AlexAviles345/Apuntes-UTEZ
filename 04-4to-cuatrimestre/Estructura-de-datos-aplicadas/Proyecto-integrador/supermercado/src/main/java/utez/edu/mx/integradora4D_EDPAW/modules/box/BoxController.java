package utez.edu.mx.integradora4D_EDPAW.modules.box;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utez.edu.mx.integradora4D_EDPAW.modules.client.Client;

@RestController
@RequestMapping("/caja")
public class BoxController {

    @Autowired
    private BoxService boxService;

    @PostMapping("/agregar")
    public ResponseEntity<?> addToRow(@RequestBody Client client) {
        return boxService.addToRow(client);
    }

    @GetMapping("/atender")
    public ResponseEntity<?> attendNextClient() {
        return boxService.attendNextClient();
    }

    @GetMapping("/obtenerFila")
    public ResponseEntity<?> getRow() {
        return boxService.getRow();
    }

}
