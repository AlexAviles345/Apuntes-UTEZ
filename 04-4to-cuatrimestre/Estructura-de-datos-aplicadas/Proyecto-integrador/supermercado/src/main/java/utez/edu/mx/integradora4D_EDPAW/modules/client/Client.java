package utez.edu.mx.integradora4D_EDPAW.modules.client;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import utez.edu.mx.integradora4D_EDPAW.modules.product.Product;
import utez.edu.mx.integradora4D_EDPAW.modules.product_cart.ProductCart;

import java.util.List;

@Entity
@Table(name = "client")
public class Client {

    //ATRIBUTOS
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private long id;

    @Column(name = "name", nullable = false)
    private String name;

    // ATRIBUTOS DE RELACION
    //Relación: @OneToMany con CarritoProducto.

    @OneToMany (mappedBy = "client")
    @JsonIgnore
    private List<ProductCart> productCarts; ;

    //CONSTRUCTORES


    public Client() {
    }

    public Client(long id, String name, List<ProductCart> productCarts) {
        this.id = id;
        this.name = name;
        this.productCarts = productCarts;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<ProductCart> getProductCarts() {
        return productCarts;
    }

    public void setProductCarts(List<ProductCart> productCarts) {
        this.productCarts = productCarts;
    }
}
