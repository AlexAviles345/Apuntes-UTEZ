package com.example.Adventure_API.repository;

import java.util.List;
import java.util.Optional;

import com.example.Adventure_API.entity.Adventure;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TravelAdventureRepository extends JpaRepository<Adventure, Long> {
    public List<Adventure> findByCountry(String country);

    public List<Adventure> findByState(String state);

}
