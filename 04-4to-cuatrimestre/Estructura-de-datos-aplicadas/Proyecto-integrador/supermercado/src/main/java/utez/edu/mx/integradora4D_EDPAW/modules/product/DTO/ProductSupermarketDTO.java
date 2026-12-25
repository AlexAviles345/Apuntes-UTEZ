package utez.edu.mx.integradora4D_EDPAW.modules.product.DTO;

// Este DTO se muestra cuando el cliente ya compra sus productos
public class ProductSupermarketDTO {

    // ATRIBUTOS
    private long id;
    private String name;
    private double price;
    private int amount;

    // CONSTRUCTORES
    public ProductSupermarketDTO() {
    }

    public ProductSupermarketDTO(long id, String name, double price, int amount) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.amount = amount;
    }

    // GETTERS and SETTERS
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

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }
}
