package utez.edu.mx.API_AnimalesBD.modules.especie;

import com.mongodb.MongoException;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import utez.edu.mx.API_AnimalesBD.modules.animal.AnimalEntity;
import utez.edu.mx.API_AnimalesBD.modules.animal.AnimalRepository;

import java.util.List;
import java.util.Optional;

@Service
public class EspecieService {

    @Autowired
    EspecieRepository especieRepository;

    @Autowired
    AnimalRepository animalRepository;


    @Transactional(readOnly = true)
    public List<EspecieEntity> getAllEspecies() {
        return especieRepository.findAll();
    }

    @Transactional(readOnly = true)
    public EspecieEntity findEspecieById(String id){
        Optional<EspecieEntity> especie = especieRepository.findById(id);

        // Si no se encontro la especie, se retorna un NOT_FOUND
        if(especie.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Especie no encontrada");
        }
        else{
            return especie.get();
        }
    }

    @Transactional(rollbackFor = {Exception.class, MongoException.class})
    public EspecieEntity saveEspecie(EspecieEntity especie) {
        try {
            return especieRepository.save(especie);
        } catch (Exception e){
            e.printStackTrace();
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error al guardar la especie");
        }
    }

    @Transactional(rollbackFor = {Exception.class, MongoException.class})
    public EspecieEntity updateEspecie(EspecieEntity especie) {
        // Se verifica que el id no sea nulo
        if(especie.getId() == null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El id de la especie no debe ser nulo");
        }

        // Se verifica que el id exista
        if(especieRepository.findById(especie.getId()).isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "La especie a actualizar no existe");
        }

        // Se actualiza la especie
        try {
            return especieRepository.save(especie);
        } catch (Exception e){
            e.printStackTrace();
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error al actualizar la especie");
        }
    }

    @Transactional(rollbackFor = {Exception.class, MongoException.class})
    public String deleteEspecie(String id) {
        Optional<EspecieEntity> especieFound = especieRepository.findById(id);

        // Se verifica que el id exista
        if(especieFound.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Especie no encontrada");
        }

        // Se verifica que no tenga especies asignadas
        ObjectId idObject = new ObjectId(id); // Se construye un ObjectId para la busqueda
        List<AnimalEntity> animalesConEspecieBuscada = animalRepository.getAnimalesConEspecie(idObject);

        if(!animalesConEspecieBuscada.isEmpty()){
            // Mensajes de apoyo
            System.out.println("No se puede eliminar la especie porque tiene animales relacionados");
            System.out.println("Numero de animales relacionados con la especie: " + animalesConEspecieBuscada.size());

            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No se puede eliminar una especie que ya tengan animales relacionados");
        }
        else{
            System.out.println("Se puede eliminar correctamente la especie");
        }

        // Se elimina la especie
        try {

            especieRepository.deleteById(id);
            return "Se ha eliminado correctamente a la especie " + especieFound.get().getNombreComun();

        } catch (Exception e){
            e.printStackTrace();
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error al eliminar la especie");
        }
    }
}
