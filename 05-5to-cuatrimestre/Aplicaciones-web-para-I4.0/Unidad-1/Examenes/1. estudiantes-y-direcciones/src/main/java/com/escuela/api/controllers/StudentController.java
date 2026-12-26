package com.escuela.api.controllers;

import com.escuela.api.entity.StudentEntity;
import com.escuela.api.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/getAll")
    public List<StudentEntity> getAllStudents() {
        return this.studentService.getAllStudents();
    }

    @GetMapping("/getById/{id}")
    public Optional<StudentEntity> getstudentById(@PathVariable Long id) {
        Optional<StudentEntity> student = this.studentService.findStudentById(id);
        System.out.println("AAAAAAAAAAAA");
        if (!student.isPresent()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encontro el id del estudiante");
        }
        return student;
    }

    @PutMapping("/update/{id}")
    public StudentEntity updateStudent(@PathVariable Long id, @RequestBody StudentEntity student) {

        Optional<StudentEntity> studentOptional = this.studentService.findStudentById(id);
        if (!studentOptional.isPresent()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encontro el id del estudiante");
        }
        return this.studentService.updateStudent(id, student);
    }

    @PostMapping("/save")
    public StudentEntity saveStudent(@RequestBody StudentEntity student) {
        return this.studentService.saveStudent(student);
    }

}
