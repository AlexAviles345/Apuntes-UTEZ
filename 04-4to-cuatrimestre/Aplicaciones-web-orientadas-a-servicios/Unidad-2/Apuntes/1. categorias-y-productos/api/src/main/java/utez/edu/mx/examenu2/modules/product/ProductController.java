package utez.edu.mx.examenu2.modules.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utez.edu.mx.examenu2.modules.product.Product;
import utez.edu.mx.examenu2.modules.product.ProductService;

@RestController
@RequestMapping("/api/product")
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

    @PostMapping("")
    public ResponseEntity<?> save(@RequestBody Product product){
        return productService.save(product);
    }

    @PutMapping("")
    public ResponseEntity<?> update(@RequestBody Product product){
        return productService.update(product);
    }

    @PutMapping("/changestatus/{id}")
    public ResponseEntity<?> changeStatus(@PathVariable("id") long id){
        return productService.changeStatus(id);
    }

}
