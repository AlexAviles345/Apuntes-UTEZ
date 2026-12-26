package com.superheros.api.repository;

import com.superheros.api.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Integer> {
    // Se utiliza findBy + "Nombre del atributo" para que genere solito la consulta
    public Optional<UserEntity> findByUsername(String username);
}
