package com.escuela.api.controllers;

import com.escuela.api.entity.AddressEntity;
import com.escuela.api.entity.StudentEntity;
import com.escuela.api.services.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.amqp.RabbitConnectionDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/address")
public class AddressController {

    @Autowired
    private AddressService addressService;

    @GetMapping("/getAll")
    public List<AddressEntity> findAll() {
        return addressService.findAll();
    }

    @PostMapping("/save")
    public AddressEntity saveAddress(@RequestBody AddressEntity address) {
        return this.addressService.saveAddress(address);
    }
}
