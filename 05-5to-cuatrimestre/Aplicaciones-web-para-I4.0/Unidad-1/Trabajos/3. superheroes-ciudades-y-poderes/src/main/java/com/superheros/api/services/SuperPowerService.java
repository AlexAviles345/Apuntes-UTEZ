package com.superheros.api.services;

import com.superheros.api.entity.SuperPowerEntity;
import com.superheros.api.repository.SuperPowerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class SuperPowerService {

    @Autowired
    SuperPowerRepository superPowerRepository;

    public List<SuperPowerEntity> findAll() {
        return this.superPowerRepository.findAll();
    }

    public SuperPowerEntity getById(Integer id) {
        return this.superPowerRepository.findById(id)
                .orElseThrow(
                        ()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encontro con ID: " + id)
                );
    }

    public SuperPowerEntity save(SuperPowerEntity superPower) {
        return this.superPowerRepository.save(superPower);
    }

    public void deleteById(Integer id) {
        if(!this.superPowerRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encontro con ID: " + id);
        }
        this.superPowerRepository.deleteById(id);
    }

}
