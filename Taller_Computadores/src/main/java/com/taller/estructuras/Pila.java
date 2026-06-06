package com.taller.estructuras;

/**
 * Pila personalizada con principio LIFO (Last In, First Out).
 * Implementacion manual con nodos enlazados.
 * El ultimo elemento en entrar es el primero en salir.
 */
public class Pila {

    /** Nodo en la cima de la pila. */
    private Nodo cima;

    /** Cantidad de elementos en la pila. */
    private int cantidad;

    /**
     * Constructor que crea una pila vacia.
     */
    public Pila() {
        this.cima = null;
        this.cantidad = 0;
    }

    /**
     * Agrega un dato en la cima de la pila.
     * El nuevo nodo apunta al que era la cima anterior.
     *
     * @param dato el dato a apilar
     */
    public void apilar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.setSiguiente(cima);
        cima = nuevo;
        cantidad++;
    }

    /**
     * Retira y retorna el dato de la cima de la pila.
     * El siguiente nodo pasa a ser la nueva cima.
     *
     * @return el dato de la cima
     * @throws RuntimeException si la pila esta vacia
     */
    public Object desapilar() {
        if (cima == null) {
            throw new RuntimeException("La pila esta vacia");
        }
        Object dato = cima.getDato();
        cima = cima.getSiguiente();
        cantidad--;
        return dato;
    }

    /**
     * Retorna el dato de la cima sin retirarlo.
     *
     * @return el dato de la cima
     * @throws RuntimeException si la pila esta vacia
     */
    public Object peek() {
        if (cima == null) {
            throw new RuntimeException("La pila esta vacia");
        }
        return cima.getDato();
    }

    /**
     * Retorna la cantidad de elementos en la pila.
     *
     * @return el numero de elementos
     */
    public int tamanio() {
        return cantidad;
    }

    /**
     * Verifica si la pila esta vacia.
     *
     * @return true si no hay elementos, false en caso contrario
     */
    public boolean esVacia() {
        return cima == null;
    }

    /**
     * Verifica si un dato existe en la pila.
     *
     * @param dato el dato a buscar
     * @return true si el dato esta presente, false en caso contrario
     */
    public boolean contiene(Object dato) {
        Nodo aux = cima;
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
     * Elimina todos los elementos de la pila.
     */
    public void limpiar() {
        cima = null;
        cantidad = 0;
    }

    /**
     * Genera una representacion textual de la pila desde la cima
     * hasta la base, separando elementos con " -> ".
     *
     * @return cadena con los elementos en orden LIFO
     */
    public String mostrar() {
        StringBuilder sb = new StringBuilder();
        Nodo aux = cima;
        while (aux != null) {
            sb.append(aux.getDato().toString());
            if (aux.getSiguiente() != null) {
                sb.append(" -> ");
            }
            aux = aux.getSiguiente();
        }
        return sb.toString();
    }

    /**
     * Busca un dato en la pila y retorna su posicion desde la cima.
     * La cima tiene posicion 0, el siguiente tiene posicion 1, etc.
     *
     * @param dato el dato a buscar
     * @return la posicion desde la cima (0-indexado), o -1 si no se encuentra
     */
    public int buscar(Object dato) {
        Nodo aux = cima;
        int pos = 0;
        while (aux != null) {
            if (aux.getDato() != null && aux.getDato().equals(dato)) {
                return pos;
            }
            if (aux.getDato() == null && dato == null) {
                return pos;
            }
            aux = aux.getSiguiente();
            pos++;
        }
        return -1;
    }
}
