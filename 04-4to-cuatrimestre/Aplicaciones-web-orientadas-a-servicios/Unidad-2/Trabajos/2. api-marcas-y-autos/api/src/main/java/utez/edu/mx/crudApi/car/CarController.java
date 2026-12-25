package utez.edu.mx.crudApi.car;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/crud/car")
public class CarController {

    @Autowired
    private CarService carService;

    @GetMapping("")
    public ResponseEntity<?> findAll() {
        return carService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable int id){
        return carService.findById(id);
    }

    @PostMapping("")
    public ResponseEntity<?> save(@RequestBody Car car) {
        return carService.save(car);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@RequestBody Car car, @PathVariable long id){
        return carService.update(car, id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable long id){
        return carService.delete(id);
    }
}
