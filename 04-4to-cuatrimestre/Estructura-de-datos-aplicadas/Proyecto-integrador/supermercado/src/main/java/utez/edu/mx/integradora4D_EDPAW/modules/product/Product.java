package utez.edu.mx.integradora4D_EDPAW.modules.product;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import utez.edu.mx.integradora4D_EDPAW.modules.product_cart.ProductCart;

import java.util.List;

@Entity
@Table(name= "product")
public class Product {

    //ATRIBUTOS
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "price", nullable = false)
    private double price;

    // ATRIBUTOS DE RELACION
    @OneToMany (mappedBy = "product")
    @JsonIgnore
    private List<ProductCart> productsCart ;


    //CONSTRUCTORES
    public Product() {
    }

    public Product(long id, String name, double price, List<ProductCart> productsCart) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.productsCart = productsCart;
    }

    //GETTERS and SETTERS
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

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public List<ProductCart> getProductsCart() {
        return productsCart;
    }

    public void setProductsCart(List<ProductCart> productsCart) {
        this.productsCart = productsCart;
    }
}
