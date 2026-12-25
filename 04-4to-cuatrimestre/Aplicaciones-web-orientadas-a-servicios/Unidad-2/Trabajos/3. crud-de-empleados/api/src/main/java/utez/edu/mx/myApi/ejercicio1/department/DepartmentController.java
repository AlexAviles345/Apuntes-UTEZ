package utez.edu.mx.myApi.ejercicio1.department;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utez.edu.mx.myApi.ejercicio1.bill.Bill;

@RestController
@RequestMapping("/api/department")
@CrossOrigin(origins = {"*"})
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    @GetMapping("")
    public ResponseEntity<?> findAll() {
        return departmentService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable int id) {
        return departmentService.findById(id);
    }

    @PostMapping("")
    public ResponseEntity<?> save(@RequestBody Department department) {
        return departmentService.save(department);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@RequestBody Department department, @PathVariable int id) {
        return departmentService.update(department, id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id) {
        return departmentService.delete(id);
    }
}
