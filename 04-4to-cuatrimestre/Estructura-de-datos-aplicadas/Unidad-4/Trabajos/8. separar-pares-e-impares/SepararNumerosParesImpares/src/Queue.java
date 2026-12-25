public class Queue<T>{
    int head; // Cabeza
    int tail; // Cola
    int arrlength; //Capacidad
    int numberItems; // Items metidos hasta el momento
    T[] items; // Arreglo donde se guardaran los elementos de la cola

    @SuppressWarnings("unchecked")
    public Queue(int capacidad){
        this.head = 0;
        this.tail = -1;
        this.arrlength = capacidad;
        this.numberItems = 0;
        this.items = (T[]) new Object[capacidad];
    }

    // Agregar items (enqueue)
    public void offer(T item){
        if (isFull()) {
            System.out.println("La queue esta llena, no se pueden agregar mas elementos");
            return;
        }
        tail = (tail + 1) % arrlength;
        items[tail] = item;
        numberItems++;
    }

    // Devuelve y elimina el elemento en la cabeza (dequeue)
    public T poll(){
        if (isEmpty()) {
            System.out.println("La queue esta vacia, no hay nada que devolver");
            return null;
        }
        T item = items[head];
        head = (head + 1) % arrlength;
        numberItems--;
        return item;
    }

    // Devuelve solo el elemento de la cabeza
    public T peek(){
        if (isEmpty()) {
            System.out.println("La queue esta vacia, no hay nada que devolver");
            return null;
        }
        return items[head];
    }

    // Verifica si la cola esta vacia
    public boolean isEmpty(){
        return (numberItems == 0);
    }

    // Verifica si la cola esta llena
    public boolean isFull(){
        return (numberItems == arrlength);
    }
}