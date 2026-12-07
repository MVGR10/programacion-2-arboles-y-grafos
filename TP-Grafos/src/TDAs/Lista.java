package TDAs;

public interface Lista {

    // agrega el dato al final de la lista
    void agregarAlFinal(Object dato);

    // pre: !esVacia()
    Object primero();

    // pre: !esVacia()
    void eliminarPrimero();

    boolean esVacia();

    int longitud();
}
