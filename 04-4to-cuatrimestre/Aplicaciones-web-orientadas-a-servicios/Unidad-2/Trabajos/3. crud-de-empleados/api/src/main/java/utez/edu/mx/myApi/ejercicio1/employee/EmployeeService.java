package utez.edu.mx.myApi.ejercicio1.employee;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;



import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;

    @Transactional(readOnly = true)
    public ResponseEntity<?> findAll() {
        HashMap<String, Object> body = new HashMap<>(); // K = key y V value
        List<Employee> list = employeeRepository.findAll();

        body.put("message", list.isEmpty() ? "Aun no hay registros" : "Operacion exitosa");
        body.put("status", "OK");
        body.put("code", 200);
        body.put("data", list);

        return new ResponseEntity<>(body, HttpStatus.OK);
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> findById(long id) {
        HashMap<String, Object> body = new HashMap<>(); // K = key y V value
        Employee found = employeeRepository.findById(id);

        body.put("message", found == null ? "El registro no existe" : "Operacion exitosa");
        body.put("status", found == null ? "NOT_FOUND" : "OK");
        body.put("code", found == null ? 404 : 200);
        body.put("data", found);

        return new ResponseEntity<>(body, found == null ? HttpStatus.BAD_REQUEST : HttpStatus.OK);
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> save(Employee employee) {
        HashMap<String, Object> body = new HashMap<>();
        Employee saved = null;
        try {
            saved = employeeRepository.save(employee);
        }
        catch (Exception e) {
            e.printStackTrace();
            System.out.println(e.getMessage());
        }

        body.put("message", saved == null ? "No se registró la información" : "Operacion exitosa");
        body.put("status", saved == null ? "BAD_REQUEST" : "OK");
        body.put("code", saved == null ? 400 : 200);
        body.put("data", saved == null ? null : saved.getId());
        return new ResponseEntity<>(body, saved == null ? HttpStatus.BAD_REQUEST : HttpStatus.OK); // Terminar
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> update(Employee employee, long id) {
        HashMap<String, Object> body = new HashMap<>();
        Employee updated = null;
        if(employeeRepository.findById(id) != null) {
            employee.setId(id);
            try {
                updated = employeeRepository.save(employee);
            }
            catch (Exception e) {
                e.printStackTrace();
                System.out.println(e.getMessage());
            }

            body.put("message", updated == null ? "No se registró la información" : "Operacion exitosa");
            body.put("status", updated == null ? "BAD_REQUEST" : "OK");
            body.put("code", updated == null ? 400 : 200);
            return new ResponseEntity<>(body, updated == null ? HttpStatus.BAD_REQUEST : HttpStatus.OK); // Terminar
        }
        else{
            body.put("message", "No se encontró el registro");
            body.put("status", "NOT_FOUND");
            body.put("code", 404);
            return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST); // Terminar

        }

    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> deleteById(long id) {
        HashMap<String, Object> body = new HashMap<>();
        HttpStatus status = null;
        if(employeeRepository.findById(id) != null) {
            try {
                employeeRepository.deleteById(id);

                body.put("message", "Operacion exitosa");
                body.put("status", "OK");
                body.put("code", 200);
                status = HttpStatus.OK;
            }
            catch (Exception e) {
                e.printStackTrace();
                System.out.println(e.getMessage());

                body.put("message", "No se realizo la eliminacion");
                body.put("status", "BAD_REQUEST");
                body.put("code", 400);
                status = HttpStatus.BAD_REQUEST;
            }
        }
        else{
            body.put("message", "No se encontro el registro");
            body.put("status", "NOT_FOUND");
            body.put("code", 404);
            status = HttpStatus.BAD_REQUEST;
        }
        return new ResponseEntity<>(body, status); // Terminar
    }
}
