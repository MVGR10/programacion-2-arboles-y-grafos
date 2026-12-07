package TDAs;

public class ColaEstaticaVB implements ColaTDA {
    private int[] datos;
    private int inicio, fin, cantidad, capacidad;

    public ColaEstaticaVB(int capacidad) {
        this.capacidad = capacidad;
        this.datos = new int[capacidad];
        this.inicio = 0;
        this.fin = 0;
        this.cantidad = 0;
    }

    public void encolar(int x) {
        if (cantidad == capacidad) throw new RuntimeException("Cola llena");
        datos[fin] = x;
        fin = (fin + 1) % capacidad;
        cantidad++;
    }

    public int desencolar() {
        if (cantidad == 0) throw new RuntimeException("Cola vacia");
        int valor = datos[inicio];
        inicio = (inicio + 1) % capacidad;  // <-- clave: circular
        cantidad--;
        return valor;
    }
    public int primero(){
       if (cantidad==0) {throw new RuntimeException("Cola vacia");}
       return datos[inicio];
    }

    @Override
    public boolean esVacia() {
        return cantidad==0;
    }
}
