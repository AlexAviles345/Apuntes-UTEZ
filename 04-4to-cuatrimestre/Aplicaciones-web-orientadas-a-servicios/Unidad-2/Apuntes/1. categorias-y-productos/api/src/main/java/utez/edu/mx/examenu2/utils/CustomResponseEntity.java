package utez.edu.mx.examenu2.utils;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class CustomResponseEntity {
    private Map<String, Object> body;

    public ResponseEntity<?> getOK(String msg, String stt, int code, Object data){
        body = new HashMap<>();

        body.put("message", msg);
        body.put("status", stt);
        body.put("code", code);
        if(data != null) {
            body.put("data", data);
        }

        return new ResponseEntity<>(body, code == 200 ? HttpStatus.OK : HttpStatus.CREATED);
    }

    public ResponseEntity<?> get400(){
        body = new HashMap<>();

        body.put("message", "Error al realizar la operacion");
        body.put("status", "BAD_REQUEST");
        body.put("code", 400);

        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<?> get404(){
        body = new HashMap<>();

        body.put("message", "Recurso no encontrado");
        body.put("status", "NOT_FOUND");
        body.put("code", 404);

        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }
}
