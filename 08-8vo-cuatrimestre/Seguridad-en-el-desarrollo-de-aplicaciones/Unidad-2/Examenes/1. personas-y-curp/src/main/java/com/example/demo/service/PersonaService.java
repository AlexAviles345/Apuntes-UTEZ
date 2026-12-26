package com.example.demo.service;

import com.example.demo.model.Persona;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

@Service
public class PersonaService {

    private final List<Persona> personas = new ArrayList<>();
    private int contador = 1;

    public List<Persona> obtenerPersonas() {
        return personas;
    }

    public Persona crearPersona(Persona persona) {

        validarEdad(persona);
        validarCurpConFecha(persona);

        persona.setConsecutivo(generarConsecutivo(persona.getCurp()));
        personas.add(persona);
        contador++;

        return persona;
    }

    private void validarEdad(Persona persona) {

        int edadCalculada = Period.between(
                persona.getFechaNacimiento(),
                LocalDate.now()
        ).getYears();

        if (edadCalculada != persona.getEdad()) {
            throw new RuntimeException("La edad no coincide con la fecha de nacimiento");
        }
    }

    private void validarCurpConFecha(Persona persona) {

        String fechaCurp = persona.getCurp().substring(4, 10);

        String fechaNacimientoFormateada = String.format("%02d%02d%02d",
                persona.getFechaNacimiento().getYear() % 100,
                persona.getFechaNacimiento().getMonthValue(),
                persona.getFechaNacimiento().getDayOfMonth()
        );

        if (!fechaCurp.equals(fechaNacimientoFormateada)) {
            throw new RuntimeException("La CURP no coincide con la fecha de nacimiento");
        }
    }

    private String generarConsecutivo(String curp) {

        String primeras4 = curp.substring(0, 4);
        String ultimas2 = curp.substring(curp.length() - 2);

        return primeras4 + ultimas2 + String.format("%03d", contador);
    }
}
