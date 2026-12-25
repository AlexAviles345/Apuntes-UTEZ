package utez.edu.mx.paqueteria.modules.rol;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import utez.edu.mx.paqueteria.modules.user.User;

import java.util.List;

@Entity
@Table(name = "rol")
public class Rol {
    // --------------- ATRIBUTOS PROPIOS DE LA CLASE ---------------------
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private int id; // Long para tablas con registros grandes, int para registros pequeños predefinidos

    @Column(name = "name", nullable = false)
    private String name;

    // ------------------ ATRIBUTOS DE RELACION -------------------------
    @OneToMany(mappedBy = "rol")
    @JsonIgnore
    private List<User> users;


    // ---------------------------CONSTRUCTORES-----------------------

    // 1.- Constructor vacio
    public Rol() {}

    // 2.- Constructor solo con atributos
    public Rol(String name) {
        this.name = name;
    }

    // 3.- Constructor con atributos y llave primaria
    public Rol(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // 4.- Constructor con atributos normales y de relacion
    public Rol(String name, List<User> users) {
        this.name = name;
        this.users = users;
    }

    // 5.- Constructor con todo
    public Rol(int id, String name, List<User> users) {
        this.id = id;
        this.name = name;
        this.users = users;
    }


    // ------------------------ GETERS AND SETTERS ----------------

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }
}
