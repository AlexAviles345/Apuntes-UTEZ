package com.example.Adventure_API.services;

import java.util.List;
import java.util.Optional;

import com.example.Adventure_API.entity.Adventure;
import com.example.Adventure_API.repository.TravelAdventureRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TravelAdventureService {

    @Autowired
    TravelAdventureRepository travelAdventureRepo;

    public Optional<Adventure> findById(Long id) {
        return travelAdventureRepo.findById(id);
    }

    public List<Adventure> findByCountry(String country) {
        return travelAdventureRepo.findByCountry(country);
    }

    public List<Adventure> findByState(String state) {
        return travelAdventureRepo.findByState(state);
    }

    public List<Adventure> findAll() {
        return travelAdventureRepo.findAll();
    }

    public Adventure save(Adventure adventure) {
        return travelAdventureRepo.save(adventure);
    }

    public void deleteById(Long id) {
        if (!travelAdventureRepo.existsById(id)) {
            throw new RuntimeException("Adventure not found with ID: " + id);
        }
        travelAdventureRepo.deleteById(id);
    }

}
