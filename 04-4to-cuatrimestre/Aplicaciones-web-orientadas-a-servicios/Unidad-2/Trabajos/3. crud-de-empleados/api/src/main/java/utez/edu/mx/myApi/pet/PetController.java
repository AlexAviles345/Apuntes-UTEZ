package utez.edu.mx.myApi.pet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController // Dice que esta clase va a ser un controlador de tipo rest
@RequestMapping("/api/pet") //Aqui se especifica la ruta por donde se van a estar clasificando las rutas dentro de la clase
//@CrossOrigin(origins = {"*"})
public class PetController {
    @Autowired
    private PetService petService;

    // http://ip:port/api/get
    @GetMapping("") // findAll
    public ResponseEntity<?> findAll() {
        return petService.findAll();
    }

    // http://ip:port/api/get/{id}
    @GetMapping("/{id}") // findById
    public ResponseEntity<?> findById(@PathVariable long id) {
        return petService.findById(id);
    }

    // http://ip:port/api/get
    @PostMapping("")
    public ResponseEntity<?> save(@RequestBody Pet pet) {
        return petService.save(pet);
    }

    // http://ip:port/api/get
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@RequestBody Pet pet, @PathVariable long id) {
        return petService.update(pet, id);
    }

    // http://ip:port/api/get
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable long id) {
        return petService.delete(id);
    }
}
