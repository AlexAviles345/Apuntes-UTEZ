package utez.edu.mx.paqueteria.modules.user;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import utez.edu.mx.paqueteria.modules.packet.Packet;
import utez.edu.mx.paqueteria.modules.rol.Rol;

import java.util.List;

@Entity
@Table(name = "user")
public class User {
    // --------------- ATRIBUTOS PROPIOS DE LA CLASE ---------------------
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "surname", nullable = false)
    private String surname;  // En programacion es apellido paterno

    @Column(name = "lastname")
    private String lastname; // En programacion es apellido materno

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "username", nullable = false)
    private String username;

    @Column(name = "password", nullable = false)
    private String password;

    // ------------------ ATRIBUTOS DE RELACION -------------------------
    @ManyToOne
    @JoinColumn(name = "id_rol", nullable = false) // JoinColum dice que esta clase se va a relacionar con otra clase
    private Rol rol;

    // Con el mappedBy se dice que esta clase va a heredar su id a otra clase
    @OneToMany(mappedBy = "user") // Una clase user se va a relacionar con muchas clases de paquetes, "user" es el nombre de la variable en la otra tabla
    @JsonIgnore
    private List<Packet> packets;

    // ---------------------------CONSTRUCTORES-----------------------

    // 1.- Constructor vacio
    public User() {}

    // 2.- Constructor solo con atributos
    public User(String name, String surname, String lastname, String email, String username, String password) {}

    // 3.- Constructor con llave primaria atributos
    public User(long id, String name, String surname, String lastname, String email, String username, String password) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.lastname = lastname;
        this.email = email;
        this.username = username;
        this.password = password;
    }

    // 4.- Constructor con atributos normales y de relacion
    public User(String name, String surname, String lastname, String email, String username, String password, Rol rol, List<Packet> packets) {
        this.name = name;
        this.surname = surname;
        this.lastname = lastname;
        this.email = email;
        this.username = username;
        this.password = password;
        this.rol = rol;
        this.packets = packets;
    }

    // 5.- Constructor con todo
    public User(long id, String name, String surname, String lastname, String email, String username, String password, Rol rol, List<Packet> packets) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.lastname = lastname;
        this.email = email;
        this.username = username;
        this.password = password;
        this.rol = rol;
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

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    public List<Packet> getPackets() {
        return packets;
    }

    public void setPackets(List<Packet> packets) {
        this.packets = packets;
    }
}
