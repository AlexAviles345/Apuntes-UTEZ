package com.superheros.api.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.superheros.api.entity.SuperheroEntity;
import com.superheros.api.services.SuperheroService;
import org.springframework.web.server.ResponseStatusException;

@RestController
// RestController incluye Controller y ResponseBody
@RequestMapping("/api/superheroes") // Traza los caminos que tendra este controlador
public class SuperheroController {

    private final SuperheroService superheroService;

    @Autowired
    public SuperheroController(SuperheroService superheroService) {
        this.superheroService = superheroService;
    }

    // Sirve tambien para definir endpoints a nivel de clase
    //@RequestMapping(path = "", method=RequestMethod.GET) 

//    @RequestMapping(method = RequestMethod.POST)
//    public String requestMethodName(@RequestParam String param){
//        return new String("Example POST");
//    }
//
//    @GetMapping()
//    public String getMethodName(@RequestParam String param){
//        return new String();
//    }
//
//    // Se lo pasa como datos atachados en el link
//    @PostMapping()
//    public String postMethodName(@RequestParam String name){
//        System.out.println("Hola" + name);
//        String congrats = "Hola y bienvenido: " + name;
//        return congrats;
//    }
//
//    @GetMapping("params/{id}")
//    public String exampleRequestParamGet(@PathVariable int id){
//        return "El id solicitado es: " + id;
//    }
//
//    @PostMapping("params/{ISBN}")
//    public String requestAndPath(@PathVariable String ISBN, @RequestParam String name){
//        return "El libro se llama: " + name + " y su ISBN es:" + ISBN;
//    }
//
//
//    @PostMapping("body")
//    public String requestBodyGet1(@RequestBody SuperheroEntity hero){
//        System.out.println(hero.getName());
//        System.out.println(hero.getPower());
//        System.out.println(hero.getRealName());
//        return new String();
//    }
//
//    @GetMapping("errorHandling")
//    public String getErrorHandling(@RequestParam String ISBN){
//        Double formatedNumber = 0.0;
//        try{
//            formatedNumber = Double.parseDouble(ISBN);
//            return "Datos validados: " + ISBN;
//        }
//        catch(Exception e) {
//            throw new ResponseStatusException(HttpStatus.NOT_ACCEPTABLE , "El formato es incorrecto");
//        }
//    }




    @GetMapping("/crud")
    public List<SuperheroEntity> getAllSuperheroes() {
        return superheroService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<SuperheroEntity> getSuperheroById(@PathVariable Long id) {
        Optional<SuperheroEntity> HeroOp = superheroService.findById(id);
        if(!HeroOp.isPresent()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encontro ese registro");
        }
        return superheroService.findById(id);
    }

    @PostMapping("/crud")
    public SuperheroEntity createSuperhero(@RequestBody SuperheroEntity superhero) {
        return superheroService.save(superhero);
    }

    @PutMapping("/{id}")
    public SuperheroEntity updateSuperhero(@PathVariable Long id, @RequestBody SuperheroEntity superhero) {
        superhero.setId(id);
        return superheroService.save(superhero);
    }

    @DeleteMapping("crud/{id}")
    public ResponseEntity<Void> deleteSuperhero(@PathVariable Long id) {
        Optional<SuperheroEntity> HeroOp = superheroService.findById(id);
        if(!HeroOp.isPresent()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encontro ese registro");
        }
        superheroService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}