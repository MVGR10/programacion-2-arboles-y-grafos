package TDAs;

public class ListaDinamica implements Lista {

    private NodoLista primero;
    private NodoLista ultimo;
    private int cantidad;

    public ListaDinamica() {
        primero = null;
        ultimo = null;
        cantidad = 0;
    }

    public void agregarAlFinal(Object dato) {
        NodoLista nuevo = new NodoLista();
        nuevo.dato = dato;
        nuevo.siguiente = null;

        if (primero == null) {
            // la lista estaba vacia
            primero = nuevo;
        } else {
            ultimo.siguiente = nuevo;
        }
        ultimo = nuevo;
        cantidad++;
    }

    public Object primero() {
        if (primero == null) {
            throw new IllegalStateException("La lista esta vacia");
        }
        return primero.dato;
    }

    public void eliminarPrimero() {
        if (primero == null) {
            throw new IllegalStateException("La lista esta vacia");
        }
        primero = primero.siguiente;
        if (primero == null) {
            // era el unico elemento
            ultimo = null;
        }
        cantidad--;
    }

    public boolean esVacia() {
        return primero == null;
    }

    public int longitud() {
        return cantidad;
    }

    // solo para poder imprimir la lista en las pruebas
    public String toString() {
        String texto = "[";
        NodoLista actual = primero;
        while (actual != null) {
            texto = texto + actual.dato;
            if (actual.siguiente != null) {
                texto = texto + ", ";
            }
            actual = actual.siguiente;
        }
        return texto + "]";
    }
}
