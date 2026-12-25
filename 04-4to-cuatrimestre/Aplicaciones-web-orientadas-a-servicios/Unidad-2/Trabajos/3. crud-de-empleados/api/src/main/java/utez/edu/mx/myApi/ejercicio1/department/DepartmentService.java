package utez.edu.mx.myApi.ejercicio1.department;

import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentRepository departmentRepository;

    @Transactional(readOnly = true)
    public ResponseEntity<?> findAll() {
        Map<String, Object> body = new HashMap<>();
        List<Department> list = departmentRepository.findAll();

        body.put("message", list.isEmpty() ? "Aun no hay registros" : "Operacion exitosa");
        body.put("code", 200);
        body.put("status", "OK");
        body.put("data", list);
        return new ResponseEntity<>(body, HttpStatus.OK);
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> findById(int id) {
        Department found = departmentRepository.findById(id);
        HashMap<String, Object> body = new HashMap<>();

        body.put("message", found == null ? "Recurso no encontrado" : "Operacion realizada exitosamente");
        body.put("status", found == null ? 404 : 200);
        body.put("data", found);

        return new ResponseEntity<>(body, found == null ? HttpStatus.NOT_FOUND : HttpStatus.OK);
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> save(Department department) {
        HashMap<String, Object> body = new HashMap<>();
        Department saved = null;

        try {
            saved = departmentRepository.save(department);
        }
        catch (Exception e) {
            e.printStackTrace();
            System.out.println(e.getMessage());
        }

        body.put("message", saved != null ? "Registro realizado correctamente" : "Error en el registro");
        body.put("status", saved != null ? 201 : 400);

        return new ResponseEntity<>(body, saved != null ? HttpStatus.CREATED : HttpStatus.BAD_REQUEST); // Terminar
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> update(Department department, int id) {
        HashMap<String, Object> body = new HashMap<>();
        Department updated = null;

        if(departmentRepository.findById(id) != null){
            department.setId(id);

            try {
                updated = departmentRepository.save(department);
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println(e.getMessage());
            }

            body.put("message", updated != null ? "Actualizacion exitosa" : "Error en la actualizacion");
            body.put("status", updated != null ? 201 : 400);
            return new ResponseEntity<>(body, updated != null ? HttpStatus.OK : HttpStatus.BAD_REQUEST);
        }
        else{
            body.put("message", "El registro no existe");
            body.put("status", 404);
            return new ResponseEntity<>(body,  HttpStatus.NOT_FOUND);
        }
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> delete(int id) {
        HashMap<String, Object> body = new HashMap<>();

        if(departmentRepository.findById(id) != null){
            try{
                System.out.println("id a eliminar: " + id);
                departmentRepository.deleteById(id);

                body.put("message", "Registro eliminado correctamente");
                body.put("status", 200);
                return new ResponseEntity<>(body, HttpStatus.OK);

            }catch (Exception e) {
                e.printStackTrace();
                System.out.println(e.getMessage());

                body.put("message", "Error en la eliminacion");
                body.put("status", 400);
                return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
            }
        }
        else{
            body.put("message", "El registro no existe");
            body.put("status", 404);
            return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
        }
    }
}
