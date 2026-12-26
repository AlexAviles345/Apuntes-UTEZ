package com.example.Adventure_API.controllers;

import com.example.Adventure_API.entity.Adventure;
import com.example.Adventure_API.services.TravelAdventureService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/traveladventures")
public class TravelAdventureController {

    @Autowired
    private TravelAdventureService travelAdventureService;

    @GetMapping("")
    public List<Adventure> getAllTravelAdventures() {
        return travelAdventureService.findAll();
    }

    @GetMapping("/bycountry/{country}")
    public List<Adventure> getAllTravelAdventuresByCountry(@PathVariable String country) {
        return travelAdventureService.findByCountry(country);
    }

    @GetMapping("/bystate")
    public List<Adventure> getAllTravelAdventuresByState(@RequestParam String state) {
        return travelAdventureService.findByState(state);
    }

    @PostMapping("")
    public Adventure addTravelAdventure(@RequestBody Adventure adventure) {
        return travelAdventureService.save(adventure);
    }

    @PutMapping("/{id}")
    public Adventure updateAdventure(@PathVariable Long id, @RequestBody Adventure adventure) {
        Optional<Adventure> adventureOp = travelAdventureService.findById(id);
        if(!adventureOp.isPresent()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encontró el registro");
        }
        adventure.setId(adventureOp.get().getId());
        return travelAdventureService.save(adventure);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAdventure(@PathVariable Long id) {
        Optional<Adventure> adventureOp = travelAdventureService.findById(id);
        if(!adventureOp.isPresent()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encontró el recurso");
        }
        travelAdventureService.deleteById(adventureOp.get().getId());
        return ResponseEntity.noContent().build();
    }

}
