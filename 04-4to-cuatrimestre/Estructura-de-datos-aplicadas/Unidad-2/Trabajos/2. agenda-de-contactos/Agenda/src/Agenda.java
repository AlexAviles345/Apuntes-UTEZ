public class Agenda {
    private Contacto[] contactos;
    private int contador;

    public Agenda( int capacidad ){
        this.contactos = new Contacto[capacidad];
        this.contador = 0;
    }

    public Contacto[] getContactos() {
        return contactos;
    }

    public void setContactos(Contacto[] contactos) {
        this.contactos = contactos;
    }

    public int getContador() {
        return contador;
    }

    public void setContador(int contador) {
        this.contador = contador;
    }



    public void agregarContacto( String nombre, long telefono){
        /* Se crea el nuevo contacto y se incrementa el contador para saber donde agregar uno nuevo despues */
        contactos[contador] = new Contacto(nombre, telefono);
        contador++;

        System.out.println("\nHas agregado a " + nombre + " a tus contactos");
        System.out.println("Capacidad de contactos restante: " + (contactos.length - contador) + "\n");
    }

    public void eliminarContacto( String nombre ){
        int posicion = -1;
        /* Este for sirve para encontrar al contacto */
        for (int i = 0; i < contador; i++) {
            if( nombre.equalsIgnoreCase(contactos[i].getNombre()) ){
                posicion = i;
                break;
            }
        }

        /* Este for sirve para eliminar el contacto y recorrer a la izquierda los demas */
        if( posicion != -1 ){
            for (int i = posicion; i < contactos.length; i++) {
                if( i == contactos.length-1){
                    /* Si se llega a la ultima posicion del arreglo, el contacto se convierte en null */
                    contactos[i] = null;
                    contador--;
                }
                else if(contactos[i+1] != null){
                    /* Si el siguiente no es null, se recorren los contactos y se convierte en null el siguiente */
                    contactos[i] = contactos[i+1];
                    contactos[i+1] = null;
                }
                else{
                    /* Si se llega a una posicion que ya tenga un contacto como null */
                    contador--;
                    break;
                }
            }
            
            System.out.println("\nContacto eliminado correctamente\n");
        }
        else{
            System.out.println("\nContacto no encontrado\n");
        }

    }

    public void buscarContacto( String nombre ){
        boolean encontrado = false;
        /* Este for sirve para encontrar al contacto */
        for (int i = 0; i < contador; i++) {
            if( nombre.equalsIgnoreCase(contactos[i].getNombre()) ){
                System.out.println("\n------------------");
                System.out.println("Nombre: " + contactos[i].getNombre());
                System.out.println("Telefono: " + contactos[i].getNumeroTelefono());
                System.out.println("------------------\n");
                encontrado = true;
                break;
            }
        }

        if(encontrado == false){
            System.out.println("\nContacto no encontrado\n");
        }
        
    }

    public void listarContactos(){

        System.out.println("\n------------------");
        System.out.println("   CONTACTOS");
        System.out.println("------------------");
        /* Se verifica que haya contactos agregados para mostrar la lista */
        if( contador > 0 ){
            for (int i = 0; i < contador; i++) {
                System.out.println("Nombre: " + contactos[i].getNombre());
                System.out.println("Telefono: " + contactos[i].getNumeroTelefono());
                System.out.println("------------------");
            }
        }
        else{
            System.out.println("Aun no has agregado ningun contacto");
            System.out.println("------------------\n");
        }
    }
    
}
