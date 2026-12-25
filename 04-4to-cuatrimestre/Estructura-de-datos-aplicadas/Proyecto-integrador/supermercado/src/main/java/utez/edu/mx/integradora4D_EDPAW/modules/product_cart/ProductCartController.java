package utez.edu.mx.integradora4D_EDPAW.modules.product_cart;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/carrito")
public class ProductCartController {
    @Autowired
    private ProductCartService productCartService;

    @PostMapping("/agregar")
    public ResponseEntity<?> addToCart(@RequestBody ProductCart productCart){
        return productCartService.save(productCart);
    }

    @GetMapping("/{clienteId}")
    public ResponseEntity<?> listProductsInCart(@PathVariable("clienteId") long clientId){
        return productCartService.listProductsInCart(clientId);
    }

    @PostMapping("/eliminar")
    public ResponseEntity<?> deleteProductOfCart(@RequestBody ProductCart productCart) {
        return productCartService.deleteProductOfCart(productCart);
    }

    @PostMapping("/deshacer")
    public ResponseEntity<?> backDeleteProductOfCart(@RequestBody ProductCart productCart) {
        return productCartService.backDeleteProductOfCart(productCart);
    }

}