package com.superheros.api.services;

import com.superheros.api.entity.CityEntity;
import com.superheros.api.repository.CityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CityService {

    @Autowired
    private CityRepository cityRepository;

    public List<CityEntity> findAll() {
        return cityRepository.findAll();
    }

    public CityEntity getById(Integer id){
        return this.cityRepository.findById(id).
                orElseThrow(
                        () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encontro el ID: " + id)
                );
    }

    public CityEntity save(CityEntity city){
        return this.cityRepository.save(city);
    }

    public void deleteById(Integer id){
        if(!this.cityRepository.existsById(id)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encontro el ID: " + id);
        }
        this.cityRepository.deleteById(id);

    }
}
