package TDAs;

public class DiccionarioDinamico implements Diccionario {

    private NodoDiccionario cabeza;   // primer nodo de la cadena
    private int cantidad;             // cantidad de claves

    // crear()
    public DiccionarioDinamico() {
        cabeza = null;
        cantidad = 0;
    }

    public Diccionario crear() {
        return new DiccionarioDinamico();
    }

    // Recorre la cadena buscando la clave. Devuelve el nodo o null si no esta.
    private NodoDiccionario buscarNodo(Object clave) {
        NodoDiccionario actual = cabeza;
        while (actual != null) {
            if (actual.clave.equals(clave)) {
                return actual;
            }
            actual = actual.siguiente;
        }
        return null;
    }

    public void definir(Object clave, Object valor) {
        NodoDiccionario nodo = buscarNodo(clave);
        if (nodo != null) {
            // la clave ya estaba: solo actualizamos el valor
            nodo.valor = valor;
        } else {
            // clave nueva: nuevo nodo al principio de la cadena
            NodoDiccionario nuevo = new NodoDiccionario();
            nuevo.clave = clave;
            nuevo.valor = valor;
            nuevo.siguiente = cabeza;
            cabeza = nuevo;
            cantidad++;
        }
    }

    public Object obtener(Object clave) {
        NodoDiccionario nodo = buscarNodo(clave);
        if (nodo == null) {
            throw new IllegalArgumentException("La clave no existe");
        }
        return nodo.valor;
    }

    public void eliminar(Object clave) {
        NodoDiccionario anterior = null;
        NodoDiccionario actual = cabeza;

        while (actual != null && !actual.clave.equals(clave)) {
            anterior = actual;
            actual = actual.siguiente;
        }

        if (actual == null) {
            throw new IllegalArgumentException("La clave no existe");
        }

        if (anterior == null) {
            // el nodo a borrar es la cabeza
            cabeza = actual.siguiente;
        } else {
            anterior.siguiente = actual.siguiente;
        }
        cantidad--;
    }

    public boolean existeClave(Object clave) {
        return buscarNodo(clave) != null;
    }

    public boolean esVacio() {
        return cabeza == null;
    }

    public int cantidadClaves() {
        return cantidad;
    }

    public Lista claves() {
        Lista lista = new ListaDinamica();
        NodoDiccionario actual = cabeza;
        while (actual != null) {
            lista.agregarAlFinal(actual.clave);
            actual = actual.siguiente;
        }
        return lista;
    }
}
