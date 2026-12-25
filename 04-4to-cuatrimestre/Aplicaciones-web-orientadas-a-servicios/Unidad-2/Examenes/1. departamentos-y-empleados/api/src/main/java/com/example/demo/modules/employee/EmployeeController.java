package com.example.demo.modules.employee;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/examen/employee")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @GetMapping()
    public ResponseEntity<?> findAll() {
        return employeeService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable("id") long id) {
        return employeeService.findById(id);
    }

    @PostMapping("")
    public ResponseEntity<?> save(@RequestBody Employee employee) {
        return employeeService.save(employee);
    }

    @PutMapping("")
    public ResponseEntity<?> update(@RequestBody Employee employee) {
        return employeeService.update(employee);
    }

    @DeleteMapping("")
    public ResponseEntity<?> deleteById(@RequestBody Employee employee) {
        return employeeService.deleteById(employee);
    }
}


