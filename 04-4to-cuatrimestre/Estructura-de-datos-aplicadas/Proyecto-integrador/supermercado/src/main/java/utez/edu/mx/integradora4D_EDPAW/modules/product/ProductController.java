package utez.edu.mx.integradora4D_EDPAW.modules.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utez.edu.mx.integradora4D_EDPAW.modules.product_cart.ProductCart;
import utez.edu.mx.integradora4D_EDPAW.modules.product_cart.ProductCartService;


@RestController
@RequestMapping("/producto")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping("")
    public ResponseEntity<?> findAll(){
        return productService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable("id") long id){
        return productService.findById(id);
    }

    @PostMapping("/agregarProducto")
    public ResponseEntity<?> save(@RequestBody Product product){
        return productService.save(product);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable("id") long id) {
        return productService.deleteById(id);
    }

}
