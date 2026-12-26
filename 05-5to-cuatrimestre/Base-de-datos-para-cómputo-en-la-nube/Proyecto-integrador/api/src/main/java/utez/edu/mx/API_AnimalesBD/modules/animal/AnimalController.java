package utez.edu.mx.API_AnimalesBD.modules.animal;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping(value = "/api/animal")
@CrossOrigin(origins = "*")
public class AnimalController {

    @Autowired
    private AnimalService animalService;


    // No usar en produccion
    @GetMapping("/all")
    public List<AnimalEntity> getAllAnimals() {
        return animalService.getAnimals();
    }

    @GetMapping("/{id}")
    public AnimalEntity findAnimalById(@PathVariable("id") String id) {
        return animalService.findAnimalById(id);
    }

    // Encuentra una lista de animales buscados por el patron de su nombre
    @GetMapping("/paginacion")
    public ResponseEntity<?> findAnimalesPorPatronNombre(
            @RequestParam("patron") String patron,
            @RequestParam("offset") Integer offsetPagination,
            @RequestParam("limit") Integer limitPagination) {
        return animalService.findAnimalesPorPatronNombre( patron, offsetPagination, limitPagination);
    }

    @GetMapping("/get-imagen/{idAnimal}")
    public ResponseEntity<?> getAnimalImagen(@PathVariable("idAnimal") String idAnimal) {
        return animalService.findImagenAnimal(idAnimal);
    }

    @PostMapping("/save")
    public AnimalEntity saveAnimal(@RequestPart("animalInfo") String animalInfoJSON,
                                   @RequestParam(value = "imagen", required = false) MultipartFile imagen) {
        return animalService.createAnimal(animalInfoJSON, imagen);
    }

    @PutMapping("/update")
    public AnimalEntity updateAnimal(@RequestPart("animalInfo") String animalInfoJSON,
                                     @RequestParam(value = "imagen", required = false) MultipartFile imagen) {
        return animalService.updateAnimal(animalInfoJSON, imagen);
    }

    // Actualiza solamente el estado del animal, disponible o no disponible
    @PutMapping("/update-estado/{id}")
    public AnimalEntity updateEstadoAnimal(@PathVariable("id") String id) {
        return animalService.updateEstadoAnimal(id);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteAnimal(@PathVariable("id") String id){
        return animalService.deleteAnimal(id);
    }

}
