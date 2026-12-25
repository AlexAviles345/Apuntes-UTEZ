package utez.edu.mx.integradora4D_EDPAW.modules.product_cart;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import utez.edu.mx.integradora4D_EDPAW.modules.client.Client;
import utez.edu.mx.integradora4D_EDPAW.modules.product.Product;

import java.util.List;
@Entity
@Table(name = "product_cart")
public class ProductCart {

    //ATRIBUTOS
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private long id;

    //- cantidad: Cantidad del producto en el carrito.
    @Column(name = "amount", nullable = false)
    private int amount;


    // ATRIBUTOS DE RELACION
    //- cliente: Relación ManyToOne con Cliente.
    @ManyToOne
    @JoinColumn(name = "id_client", nullable = false)
    private Client client;

    //- producto: Relación ManyToOne con Producto.
    @ManyToOne
    @JoinColumn(name = "id_product", nullable = false)
    private Product product;


    //CONSTRUCTORES
    public ProductCart() {
    }

    public ProductCart(long id, int amount, Client client, Product product) {
        this.id = id;
        this.amount = amount;
        this.client = client;
        this.product = product;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
}
