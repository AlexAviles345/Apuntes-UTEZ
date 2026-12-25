package utez.edu.mx.crudApi.car;

import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;

@Service
@Transactional
public class CarService {

    @Autowired
    private CarRepository carRepository;

    @Transactional(readOnly = true)
    public ResponseEntity<?> findAll(){
        List<Car> list = carRepository.findAll();
        HashMap<String,Object> body = new HashMap<>(); // Se crea un hash map como cuerpo de la respuesta, algo asi

        body.put("message", list.isEmpty() ? "Todavia hay registros" : "Consulta realizada correctamente" );
        body.put("status", HttpStatus.OK.value());
        body.put("data", list);

        return new ResponseEntity<>(body, HttpStatus.OK);
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> findById(int id){
        HashMap<String, Object> body = new HashMap<>();
        Car found = carRepository.findById(id);

        body.put("message", found != null ? "Operacion realizada exitosamente" : "Recurso no encontrado");
        body.put("status", found != null ? HttpStatus.OK.value() : HttpStatus.NOT_FOUND.value()); // 200 0 404
        body.put("data", found);

        return new ResponseEntity<>(body ,found != null ? HttpStatus.OK : HttpStatus.NOT_FOUND);
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> save(Car car){
        HashMap<String,Object> body = new HashMap<>();
        Car saved = null;
        try {
            saved = carRepository.save(car);
        }
        catch(Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
        }

        body.put("message", saved != null ? "Registro realizado correctamente" : "Error en el registro");
        body.put("status", saved != null ? HttpStatus.CREATED.value() : HttpStatus.BAD_REQUEST.value()); // 201 o 400
        body.put("data", saved);

        return new ResponseEntity<> (body, saved != null ?  HttpStatus.CREATED : HttpStatus.BAD_REQUEST);
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> update(Car car, long id){
        HashMap<String, Object> body = new HashMap<>();
        Car updated = null;

        if(carRepository.findById(id) != null){
            car.setId(id);
            try{
                updated = carRepository.save(car);
            }catch (Exception e){
                e.printStackTrace();
                System.out.println(e.getMessage());
            }

            body.put("message", updated != null ? "Actualizacion realizada correctamente" : "Error en la actualizacion");
            body.put("status", updated != null ? HttpStatus.OK.value() : HttpStatus.BAD_REQUEST.value());
            return new ResponseEntity<>(body, updated != null ? HttpStatus.OK : HttpStatus.BAD_REQUEST); // 200 y 400
        }else{
            body.put("message", "El registro no existe");
            body.put("status", HttpStatus.NOT_FOUND); //404
            return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
        }
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> delete( long id ){
        HashMap<String, Object> body = new HashMap<>();
        Car car = null;

        if(carRepository.findById(id) != null){
            try{
                carRepository.deleteById(id);

                body.put("message", "Registro eliminado exitosamente");
                body.put("status", HttpStatus.OK.value()); // 200
                return new ResponseEntity<>(body, HttpStatus.OK);

            }catch (Exception e){
                e.printStackTrace();
                System.out.println(e.getMessage());

                body.put("message", "Error en la eliminacion");
                body.put("status", HttpStatus.BAD_REQUEST.value()); // 400
                return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
            }

        }
        else{
            body.put("message", "El registro no existe");
            body.put("status", HttpStatus.NOT_FOUND.value()); //404
            return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
        }
    }
}
