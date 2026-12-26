package com.superheros.api.controllers;

import com.superheros.api.entity.SuperPowerEntity;
import com.superheros.api.repository.SuperPowerRepository;
import com.superheros.api.services.SuperPowerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/superpower/")//Base path: la base de la url
public class SuperPowerController {

    @Autowired
    private SuperPowerService servicePowerService;

    @GetMapping()
    public List<SuperPowerEntity> getAll(){
        return servicePowerService.findAll();
    }

    @PostMapping("path")
    public SuperPowerEntity postMethodName(@RequestBody SuperPowerEntity superPower){
        return this.servicePowerService.save(superPower);
    }

}
