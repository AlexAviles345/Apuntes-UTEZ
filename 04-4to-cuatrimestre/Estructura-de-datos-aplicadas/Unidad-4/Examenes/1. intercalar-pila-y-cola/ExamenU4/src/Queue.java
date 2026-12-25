public class Queue <T> {

    int head;
    int tail;
    int arrLength;
    int itemsNumber;
    T[] items;

    @SuppressWarnings("unchecked")
    Queue(int arrLength){
        this.head=0;
        this.tail=-1;
        this.arrLength=arrLength;
        this.itemsNumber = 0;
        this.items=(T[]) new Object[arrLength];
    }

    public void offer(T item){
        if (isFull()) {
            System.out.println("No se pueden agregar mas items");
            return;
        }
        tail=(tail+1)%arrLength;//Avanzar el índice de forma circular en `enqueue`
        items[tail]=item;
        itemsNumber++;
    }
    public T poll(){
        if(isEmpty()){
            System.out.println("No hay elementos en la queue");
            return null;
        }
        T item=items[head];
        head=(head+1)%arrLength;// Avanzar el índice de forma circular en `dequeue` avanza en uno, mientras no sea mas grande que la capacidad del arreglo
        itemsNumber--;
        return item;
    }

    public boolean isEmpty(){
        return (itemsNumber == 0);
    }

    public boolean isFull(){
        return (itemsNumber == arrLength);
    }
}

