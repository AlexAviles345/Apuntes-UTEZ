public class App {
    public static void main(String[] args) throws Exception {
        SinglyLinkedList list = new SinglyLinkedList();

        // add
        list.insertar(10);
        list.insertar(50);
        list.insertar(30);
        list.insertar(20);
        list.insertar(70);

        // mostrar
        System.out.print("Agregando todo: ");
        list.mostrar();

        // Buscar
        System.out.println("El indice de 20 es: " + list.buscar(20));

        //Eliminar
        list.eliminar(30);
        System.out.print("Lista despues de eliminar 30: ");
        list.mostrar();

        // Insertar en x posicion
        list.insertarEn(2,70);
        System.out.print("Lista despues de agregar 70 en la posicion 2: ");
        list.mostrar();

    }
}
