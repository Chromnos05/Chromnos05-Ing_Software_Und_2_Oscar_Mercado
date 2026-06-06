package com.taller.estructuras;

/**
 * Cola personalizada con principio FIFO (First In, First Out).
 * Implementacion manual con nodos enlazados.
 * El primer elemento en entrar es el primero en salir.
 */
public class Cola {

    /** Nodo frontal de la cola (el mas antiguo). */
    private Nodo frente;

    /** Nodo final de la cola (el mas reciente). */
    private Nodo fin;

    /** Cantidad de elementos en la cola. */
    private int cantidad;

    /**
     * Constructor que crea una cola vacia.
     */
    public Cola() {
        this.frente = null;
        this.fin = null;
        this.cantidad = 0;
    }

    /**
     * Agrega un dato al final de la cola.
     * Si la cola estaba vacia, el nuevo nodo es tanto frente como fin.
     *
     * @param dato el dato a encolar
     */
    public void encolar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        if (fin != null) {
            fin.setSiguiente(nuevo);
        }
        fin = nuevo;
        if (frente == null) {
            frente = fin;
        }
        cantidad++;
    }

    /**
     * Retira y retorna el dato del frente de la cola.
     * El siguiente nodo pasa a ser el nuevo frente.
     *
     * @return el dato del frente de la cola
     * @throws RuntimeException si la cola esta vacia
     */
    public Object desencolar() {
        if (frente == null) {
            throw new RuntimeException("La cola esta vacia");
        }
        Object dato = frente.getDato();
        frente = frente.getSiguiente();
        if (frente == null) {
            fin = null;
        }
        cantidad--;
        return dato;
    }

    /**
     * Retorna el dato del frente sin retirarlo.
     *
     * @return el dato del frente de la cola
     * @throws RuntimeException si la cola esta vacia
     */
    public Object peek() {
        if (frente == null) {
            throw new RuntimeException("La cola esta vacia");
        }
        return frente.getDato();
    }

    /**
     * Retorna la cantidad de elementos en la cola.
     *
     * @return el numero de elementos
     */
    public int tamanio() {
        return cantidad;
    }

    /**
     * Verifica si la cola esta vacia.
     *
     * @return true si no hay elementos, false en caso contrario
     */
    public boolean esVacia() {
        return frente == null;
    }

    /**
     * Verifica si un dato existe en la cola.
     *
     * @param dato el dato a buscar
     * @return true si el dato esta presente, false en caso contrario
     */
    public boolean contiene(Object dato) {
        Nodo aux = frente;
        while (aux != null) {
            if (aux.getDato() != null && aux.getDato().equals(dato)) {
                return true;
            }
            if (aux.getDato() == null && dato == null) {
                return true;
            }
            aux = aux.getSiguiente();
        }
        return false;
    }

    /**
     * Elimina todos los elementos de la cola.
     */
    public void limpiar() {
        frente = null;
        fin = null;
        cantidad = 0;
    }

    /**
     * Genera una representacion textual de la cola desde el frente
     * hasta el final, separando elementos con " -> ".
     *
     * @return cadena con los elementos en orden FIFO
     */
    public String mostrar() {
        StringBuilder sb = new StringBuilder();
        Nodo aux = frente;
        while (aux != null) {
            sb.append(aux.getDato().toString());
            if (aux.getSiguiente() != null) {
                sb.append(" -> ");
            }
            aux = aux.getSiguiente();
        }
        return sb.toString();
    }
}
