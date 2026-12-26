package utez.edu.mx.API_AnimalesBD.modules.especie;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "especies")
public class EspecieEntity {
    
    @Id
    private String id;

    @NotBlank(message = "El nombre comun es obligatorio")
    private String nombreComun;  // Ejemplo: Oso panda

    @NotBlank(message = "El nombre cientifico es obligatorio")
    private String nombreCientifico;  // Ejemplo: Ailuropoda melanoleuca

    @NotBlank(message = "El genero obligatorio")
    private String genero; // Ejemplo: Ailuropoda

    @NotBlank(message = "La familia es obligatoria")
    private String familia; // Ejemplo: Ursidae

    @NotBlank(message = "El orden es obligatorio")
    private String orden;  // Ejemplo: Carnivora

    @NotNull(message = "La esperanza de vida es obligatoria")
    private Integer esperanzaVida;  // Expresada en numero de años

    // private List<Animal> animales;


    // Constructores
    public EspecieEntity() {}

    public EspecieEntity(String id, String nombreComun, String nombreCientifico, String genero, String familia, String orden, Integer esperanzaVida) {
        this.id = id;
        this.nombreComun = nombreComun;
        this.nombreCientifico = nombreCientifico;
        this.genero = genero;
        this.familia = familia;
        this.orden = orden;
        this.esperanzaVida = esperanzaVida;
    }

    // Getters y Setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombreComun() {
        return nombreComun;
    }

    public void setNombreComun(String nombreComun) {
        this.nombreComun = nombreComun;
    }

    public String getNombreCientifico() {
        return nombreCientifico;
    }

    public void setNombreCientifico(String nombreCientifico) {
        this.nombreCientifico = nombreCientifico;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getFamilia() {
        return familia;
    }

    public void setFamilia(String familia) {
        this.familia = familia;
    }

    public String getOrden() {
        return orden;
    }

    public void setOrden(String orden) {
        this.orden = orden;
    }

    public Integer getEsperanzaVida() {
        return esperanzaVida;
    }

    public void setEsperanzaVida(Integer esperanzaVida) {
        this.esperanzaVida = esperanzaVida;
    }

}