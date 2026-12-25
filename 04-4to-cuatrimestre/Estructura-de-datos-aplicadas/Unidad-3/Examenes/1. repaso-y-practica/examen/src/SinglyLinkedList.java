public class SinglyLinkedList {
    Nodo cabeza;

    public SinglyLinkedList(){
        this.cabeza = null;
    }

    public void insertar(Integer dato){
        if( cabeza == null){
            cabeza = new Nodo(dato);
        }
        else{
            Nodo temp = cabeza;
            while(temp.siguiente != null){
                temp = temp.siguiente;
            }

            temp.siguiente = new Nodo(dato);
        }
    }

    public void mostrar(){
        if( cabeza == null){
            System.out.println("La lista esta vacia");
        }
        else{
            Nodo temp = cabeza;
            while(temp != null){
                System.out.print(temp.dato + "->");
                temp = temp.siguiente;
            }
            System.out.println("null");
        }
    }

    public int buscar(Integer dato){
        int contador = 0;
        if( cabeza == null){
            System.out.println("La lista esta vacia");
            return -1;
        }
        else{
            Nodo temp = cabeza;
            while(temp != null){
                if(temp.dato == dato){
                    System.out.println("posicion de " + dato + ": " + contador);
                    return contador;
                }
                contador++;
                temp = temp.siguiente;
            }
            return -1;
        }
    }

    public void eliminar(Integer dato){
        if( cabeza == null){
            System.out.println("La lista esta vacia");
        }
        else{
            Nodo temp = cabeza;
            Nodo anterior = null;
            while(temp != null){
                if(temp.dato == dato){
                    anterior.siguiente = temp.siguiente;
                    return;
                }
                anterior = temp;
                temp = temp.siguiente;
            }
        }
    }

    public void insertarEn(int index, int valor){
        Nodo nuevoNodo = new Nodo(valor);
        int contador = 0;
        if(index == 0){
            Nodo temp = cabeza;
            cabeza = nuevoNodo;
            cabeza.siguiente = temp;
        }
        else{
            Nodo temp = cabeza;
            Nodo anterior = null;
            while (temp != null && index != contador) {
                contador++;
                anterior = temp;
                temp = temp.siguiente;
            }

            nuevoNodo.siguiente = temp;
            anterior.siguiente = nuevoNodo;

        }
    }
}
