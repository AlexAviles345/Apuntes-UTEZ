package utez.edu.mx.integradora4D_EDPAW.modules.supermarket.DTO;

import utez.edu.mx.integradora4D_EDPAW.modules.client.DTO.ClientDTO;
import utez.edu.mx.integradora4D_EDPAW.modules.product.DTO.ProductSupermarketDTO;
import utez.edu.mx.integradora4D_EDPAW.modules.product.Product;

import java.util.List;

public class SupermarketDTO {

    // ATRIBUTOS
    private double fullPayment;
    private ClientDTO client;
    private List<ProductSupermarketDTO> products;


    //CONSTRUCTORES
    public SupermarketDTO() {
    }

    public SupermarketDTO(double fullPayment, ClientDTO client, List<ProductSupermarketDTO> products) {
        this.fullPayment = fullPayment;
        this.client = client;
        this.products = products;
    }


    //GETTERS and SETTERS
    public double getFullPayment() {
        return fullPayment;
    }

    public void setFullPayment(double fullPayment) {
        this.fullPayment = fullPayment;
    }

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
