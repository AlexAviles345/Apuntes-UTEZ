package com.example.demo.utils;

import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.BinaryOperator;

@Service
public class CustomResponseEntity {
    Map<String, Object> body;

    public ResponseEntity<?> get400Response() {
        body = new HashMap<>();

        body.put("data", null);
        body.put("message", "Fallo interno del sistema");
        body.put("status", "BAD_REQUEST");
        body.put("code", "400");

        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<?> get200Response(String message, Object data ) {
        body = new HashMap<>();

        body.put("data", data);
        body.put("message", message);
        body.put("status", "OK");
        body.put("code", "200");

        return new ResponseEntity<>(body, HttpStatus.OK);
    }

    public ResponseEntity<?> get201Response(String message ) {
        body = new HashMap<>();

        body.put("data", null);
        body.put("message", "Registro exitoso");
        body.put("status", "CREATED");
        body.put("code", "201");

        return new ResponseEntity<>(body, HttpStatus.CREATED);
    }

    public ResponseEntity<?> get404Response(){
        body = new HashMap<>();

        body.put("data", null);
        body.put("message", "Recurso no encontrado");
        body.put("status", "NOT_FOUND");
        body.put("code", "404");

        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }


}
