class Queue<T>{
    int head; // Indicador de cabeza
    int tail; // Indicador de cola
    int arrLength; //capacidad
    int itemsNumber; //numero de items en la queue
    T[] items; //arreglos de items

    @SuppressWarnings("unchecked")
    Queue(int arrLength){
        this.head = 0;
        this.tail = -1;
        this.arrLength = arrLength;
        this.itemsNumber = 0;
        this.items =  (T[]) new Object[arrLength];
    }

    // Añade un elemento al final de la cola
    public void offer(T item){
        if(isFull()){
            System.out.println("La queue esta llena, no es posible agregar mas elementos");
            return;
        }
        tail = (tail + 1)%arrLength; // Avanzar de forma circular el indice(enqueue)
        items[tail] = item;
        itemsNumber++;
    }

    // Elimina y devuelve el elemento al frente de la cola
    public T poll(){
        if (isEmpty()) {
            System.out.println("La queue esta vacia");
            return null;
        }
        T item = items[head]; //Obtenemos el item en la cabeza
        head=(head+1)%arrLength; // Avanzar de forma circular el indice (dequeue)
        itemsNumber--;
        return item;
    }

    // Devuelve el elemento en frente de la cola sin eliminarlo
    public T peak(){
        if (isEmpty()) {
            System.out.println("La queue esta vacia");
            return null;
        }
        return items[head];
    }

    public boolean isFull(){
        return (itemsNumber == arrLength);
    }

    public boolean isEmpty(){
        return (itemsNumber == 0);
    }

    @SuppressWarnings("unchecked")
    public void rotar(int n){
        head=(head+n)%arrLength;
        tail = (tail + 1)%arrLength;
    }
}
