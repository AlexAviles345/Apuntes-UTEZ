package utez.edu.mx.API_AnimalesBD.modules.animal;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import utez.edu.mx.API_AnimalesBD.modules.especie.EspecieEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import utez.edu.mx.API_AnimalesBD.modules.imagenAnimal.ImagenAnimalEntity;

import java.time.LocalDate;

@Document(collection = "animales")
public class AnimalEntity {

    @Id
    private String id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;  // El nombre propio del animal en el zoologico, ejemplo: Po

    @NotNull(message = "El sexo es obligatorio")
    private Character sexo;  // M de masculino, F de femenino

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    private LocalDate fechaNacimiento;

    @NotNull(message = "El peso es obligatorio")
    private Double peso; // En kilogramos

    @NotNull(message = "La altura es obligatoria")
    private Double altura; // En metros

    private String descripcion;

    @JsonIgnore
    private ImagenAnimalEntity imagen;  // link o ruta de la imagen

    private Boolean estado;  // true -> disponible, false -> no disponible

    private EspecieEntity especie;


    // Constructores
    public AnimalEntity() {}

    public AnimalEntity(String id, String nombre, Character sexo, LocalDate fechaNacimiento, Double peso, Double altura, String descripcion, ImagenAnimalEntity imagen, Boolean estado, EspecieEntity especie) {
        this.id = id;
        this.nombre = nombre;
        this.sexo = sexo;
        this.fechaNacimiento = fechaNacimiento;
        this.peso = peso;
        this.altura = altura;
        this.descripcion = descripcion;
        this.imagen = imagen;
        this.estado = estado;
        this.especie = especie;
    }

    // Getters y Setters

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

    public Character getSexo() {
        return sexo;
    }

    public void setSexo(Character sexo) {
        this.sexo = sexo;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public Double getAltura() {
        return altura;
    }

    public void setAltura(Double altura) {
        this.altura = altura;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public ImagenAnimalEntity getImagen() {
        return imagen;
    }

    public void setImagen(ImagenAnimalEntity imagen) {
        this.imagen = imagen;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public EspecieEntity getEspecie() {
        return especie;
    }

    public void setEspecie(EspecieEntity especie) {
        this.especie = especie;
    }
}