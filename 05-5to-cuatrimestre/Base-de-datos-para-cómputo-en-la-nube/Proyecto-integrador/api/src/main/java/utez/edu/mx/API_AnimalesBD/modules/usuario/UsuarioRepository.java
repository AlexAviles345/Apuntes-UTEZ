package utez.edu.mx.API_AnimalesBD.modules.usuario;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends MongoRepository<UsuarioEntity, String> {

    @Query("{ 'correo': ?0 }")
    List<UsuarioEntity> findPorCorreoList(String email);

    Optional<UsuarioEntity> findByCorreo(String correo);
}
