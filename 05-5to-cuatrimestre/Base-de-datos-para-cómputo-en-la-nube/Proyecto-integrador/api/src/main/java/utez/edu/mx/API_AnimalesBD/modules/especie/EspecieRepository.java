package utez.edu.mx.API_AnimalesBD.modules.especie;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface EspecieRepository extends MongoRepository<EspecieEntity, String> {
}
