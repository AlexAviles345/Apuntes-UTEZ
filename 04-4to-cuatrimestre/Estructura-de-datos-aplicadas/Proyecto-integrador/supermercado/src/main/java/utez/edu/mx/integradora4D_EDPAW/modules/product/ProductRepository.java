package utez.edu.mx.integradora4D_EDPAW.modules.product;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import utez.edu.mx.integradora4D_EDPAW.modules.client.Client;
import utez.edu.mx.integradora4D_EDPAW.modules.product_cart.ProductCart;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findAll();
    Product findById(long id);
    // Guardar: crea registro y actualizar: si viene id
    Product save(Product product);
    void deleteById(long id);

    // Consulta para encontrar los productos del carrito de una persona
    @Query(value = "SELECT p.* FROM product p INNER JOIN product_cart pc " +
            "ON p.id = pc.id_product WHERE id_client = :idClient", nativeQuery = true)
    List<Product> findProductsClient(@Param("idClient") long idClient);
}
