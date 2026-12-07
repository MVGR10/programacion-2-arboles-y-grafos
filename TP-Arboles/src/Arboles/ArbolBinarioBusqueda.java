package Arboles;

public class ArbolBinarioBusqueda {
    private NodoArbol raiz;

    public ArbolBinarioBusqueda() {
        this.raiz = null;
    }


    public boolean esVacio() {
        return raiz == null;
    }


    public void insertar(int x){
        raiz = insertaraux(raiz, x);
    }

    private NodoArbol insertaraux(NodoArbol nodo, int x){
        if (nodo == null){
            return new NodoArbol(x);}
        else if (nodo.dato < x){
            nodo.derecho = insertaraux(nodo.derecho, x);;}
        else if (nodo.dato > x){
            nodo.izquierdo =  insertaraux(nodo.izquierdo, x);}
        return nodo;
    }


    public boolean pertenece(int x){
        return perteneceaux(raiz, x);
    }

    private boolean perteneceaux(NodoArbol nodo, int x){
        if (nodo == null) {
            return false;}
        else if (nodo.dato == x) {
            return true;}
        else if (nodo.dato > x){
            return perteneceaux(nodo.izquierdo, x);}
        else
            return perteneceaux(nodo.derecho, x);
    }

    public int cantidadNodos(){
        return cantidadNodosaux(raiz);
    }

    public int cantidadNodosaux(NodoArbol nodo){
        if (nodo == null){
            return 0;}
        return (1 + cantidadNodosaux(nodo.derecho) + cantidadNodosaux(nodo.izquierdo));
    }


    public void inorder() {
        inorderaux(raiz);
        System.out.println();
    }

    private void inorderaux(NodoArbol nodo) {
        if (nodo != null) {
            inorderaux(nodo.izquierdo);
            System.out.print(nodo.dato + " ");
            inorderaux(nodo.derecho);
        }
    }


    public void preorder() {
        preorderaux(raiz);
        System.out.println();
    }

    private void preorderaux(NodoArbol nodo) {
        if (nodo != null) {
            System.out.print(nodo.dato + " ");
            preorderaux(nodo.izquierdo);
            preorderaux(nodo.derecho);
        }
    }


    public void postorder() {
        postorderaux(raiz);
        System.out.println();
    }

    private void postorderaux(NodoArbol nodo) {
        if (nodo != null) {
            postorderaux(nodo.izquierdo);
            postorderaux(nodo.derecho);
            System.out.print(nodo.dato + " ");
        }
    }


    public void recorridoPorNiveles() {

        if (raiz == null) {
            System.out.println();
            return;
        }

        ColaNodos cola = new ColaNodos();

        cola.acolar(raiz);

        while (!cola.esVacia()) {

            NodoArbol actual = cola.primero();
            cola.desacolar();

            System.out.print(actual.dato + " ");

            if (actual.izquierdo != null) {
                cola.acolar(actual.izquierdo);
            }

            if (actual.derecho != null) {
                cola.acolar(actual.derecho);
            }
        }
    
        System.out.println();
    }
}










