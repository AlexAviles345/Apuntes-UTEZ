package com.superheros.api.repository;

import com.superheros.api.entity.SuperPowerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SuperPowerRepository extends JpaRepository<SuperPowerEntity, Integer> {

}
