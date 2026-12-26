package utez.edu.mx.API_AnimalesBD.modules.animal;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.mongodb.MongoException;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import utez.edu.mx.API_AnimalesBD.modules.animal.DTO.AnimalDatosMinimosDTO;
import utez.edu.mx.API_AnimalesBD.modules.especie.EspecieRepository;
import utez.edu.mx.API_AnimalesBD.modules.imagenAnimal.ImagenAnimalEntity;
import utez.edu.mx.API_AnimalesBD.modules.imagenAnimal.ImagenAnimalRepository;

import java.util.*;

@Service
public class AnimalService {

    @Autowired
    private AnimalRepository animalRepository;

    @Autowired
    private ImagenAnimalRepository imagenAnimalRepository;

    @Autowired
    private EspecieRepository especieRepository;

    @Autowired
    private Validator validator;


    // Metodo para incluir la especie del animal en la entidad
    private AnimalEntity incluirEspecie( AnimalEntity animal ) {
        // Se busca la especie y se incluye
        animal.setEspecie(especieRepository.findById(animal.getEspecie().getId()).get());
        return animal;
    }

    // Metodo para incluirle a una lista de animales, su tipo de especie
    private List<AnimalEntity> incluirEspecieListaAnimales(List<AnimalEntity> animales){
        List<AnimalEntity> animalesConEspecie = new ArrayList<>();

        for ( AnimalEntity animal : animales){
            animalesConEspecie.add(incluirEspecie(animal));
        }

        return  animalesConEspecie;
    }

    // Se transforma cada animal a uno en forma de DTO
    private AnimalDatosMinimosDTO transformAnimalToDTOPagination(AnimalEntity animal){
        return new AnimalDatosMinimosDTO(
                animal.getId(),
                animal.getNombre(),
                animal.getEspecie().getNombreComun(),
                animal.getEspecie().getNombreCientifico(),
                animal.getImagen() != null ? animal.getImagen().getId() : null
        );
    }

    // Transformar una lista de animales a DTO
    private List<AnimalDatosMinimosDTO> transformAnimalListToDTOPagination(List<AnimalEntity> animales){
        List<AnimalDatosMinimosDTO> animalesDTO = new ArrayList<>();

        // Se convierte cada elemento del arreglo a DTO
        for (AnimalEntity animal : animales){
            animalesDTO.add(transformAnimalToDTOPagination(animal));
        }

        return animalesDTO;
    }


    @Transactional(readOnly = true)
    public List<AnimalEntity> getAnimals() {

        return incluirEspecieListaAnimales(animalRepository.findAll());
    }

