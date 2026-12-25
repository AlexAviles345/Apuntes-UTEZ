package utez.edu.mx.integradora4D_EDPAW.modules.supermarket;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/supermercado")
public class SupermarketController {

    @Autowired
    private SupermarketService supermarketService;

    @PostMapping("/comprar/{IdClient}")
    public ResponseEntity<?> buy(@PathVariable("IdClient") long idClient){
        return supermarketService.buy(idClient);
    }


}
