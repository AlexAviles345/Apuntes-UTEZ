package utez.edu.mx.paqueteria.utils;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service // Funciona para decirle a spring que esa clase va a funcionar como servicio
public class CustomResponseEntity {
    private Map<String, Object> body; // K es key, el nombre del valor; Y V es valor, el que se esta almacenando

    // Funcion = acceso tipo_dato nombre_funcion(tipo_dato nombre_p)
    // getOkReponse("", "", 0, null) argumentos
    public ResponseEntity<?> getOkResponse( String message, String status, int code, Object data ) {
        body = new HashMap<>();
        // body.put(K, V);
        body.put("mesagge", message);
        body.put("status", status);
        body.put("code", code);
        if(data != null) { // Para consultas, findAll, findById
            body.put("data", data);
        }
        return new ResponseEntity<>(body, HttpStatus.OK);
    }

    public ResponseEntity<?> get400Response(  ) {
        body = new HashMap<>();
        body.put("mesagge", "Error al realizar la operacion");
        body.put("status", "BAD_REQUEST");
        body.put("code", 400);

        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<?> get404Response(  ) {
        body = new HashMap<>();
        body.put("mesagge", "Recurso no encontrado");
        body.put("status", "NOT_FOUND");
        body.put("code", 404);

        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }

}
