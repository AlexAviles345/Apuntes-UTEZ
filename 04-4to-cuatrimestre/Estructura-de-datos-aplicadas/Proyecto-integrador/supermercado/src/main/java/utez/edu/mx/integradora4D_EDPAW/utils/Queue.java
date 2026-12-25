package utez.edu.mx.integradora4D_EDPAW.utils;

public class Queue <T>{
    int head;
    int tail;
    int arrLogitud;
    public int itemsNumber;
    T[]items;


    public Queue(int arrLogitud){
        this.head=0;
        this.tail=-1;
        this.arrLogitud=arrLogitud;
        this.itemsNumber=0;
        this.items= (T[]) new Object[arrLogitud];
    }

    public void offer(T item){ //Añade un elemento al final
        if(isFull()){
            System.out.println("La queue esta llena, no es posible agrgar   mas elementos ");
            return;
        }
        tail=(tail+1)%arrLogitud;
        items[tail]=item;
        itemsNumber++;
    }

    public T poll(){ // Elimina y devuelve el primer elemento al frente de la cola
        if(isEmpty()){
            System.out.println("La queue esta vacia");
            return null;
        }
        T item=items[head];
        head=(head+1)%arrLogitud;
        itemsNumber--;
        return item;
    }


    public T peek(){ //devuelve el primer elemento de la cola sin eliminar
        if(isEmpty()){
            System.out.println("La queue esta vacia");
            return null;
        }
        return items[head];
    }


    public boolean isFull(){
        return (itemsNumber==arrLogitud);
    }

    public boolean isEmpty(){ //retorna true si la cola esta vacia
        return(itemsNumber==0);
    }
    public void rotar(int n){
        head=(head+n)%arrLogitud;
        tail=(tail+n)%arrLogitud;
    }

}
