package com.superheros.api.controllers;

import com.superheros.api.entity.CityEntity;
import com.superheros.api.services.CityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/city")
public class CityController {

    @Autowired
    private CityService cityService;

    @GetMapping("")
    public List<CityEntity> getAll(){
        return this.cityService.findAll();
    }

    @GetMapping("/{id}")
    public CityEntity getById(@PathVariable Integer id){
        return this.cityService.getById(id);
    }

    @PostMapping("")
    public CityEntity save(@RequestBody CityEntity city){
        return this.cityService.save(city);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id){
        this.cityService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
