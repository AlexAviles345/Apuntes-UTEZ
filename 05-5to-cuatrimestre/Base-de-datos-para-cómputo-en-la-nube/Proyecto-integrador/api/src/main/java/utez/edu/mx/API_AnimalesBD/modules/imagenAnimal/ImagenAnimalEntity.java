package utez.edu.mx.API_AnimalesBD.modules.imagenAnimal;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "imagenes")
public class ImagenAnimalEntity {

    // ATRIBUTOS
    @Id
    private String id;
    private String nombre;
    private String tipo;
    private byte[] datos;

    // CONSTRUCTORES
    public ImagenAnimalEntity() {
    }

    public ImagenAnimalEntity(String id, String nombre, String tipo, byte[] datos) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.datos = datos;
    }


    // GETTERS Y SETTERS
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public byte[] getDatos() {
        return datos;
    }

    public void setDatos(byte[] datos) {
        this.datos = datos;
    }
}
