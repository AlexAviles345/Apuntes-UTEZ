
package utez.edu.mx.integradora4D_EDPAW.modules.product_cart;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductCartRepository extends JpaRepository<ProductCart, Long> {
    List<ProductCart> findAll();
    ProductCart findById(long id);
    // Guardar: crea registro y actualizar: si viene id
    ProductCart save(ProductCart productCart);
    void deleteById(long id);

    // Consulta para encontrar los productos del carrito de una persona
    @Query(value = "SELECT * FROM product_cart WHERE id_client = :idClient", nativeQuery = true)
    List<ProductCart> findProductsInCart(@Param("idClient") long idClient);

    // Consulta para encontrar los productos del carrito de una persona con detalles del producto
    @Query(value = "SELECT p.*, pc.id AS id_cart, pc.amount, pc.id_client, pc.id_product " +
            "FROM product_cart pc INNER JOIN product p ON pc.id_product = p.id WHERE pc.id_client = :idClient", nativeQuery = true)
    List<ProductCart> findProductsInCartWithDetails(@Param("idClient") long idClient);

    // Consulta para encontrar un producto de un carrito de una persona
    @Query(value = "SELECT * FROM product_cart WHERE id_client = :idClient AND id_product = :idProduct", nativeQuery = true)
    ProductCart findProductCartClient(@Param("idClient") long idClient, @Param("idProduct") long idProduct);

    @Modifying
    @Query(value = "DELETE FROM product_cart WHERE id_client = :idClient", nativeQuery = true)
    void emptyCart(@Param("idClient") long idClient);
}
