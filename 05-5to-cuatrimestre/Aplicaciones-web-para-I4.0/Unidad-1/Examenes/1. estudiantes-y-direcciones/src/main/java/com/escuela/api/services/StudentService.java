package com.escuela.api.services;

import com.escuela.api.entity.StudentEntity;
import com.escuela.api.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public List<StudentEntity> getAllStudents() {
        return this.studentRepository.findAll();
    }

    public Optional<StudentEntity> findStudentById(Long id) {
        Optional<StudentEntity> student = this.studentRepository.findById(id);
        return student;
    }

    public StudentEntity updateStudent(Long id, StudentEntity student) {
        student.setId(id);
        StudentEntity studentUpdated = this.studentRepository.save(student);
        return studentUpdated;
    }

    public StudentEntity saveStudent(StudentEntity student) {
        StudentEntity studentSaved = this.studentRepository.save(student);
        return studentSaved;
    }

}
