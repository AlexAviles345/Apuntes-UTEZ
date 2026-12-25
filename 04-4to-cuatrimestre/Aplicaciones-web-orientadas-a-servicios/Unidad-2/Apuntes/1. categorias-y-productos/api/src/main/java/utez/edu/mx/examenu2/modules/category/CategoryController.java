package utez.edu.mx.examenu2.modules.category;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/category")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @GetMapping("")
    public ResponseEntity<?> findAll(){
        return categoryService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable("id") long id){
        return categoryService.findById(id);
    }

    @PostMapping("")
    public ResponseEntity<?> save(@RequestBody Category category){
        return categoryService.save(category);
    }

    @PutMapping("")
    public ResponseEntity<?> update(@RequestBody Category category){
        return categoryService.update(category);
    }

}
