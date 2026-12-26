package com.escuela.api.repository;

import com.escuela.api.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity, Long> {
    // Optional<StudentEntity> findStudentEntityById(long id);
}
