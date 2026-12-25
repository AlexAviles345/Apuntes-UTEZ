package utez.edu.mx.examenu2.modules.category;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findAll();
    Category findById(long id);
    // Guardar: crea registro y actualizar: si viene id
    Category save(Category category);




}
