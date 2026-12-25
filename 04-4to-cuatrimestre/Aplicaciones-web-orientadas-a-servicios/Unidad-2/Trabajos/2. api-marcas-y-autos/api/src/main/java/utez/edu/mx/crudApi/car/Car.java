package utez.edu.mx.crudApi.car;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import utez.edu.mx.crudApi.brand.Brand;

import java.util.Date;

@Entity
@Table(name = "car")
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    @JsonIgnore // Hace que no aparezca al hacer las consultas y devolverlas como JSON
    private long id;

    @Column(name = "plates", nullable = false)
    private String plates;

    @Column(name = "model", nullable = false)
    private String model;

    @Column(name = "color", nullable = false)
    private String color;

    @Column(name = "created_at", nullable = false)
    @Temporal(TemporalType.DATE) // Le dice que se va a guardar en la base de datos como Date
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy") // Hace que en el JSON se muestre con el formato "dd-MM-yyyy"
    private Date createdAt;

    @ManyToOne
    @JoinColumn(name = "id_brand", nullable = false)
    private Brand brand;

    public Car(){}

    public Car(long id, String plates, String model, String color, Date createdAt, Brand brand) {
        this.id = id;
        this.plates = plates;
        this.model = model;
        this.color = color;
        this.createdAt = createdAt;
        this.brand = brand;
    }

    public Car(String plates, String model, String color, Date createdAt, Brand brand) {
        this.plates = plates;
        this.model = model;
        this.color = color;
        this.createdAt = createdAt;
        this.brand = brand;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getPlates() {
        return plates;
    }

    public void setPlates(String plates) {
        this.plates = plates;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Brand getBrand() {
        return brand;
    }

    public void setBrand(Brand brand) {
        this.brand = brand;
    }

    @PrePersist // Que haga este metodo antes de que se agregue un nuevo registro
    // @PreUpdate // Antes de una actualizacion
    // @PreRemove // Antes de que se elimine el registro
    public void setDate(){
        this.createdAt = new Date();
    }
}
