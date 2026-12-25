public class Pila<T>{

    private int capacidad;
    private int tope;
    private T[] items;

    @SuppressWarnings("unchecked")
    Pila(int capacidad){
        this.tope=-1;
        this.capacidad = capacidad;
        this.items = (T[]) new Object[capacidad];
    }

    // Agrega un elemento en la parte superior de la pila
    public void push( T item ){
        // Verificar si la pila esta llena o no
        if(isFull()){
            System.out.println("La pila esta llena, no puedes agregar otro item");
            return;
        }
        // Agrega el item a nuestro arreglo, sumando +1 en la posicion del arreglo item 
        // (++tope) -> suma antes de usar la variable
        items[++tope] = item;
    }

    // Elimina el elemento de la parte superior de la pila
    public T pop(){
        // Verificar si la lista esta vacia
        if (isEmpty()) {
            System.out.println("La pila esta vacia");
            return null;
        }
        // Retorna el item en la posicion tope y le resta uno, para recorrer nuestro indice o indicador de posicion
        return items[tope--];
    }

    // Obtiene el elemento de la parte superior de la pila sin eliminarlo.
    public T peek(){
        if (isEmpty()) {
            System.out.println("La pila esta vacia");
            return null;
        }
        return items[tope];
    }

    public boolean isFull(){
        return (tope == capacidad - 1);
    }

    public boolean isEmpty(){
        return (tope == -1);
    }

}