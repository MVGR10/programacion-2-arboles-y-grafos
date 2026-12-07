package TDAs;

public interface Diccionario {

    // post: devuelve un Diccionario vacio del mismo tipo que este
    Diccionario crear();

    // post: si la clave existe se actualiza su valor, si no se agrega el par
    void definir(Object clave, Object valor);

    // pre: existeClave(clave)
    Object obtener(Object clave);

    // pre: existeClave(clave)
    void eliminar(Object clave);

    boolean existeClave(Object clave);

    boolean esVacio();

    int cantidadClaves();

    // post: lista con todas las claves, sin ningun orden, sin repetidas
    Lista claves();
}
