package utez.edu.mx.API_AnimalesBD.modules.imagenAnimal;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ImagenAnimalRepository extends MongoRepository<ImagenAnimalEntity, String> {
}