    @Transactional(readOnly = true)
    public AnimalEntity findAnimalById(String id){
        Optional<AnimalEntity> animal = animalRepository.findById(id);

        // Si no se encontro el animal, se retorna un NOT_FOUND
        if(animal.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Animal no encontrado");
        }
        else{
            return incluirEspecie(animal.get());
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> findAnimalesPorPatronNombre(String nombre, Integer offsetPagination, Integer limitPagination){

        // Se cuenta el numero total de animales buscados
        Long numTotalRegistros = animalRepository.countAnimalesPorPatronNombre(nombre.toLowerCase());

        // Se busca a los animales que coincidan por el patron de su nombre
        List<AnimalEntity> animales =
                animalRepository.getAnimalesPorPatronNombre(nombre.toLowerCase(), offsetPagination, limitPagination);

        // Se le incluye la especie a todos los animales
        animales = incluirEspecieListaAnimales(animales);

        // Se transforman a DTO
        List<AnimalDatosMinimosDTO> animalesDTO = transformAnimalListToDTOPagination(animales);

        // Se adjunta toda la informacion al cuerpo del response
        Map<String, Object> body = new HashMap<>();
        body.put("total_registros", numTotalRegistros);
        body.put("total_pagination", animalesDTO.size());
        body.put("animales", animalesDTO);

        return new ResponseEntity<>(body, HttpStatus.OK);
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> findImagenAnimal(String idAnimal){
        // Se encuentra el animal
        Optional<AnimalEntity> animal = animalRepository.findById(idAnimal);
        // Si no se encontro el animal, se retorna un NOT_FOUND
        if(animal.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Animal no encontrado");
        }

        // Si no tenia imagen asignada, se retorna error
        if(animal.get().getImagen() == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Imagen no disponible");
        }

        // Si no se encontro la imagen se retorna mensaje de error
        Optional<ImagenAnimalEntity> imagenAnimal = imagenAnimalRepository.findById(animal.get().getImagen().getId());
        if(imagenAnimal.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Imagen no disponible");
        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline;filename=\"" + imagenAnimal.get().getNombre() + "\"")
                .contentType(MediaType.parseMediaType(imagenAnimal.get().getTipo()))
                .body(imagenAnimal.get().getDatos());
    }

    @Transactional(rollbackFor = {Exception.class, MongoException.class})
    public AnimalEntity createAnimal(String animalInfoJson, MultipartFile file) {
        // Spring Boot no puede convertir directamente animalInfo en un objeto AnimalEntity
        // Spring Boot espera que @RequestPart reciba un String en formato JSON cuando se usa multipart/form-data, por lo que se maneja la conversión manualmente.
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        AnimalEntity animal;

        // La informacion que llega como string se convierte a objeto
        try {
            animal = objectMapper.readValue(animalInfoJson, AnimalEntity.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error procesando JSON de animal", e);
        }

        // Despues de convertir el String a objeto, Se procede a validar que los campos ingresados sean
        // correctos en cuanto a las validaciones de la entidad
        Set<ConstraintViolation<AnimalEntity>> violations = validator.validate(animal);
        if (!violations.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (ConstraintViolation<AnimalEntity> violation : violations) {
                sb.append(violation.getPropertyPath())
                        .append(": ")
                        .append(violation.getMessage())
                        .append("; ");
            }
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, sb.toString());
        }


        animal.setEstado(true); // Se le pone su estado por defecto como true

        // Si la descripcion no tiene texto, se pone como null
        if(animal.getDescripcion().equals("")){
            animal.setDescripcion(null);
        }

        // Se verifica que el id de la especie exista
        if(especieRepository.findById(animal.getEspecie().getId()).isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Id de especie incorrecto");
        }

        // Si no se adjuntó el archivo, se pone como null
        ImagenAnimalEntity imagenAnimal = null;
        if(file != null){
            // Si se adjunto el parametro pero no se adjunto nada
            if(!file.isEmpty()) {
                try{
                    // Se crea el objeto de la imagen
                    imagenAnimal = new ImagenAnimalEntity(
                            null, file.getOriginalFilename(), file.getContentType(), file.getBytes()
                    );
                }catch (Exception e){
                    e.printStackTrace();
                    throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error procesando JSON de la imagen");
                }
            }

        }

        try{
            ImagenAnimalEntity imagenSaved = null;

            // Primero se guarda la imagen
            if(imagenAnimal != null){
                imagenAnimal = imagenAnimalRepository.save(imagenAnimal);

                // Se asigna el id de esa imagen creada a un nuevo objeto
                imagenSaved = new ImagenAnimalEntity();
                imagenSaved.setId(imagenAnimal.getId());
            }

            // Se le asigna el id de la imagen guardada
            animal.setImagen(imagenSaved);

            // Por ultimo se guarda el registro del animal
            return animalRepository.save(animal);
        }catch (Exception e){
            e.printStackTrace();
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error al crear el animal");
        }

    }

    @Transactional(rollbackFor = {Exception.class, MongoException.class})
    public AnimalEntity updateAnimal(String animalInfoJson, MultipartFile file) {
        // Spring Boot no puede convertir directamente animalInfo en un objeto AnimalEntity
        // Spring Boot espera que @RequestPart reciba un String en formato JSON cuando se usa multipart/form-data, por lo que se maneja la conversión manualmente.
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        AnimalEntity animal;

        // La informacion que llega como string se convierte a objeto
        try {
            animal = objectMapper.readValue(animalInfoJson, AnimalEntity.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error procesando JSON de animal", e);
        }

        // Despues de convertir el String a objeto, Se procede a validar que los campos ingresados sean
        // correctos en cuanto a las validaciones de la entidad
        Set<ConstraintViolation<AnimalEntity>> violations = validator.validate(animal);
        if (!violations.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (ConstraintViolation<AnimalEntity> violation : violations) {
                sb.append(violation.getPropertyPath())
                        .append(": ")
                        .append(violation.getMessage())
                        .append("; ");
            }
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, sb.toString());
        }


        // Se verifica que el id no sea nulo
        if(animal.getId() == null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El id del animal no debe ser nulo");
        }

        // Se verifica que el id del animal exista
        Optional<AnimalEntity> animalFound = animalRepository.findById(animal.getId());
        if(animalFound.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "El animal a actualizar no existe");
        }

        // Se verifica que el id de la especie exista
        if(especieRepository.findById(animal.getEspecie().getId()).isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Id de especie incorrecto");
        }

        // Si no se adjuntó el estado a actualizar
        if(animal.getEstado() == null) {
            AnimalEntity animalOld = animalRepository.findById(animal.getId()).get();
            // Se mantiene el estado anterior
            animal.setEstado(animalOld.getEstado());
        }

        // Si la descripcion no tiene texto, se pone como null
        if(animal.getDescripcion().equals("")){
            animal.setDescripcion(null);
        }

        // Si no se adjuntó el archivo, se pone como null
        ImagenAnimalEntity imagenAnimalUpdated = null;
        if(file != null && !file.isEmpty()) {
            try {
                // Se crea el objeto de la nueva imagen
                imagenAnimalUpdated = new ImagenAnimalEntity(
                        (animalFound.get().getImagen() != null) ? animalFound.get().getImagen().getId() : null,
                        file.getOriginalFilename(), file.getContentType(), file.getBytes()
                );
            } catch (Exception e) {
                e.printStackTrace();
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error procesando JSON de la imagen");
            }
        }

        // Se actualiza la información del animal
        try {
            if(imagenAnimalUpdated != null) {
                // Guardar la nueva imagen
                imagenAnimalUpdated = imagenAnimalRepository.save(imagenAnimalUpdated);

                // Asignar la nueva imagen al animal
                ImagenAnimalEntity imagenSaved = new ImagenAnimalEntity();
                imagenSaved.setId(imagenAnimalUpdated.getId());
                animal.setImagen(imagenSaved);
            }
            // CORRECCIÓN: Si no se proporcionó una nueva imagen pero el animal ya tiene una,
            // mantener la referencia existente
            else if (animal.getImagen() == null && animalFound.get().getImagen() != null) {
                // Si el frontend no envió una imagen pero el animal ya tenía una,
                // mantener la imagen existente
                ImagenAnimalEntity imagenExistente = new ImagenAnimalEntity();
                imagenExistente.setId(animalFound.get().getImagen().getId());
                animal.setImagen(imagenExistente);
            }
            // Si el frontend envió animal.imagen con un ID, esa referencia se mantiene

            return animalRepository.save(animal);
        } catch (Exception e) {
            e.printStackTrace();
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error al guardar el animal");
        }
    }
    @Transactional(rollbackFor = {Exception.class, MongoException.class})
    public String deleteAnimal(String id) {
        Optional<AnimalEntity> animalFound = animalRepository.findById(id);

        // Se verifica que el id exista
        if(animalFound.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Animal no encontrado");
        }


        try {
            // Se elimina la imagen si existe
            if(animalFound.get().getImagen() != null){
                imagenAnimalRepository.deleteById(animalFound.get().getImagen().getId());
            }

            // Se elimina el animal
            animalRepository.deleteById(id);
            return "Se ha eliminado correctamente a " + animalFound.get().getNombre();

        } catch (Exception e){
            e.printStackTrace();
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error al eliminar la especie");
        }
    }

    @Transactional(rollbackFor = {Exception.class, MongoException.class})
    public AnimalEntity updateEstadoAnimal(String id) {
        Optional<AnimalEntity> animalFound = animalRepository.findById(id);

        // Se verifica que el id exista
        if(animalFound.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Animal no encontrado");
        }

        // Se invierte el estado del animal
        if(animalFound.get().getEstado()){
            animalFound.get().setEstado(false);
        }
        else {
            animalFound.get().setEstado(true);
        }

        // Se guardan los cambios del estado del animal
        try{
            return animalRepository.save(animalFound.get());
        }catch (Exception e){
            e.printStackTrace();
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error al actualizar el estado del animal");
        }
    }
}
