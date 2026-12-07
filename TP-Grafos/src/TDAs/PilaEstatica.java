package TDAs;

public class PilaEstatica implements PilaTDA {
    private final int[] datos;
    private int tope; // indice de la ultima posicion ocupada; -1 si esta vacia

    public PilaEstatica(int capacidad) {
        this.datos = new int[capacidad];
        this.tope = -1;
    }

    public void apilar(int x) {
        if (esLlena()) {
            throw new IllegalStateException("La pila esta llena");
        }
        tope++;
        datos[tope] = x; // O(1)
    }

    public int desapilar() {
        if (esVacia()) {
            throw new IllegalStateException("La pila esta vacia");
        }
        int elemento = datos[tope];        tope--;
        return elemento; // O(1)
    }

    @Override
    @SuppressWarnings("unchecked")
    public int tope() {
        if (esVacia()) {
            throw new IllegalStateException("La pila esta vacia");
        }
        return datos[tope]; // O(1)
    }

    @Override
    public boolean esVacia() {
        return tope == -1;
    }

    @Override
    public boolean esLlena() {
        return tope == datos.length - 1;
    }
}

