package utez.edu.mx.examenu2.modules.product;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import utez.edu.mx.examenu2.modules.category.Category;

import java.util.List;

public interface ProductRepository extends CrudRepository<Product, Long> {
    List<Product> findAll();
    Product findById(long id);
    // Guardar: crea registro y actualizar: si viene id
    Product save(Product product);

    @Modifying
    @Query(value = "UPDATE product SET status = NOT status WHERE id = :id", nativeQuery = true)
    void changeStatus(@Param("id") long id);
}
