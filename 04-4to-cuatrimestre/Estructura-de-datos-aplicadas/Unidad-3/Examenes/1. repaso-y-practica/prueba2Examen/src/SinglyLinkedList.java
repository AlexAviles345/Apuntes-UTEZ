public class SinglyLinkedList {
    Nodo cabeza;

    public SinglyLinkedList(){
        this.cabeza = null;
    }

    public void insertar(Integer dato){
        Nodo nuevoNodo = new Nodo(dato);
        if( cabeza == null ){
            cabeza = nuevoNodo;
            return;
        }
        else{
            Nodo temp = cabeza;
            while (temp.siguiente != null) {
                temp = temp.siguiente;
            }
            temp.siguiente = nuevoNodo;
            return;
        }
    }

    public void mostrar(){
        if( cabeza == null ){
            System.out.println("La lista esta vacia");
            return;
        }
        else{
            Nodo temp = cabeza;
            while (temp != null) {
                System.out.print(temp.dato + "->");
                temp = temp.siguiente;
            }
            System.out.println("null");
            return;
        }
    }

    public int buscar(Integer dato){
        int contador = 0;
        if( cabeza == null ){
            return -1;
        }
        else{
            Nodo temp = cabeza;
            while (temp != null) {
                if(temp.dato == dato){
                    return contador;
                }
                contador++;
                temp = temp.siguiente;
            }
            return -1;
        }
    }

    public void eliminar(Integer dato){
        if( cabeza == null ){
            System.out.println("La lista esta vacia");
        }
        else{
            Nodo temp = cabeza;
            Nodo anterior = null;
            while (temp != null) {
                if(temp.dato == dato){
                    anterior.siguiente = temp.siguiente;
                    return;
                }
                anterior = temp;
                temp = temp.siguiente;
            }
        }
    }

    public void insertarEn(int index, Integer dato){
        Nodo nuevoNodo = new Nodo(dato);
        int contador = 0;
        if(index == 0){
            Nodo temp = cabeza;
            cabeza = nuevoNodo;
            nuevoNodo.siguiente = temp;
        } else{
            Nodo temp = cabeza;
            Nodo anterior = null;
            while (temp != null) {
                if(contador == index){
                    nuevoNodo.siguiente = temp;
                    anterior.siguiente = nuevoNodo;
                    return;
                }
                contador++;
                anterior = temp;
                temp = temp.siguiente;
            }
        }
    }
}
