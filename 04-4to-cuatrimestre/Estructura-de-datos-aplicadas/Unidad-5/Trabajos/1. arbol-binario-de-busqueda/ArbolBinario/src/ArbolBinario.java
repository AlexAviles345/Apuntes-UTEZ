public class ArbolBinario {
    Nodo raiz;

    ArbolBinario(){
        this.raiz = null;
    }

    public void insertar (int valor) {
        this.raiz = insertarRecursivo(raiz, valor);
    }

    private Nodo insertarRecursivo(Nodo nodo, int valor){
        if(nodo == null){
            return new Nodo(valor);
        }
        if(valor < nodo.valor){
            nodo.izquierda = insertarRecursivo(nodo.izquierda, valor);
        }
        else {
            nodo.derecha = insertarRecursivo(nodo.derecha, valor);
        }

        return nodo;
    }

    public void recorrerInorden(){
        recorrerInordenRecursivo(raiz);
    }

    private void recorrerInordenRecursivo(Nodo nodo){
        if(nodo != null){
            recorrerInordenRecursivo(nodo.izquierda);
            System.out.print(nodo.valor + " ");
            recorrerInordenRecursivo(nodo.derecha);
        }
    }
}
