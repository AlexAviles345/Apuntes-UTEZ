package utez.edu.mx.API_AnimalesBD.modules.animal;

import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;
import org.bson.types.ObjectId;

import java.util.List;

@Repository
public interface AnimalRepository extends MongoRepository<AnimalEntity, String> {

    // Se busca los animales que ya tengan la especie buscada asignada
    @Query("{ 'especieEntity._id': ?0 }")
    List<AnimalEntity> getAnimalesConEspecie(ObjectId idEspecie);


    // Consulta que busca animales en base al patron de su nombre
    @Aggregation(pipeline = {
            "{ $match: { nombre: { $regex: ?0, $options: 'i' } } }",
            "{ $skip: ?1 }",
            "{ $limit: ?2 }"}
    )
    List<AnimalEntity> getAnimalesPorPatronNombre(String patronNombre, int offset, int limit);

    // Consulta que cuenta el numero de animales que coinciden con el patron de su nombre
    @Aggregation(pipeline = {
            "{ $match: { nombre: { $regex: ?0, $options: 'i' } } }",
            "{ $count: \"numero_registros\" }"}
    )
    long countAnimalesPorPatronNombre(String patronNombre);


}
