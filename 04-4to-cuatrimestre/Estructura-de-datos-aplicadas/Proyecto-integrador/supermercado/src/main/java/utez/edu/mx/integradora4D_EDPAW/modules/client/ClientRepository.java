package utez.edu.mx.integradora4D_EDPAW.modules.client;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
    List<Client> findAll();
    Client findById(long id);
    // Guardar: crea registro y actualizar: si viene id
    Client save(Client client);
    void deleteById(long id);
}
