package utez.edu.mx.myApi.ejercicio1.bill;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;

@Service
@Transactional
public class BillService {
    @Autowired
    private BillRepository billRepository;

    @Transactional(readOnly = true)
    public ResponseEntity<?> findAll() {
        List<Bill> list = billRepository.findAll();
        HashMap<String, Object> body = new HashMap<>();

        body.put("message", list.isEmpty() ? "Aun no hay registros" : "Operacion realizada correctamente");
        body.put("status", 200);
        body.put("data", list);

        return new ResponseEntity<>(body, HttpStatus.OK);
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> findByEmployeeId(long id) {
        HashMap<String, Object> body = new HashMap<>();
        Bill found = billRepository.findById(id);

        body.put("message", found == null ? "Aun no hay registros" : "Operacion realizada correctamente");
        body.put("status", "OK");
        body.put("code", 200);
        body.put("data", found);

        return new ResponseEntity<>(body, HttpStatus.OK);
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> findById(long id) {
        Bill found = billRepository.findById(id);
        HashMap<String, Object> body = new HashMap<>();

        body.put("message", found == null ? "Recurso no encontrado" : "Operacion realizada exitosamente");
        body.put("status", found == null ? 404 : 200);
        body.put("data", found);

        return new ResponseEntity<>(body, found == null ? HttpStatus.NOT_FOUND : HttpStatus.OK);
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> save(Bill bill) {
        HashMap<String, Object> body = new HashMap<>();
        Bill saved = null;

        try {
            saved = billRepository.save(bill);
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
    public ResponseEntity<?> update(Bill bill, long id) {
        HashMap<String, Object> body = new HashMap<>();
        Bill updated = null;

        if(billRepository.findById(id) != null){
            bill.setId(id);

            try {
                updated = billRepository.save(bill);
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
    public ResponseEntity<?> delete(long id) {
        HashMap<String, Object> body = new HashMap<>();

        if(billRepository.findById(id) != null){
            try{
                System.out.println("id a eliminar: " + id);
                billRepository.deleteById(id);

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
