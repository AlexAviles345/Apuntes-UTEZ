public class Stack <T> {

    int index;
    int capacidad;
    T[] items;

    @SuppressWarnings("unchecked")
    Stack(int capacidad){
        this.index=-1;
        this.capacidad=capacidad;
        this.items=(T[]) new Object[capacidad];

    }
    public void push(T item){
        if(isFull()){
            System.out.println("El stack ya esta lleno");
            return;
        }
        items[++index]=item;
    }
    public T pop(){
        if(isEmpty()){
            System.out.println("El Stack esta vacio");
            return null;
        }
       
        return items[index--];
    }

    public boolean isEmpty(){
        return (index == -1 );
    }

    public boolean isFull(){
        return (index == capacidad - 1);
    }
}
