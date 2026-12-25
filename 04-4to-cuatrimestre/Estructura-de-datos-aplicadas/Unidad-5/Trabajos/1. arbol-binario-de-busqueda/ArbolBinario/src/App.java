public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        ArbolBinario arbol = new ArbolBinario();
        arbol.insertar(50);
        arbol.insertar(30);
        arbol.insertar(70);
        arbol.insertar(20);
        arbol.insertar(40);
        arbol.insertar(60);
        arbol.insertar(80);

        arbol.recorrerInorden();
    }
}
