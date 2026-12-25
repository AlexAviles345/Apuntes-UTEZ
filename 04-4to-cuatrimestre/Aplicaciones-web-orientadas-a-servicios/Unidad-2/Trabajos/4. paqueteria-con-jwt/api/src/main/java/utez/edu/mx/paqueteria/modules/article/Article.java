package utez.edu.mx.paqueteria.modules.article;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import utez.edu.mx.paqueteria.modules.packet.Packet;

import java.util.List;

@Entity
@Table(name = "article")
public class Article {
    // --------------- ATRIBUTOS PROPIOS DE LA CLASE ---------------------
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description", columnDefinition = "TEXT") // Le dice que va a ser de tipo de dato texto en la bd
    private String description;

    @Column(name = "on_stock", nullable = false, columnDefinition = "BIGINT DEFAULT 0") // Por defecto long es bigint en la bd, pero se le asigna tambien que por default va a ser 0
    private long onStock;

    @Column(name = "registered_on", nullable = false)
    private String registeredOn;

    // ------------------ ATRIBUTOS DE RELACION -------------------------
    @ManyToMany(mappedBy = "articles")
    @JsonIgnore
    private List<Packet> packets;


    // ---------------------------CONSTRUCTORES-----------------------

    // 1.- Constructor vacio
    public Article() {}

    // 2.- Constructor solo con atributos
    public Article(String name, String description, long onStock, String registeredOn) {
        this.name = name;
        this.description = description;
        this.onStock = onStock;
        this.registeredOn = registeredOn;
    }

    // 3.- Constructor con llave primaria y atributos
    public Article(long id, String name, String description, long onStock, String registeredOn) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.onStock = onStock;
        this.registeredOn = registeredOn;
    }

    // 4.- Constructor con atributos normales y de relacion
    public Article(String name, String description, long onStock, String registeredOn, List<Packet> packets) {
        this.name = name;
        this.description = description;
        this.onStock = onStock;
        this.registeredOn = registeredOn;
        this.packets = packets;
    }

    // 5.- Constructor con todo
    public Article(long id, String name, String description, long onStock, String registeredOn, List<Packet> packets) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.onStock = onStock;
        this.registeredOn = registeredOn;
        this.packets = packets;
    }


    // ------------------------ GETTERS AND SETTERS ----------------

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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public long getOnStock() {
        return onStock;
    }

    public void setOnStock(long onStock) {
        this.onStock = onStock;
    }

    public String getRegisteredOn() {
        return registeredOn;
    }

    public void setRegisteredOn(String registeredOn) {
        this.registeredOn = registeredOn;
    }

    public List<Packet> getPackets() {
        return packets;
    }

    public void setPackets(List<Packet> packets) {
        this.packets = packets;
    }
}
