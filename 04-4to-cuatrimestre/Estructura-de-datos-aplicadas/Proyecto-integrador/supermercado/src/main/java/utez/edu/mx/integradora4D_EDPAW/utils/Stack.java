package utez.edu.mx.integradora4D_EDPAW.utils;

public class Stack<T> {
    public int capacidad;
    private int tope;
    private T[] items;

    public Stack(int capacidad){
        this.tope=-1;
        this.capacidad = capacidad;
        this.items=(T[])new Object[capacidad];
    }

    public void push(T item) { //agregar elemento
        if(isFull()){
            System.out.println("La pila esta llena, no puedes añadir mas");
            return;
        }
        items[++tope]=item;
    }

    public T pop() { //eliminar elemento
        if(isEmpty()){
            System.out.println("La pila esta vacia");
            return null;
        }
        return items[tope--];
    }

    public T peek(){// obtiene elemento sin eliminar
        if(isEmpty()){
            System.out.println("La pila esta vacia");
            return null;
        }
        return items[tope];
    }



    public boolean isEmpty() { //true si esta vacia
        return (tope == -1);
    }

    public boolean isFull(){ //true si esta llana
        return (tope==capacidad-1);
    }
}
