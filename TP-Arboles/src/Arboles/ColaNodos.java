
package Arboles;

public class ColaNodos {

    private NodoCola primero;
    private NodoCola ultimo;

    public ColaNodos() {
        primero = null;
        ultimo = null;
    }

    public boolean esVacia() {
        return primero == null;
    }

    public void acolar(NodoArbol dato) {
        NodoCola nuevo = new NodoCola(dato);

        if (esVacia()) {
            primero = nuevo;
        } else {
            ultimo.siguiente = nuevo;
        }

        ultimo = nuevo;
    }

    public NodoArbol primero() {
        if (esVacia()) {
            throw new IllegalStateException("La cola esta vacia");
        }

        return primero.dato;
    }

    public void desacolar() {
        if (esVacia()) {
            throw new IllegalStateException("La cola esta vacia");
        }

        primero = primero.siguiente;

        if (primero == null) {
            ultimo = null;
        }
    }
}

