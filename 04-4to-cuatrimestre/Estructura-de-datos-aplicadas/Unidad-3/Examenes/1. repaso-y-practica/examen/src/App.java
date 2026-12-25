public class App {
    public static void main(String[] args) throws Exception {
        SinglyLinkedList lista = new SinglyLinkedList();

        lista.insertar(60);
        lista.insertar(20);
        lista.insertar(90);
        lista.insertar(100);
        lista.insertar(40);
        System.out.print("Mostrando todo: ");
        lista.mostrar();

        System.out.println(" indice de 90: " + lista.buscar(90));

        System.out.print("Eliminar el 20: ");
        lista.eliminar(20);
        lista.mostrar();
        
        lista.insertarEn(2, 35);
        System.out.print("Insertar 35 en la posicion 2 :");
        lista.mostrar();
    }

}
