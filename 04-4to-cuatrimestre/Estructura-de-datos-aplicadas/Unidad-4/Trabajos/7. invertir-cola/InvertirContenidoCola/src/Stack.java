public class Stack<T> {
    
    int tope; // Posicion ultimo item agregado a la pila
    int capacidad; // Capacidad de la pila
    T[] items; // Arreglo de los elementos de la pila

    @SuppressWarnings("unchecked")
    public Stack(int capacidad){
        this.capacidad = capacidad;
        this.tope = -1;
        this.items = (T[]) new Object[capacidad];
    }

    // Agrega elementos a la pila
    public void push(T item){
        if(isFull()){
            System.out.println("La pila esta llena, no puedes agregar mas elmentos");
            return;
        }
        items[++tope] = item;
    }

    // Devuelve el ultimo elemento de la pila y lo borra
    public T pop(){
        if(isEmpty()){
            System.out.println("La pila esta vacia, no hay nada que devolver");
            return null;
        }
        return items[tope--];
    }

    // Devuelve el primer elemento
    public T peek(){
        if(isEmpty()){
            System.out.println("La pila esta vacia, no hay nada que devolver");
            return null;
        }
        return items[tope];
    }

    // Verifica si la pila esta vacia
    public boolean isEmpty(){
        return (tope == -1);
    }

    // Verifica si la pila esta llena
    public boolean isFull(){
        return (tope == capacidad - 1);
    }
}
