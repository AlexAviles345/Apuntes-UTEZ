package utez.edu.mx.API_AnimalesBD.modules.animal.DTO;

// DTO para mandar información minima al momento de consultar registros por paginacion
public class AnimalDatosMinimosDTO {

    // Atributos
    private String id;
    private String nombre;
    private String nombreEmpecie;
    private String nombreCientificoEspecie;
    private String idImagen;


    // CONSTRUCTORES
    public AnimalDatosMinimosDTO() {
    }

    public AnimalDatosMinimosDTO(String id, String nombre, String nombreEmpecie, String nombreCientificoEspecie, String idImagen) {
        this.id = id;
        this.nombre = nombre;
        this.nombreEmpecie = nombreEmpecie;
        this.nombreCientificoEspecie = nombreCientificoEspecie;
        this.idImagen = idImagen;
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

    public String getNombreEmpecie() {
        return nombreEmpecie;
    }

    public void setNombreEmpecie(String nombreEmpecie) {
        this.nombreEmpecie = nombreEmpecie;
    }

    public String getNombreCientificoEspecie() {
        return nombreCientificoEspecie;
    }

    public void setNombreCientificoEspecie(String nombreCientificoEspecie) {
        this.nombreCientificoEspecie = nombreCientificoEspecie;
    }

    public String getIdImagen() {
        return idImagen;
    }

    public void setIdImagen(String idImagen) {
        this.idImagen = idImagen;
    }
}
