package utez.edu.mx.API_AnimalesBD.modules.especie;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/especie")
@CrossOrigin(origins = "*")
public class EspecieController {

    @Autowired
    private EspecieService especieService;

    @GetMapping("/all")
    public List<EspecieEntity> getAllEspecies() {
        return especieService.getAllEspecies();
    }

    @GetMapping("/{id}")
    public EspecieEntity findEspecieById(@PathVariable("id") String id) {
        return especieService.findEspecieById(id);
    }

    @PostMapping("/save")
    public EspecieEntity saveEspecie(@Valid @RequestBody EspecieEntity especie) {
        return especieService.saveEspecie(especie);
    }

    @PutMapping("/update")
    public EspecieEntity updateEspecie(@Valid @RequestBody EspecieEntity especie) {
        return especieService.updateEspecie(especie);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteEspecie(@PathVariable("id") String id){
        return especieService.deleteEspecie(id);
    }
}
