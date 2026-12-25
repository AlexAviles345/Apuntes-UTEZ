package utez.edu.mx.integradora4D_EDPAW.modules.product_cart.DTO;

import utez.edu.mx.integradora4D_EDPAW.modules.client.DTO.ClientDTO;
import utez.edu.mx.integradora4D_EDPAW.modules.product.DTO.ProductSupermarketDTO;

import java.util.List;

public class ProductsCartWithClientDTO {

    // ATRIBUTOS
    private ClientDTO client;
    private List<ProductSupermarketDTO> products;

    //CONSTRUCTORES
    public ProductsCartWithClientDTO() {
    }

    public ProductsCartWithClientDTO(ClientDTO client, List<ProductSupermarketDTO> products) {
        this.client = client;
        this.products = products;
    }

    //GETTERS and SETTERS
    public ClientDTO getClient() {
        return client;
    }

    public void setClient(ClientDTO client) {
        this.client = client;
    }

    public List<ProductSupermarketDTO> getProducts() {
        return products;
    }

    public void setProducts(List<ProductSupermarketDTO> products) {
        this.products = products;
    }
}
