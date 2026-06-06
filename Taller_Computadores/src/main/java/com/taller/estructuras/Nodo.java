package com.taller.estructuras;

/**
 * Nodo generico para estructuras de datos enlazadas.
 * Cada nodo almacena un dato de tipo Object y una referencia
 * al siguiente nodo en la secuencia.
 */
public class Nodo {

    /** Dato almacenado en el nodo. */
    private Object dato;

    /** Referencia al siguiente nodo en la estructura. */
    private Nodo siguiente;

    /**
     * Constructor que inicializa el nodo con un dato.
     * La referencia al siguiente se establece en null.
     *
     * @param dato el dato a almacenar en el nodo
     */
    public Nodo(Object dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    /**
     * Retorna el dato almacenado en el nodo.
     *
     * @return el dato del nodo
     */
    public Object getDato() {
        return dato;
    }

    /**
     * Establece el dato del nodo.
     *
     * @param dato el nuevo dato
     */
    public void setDato(Object dato) {
        this.dato = dato;
    }

    /**
     * Retorna la referencia al siguiente nodo.
     *
     * @return el nodo siguiente, o null si es el ultimo
     */
    public Nodo getSiguiente() {
        return siguiente;
    }

    /**
     * Establece la referencia al siguiente nodo.
     *
     * @param siguiente el nodo a enlazar como siguiente
     */
    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }
}
