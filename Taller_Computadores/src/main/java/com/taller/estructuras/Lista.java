package com.taller.estructuras;

/**
 * Lista enlazada simple personalizada.
 * Implementacion manual con nodos enlazados que permite
 * almacenar, buscar y eliminar elementos de forma dinamica.
 * No utiliza ninguna coleccion del SDK de Java.
 */
public class Lista {

    /** Primer nodo de la lista. */
    private Nodo cabeza;

    /** Cantidad de elementos almacenados. */
    private int cantidad;

    /**
     * Constructor que crea una lista vacia.
     */
    public Lista() {
        this.cabeza = null;
        this.cantidad = 0;
    }

    /**
     * Agrega un dato al final de la lista.
     * Recorre toda la lista hasta encontrar el ultimo nodo
     * y enlaza el nuevo nodo a continuacion.
     *
     * @param dato el dato a agregar
     */
    public void agregar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo aux = cabeza;
            while (aux.getSiguiente() != null) {
                aux = aux.getSiguiente();
            }
            aux.setSiguiente(nuevo);
        }
        cantidad++;
    }

    /**
     * Agrega un dato al inicio de la lista.
     * El nuevo nodo pasa a ser la cabeza y apunta al antiguo primer nodo.
     *
     * @param dato el dato a agregar al inicio
     */
    public void agregarAlInicio(Object dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.setSiguiente(cabeza);
        cabeza = nuevo;
        cantidad++;
    }

    /**
     * Agrega un dato en una posicion especifica de la lista.
     * Las posiciones validas van de 0 hasta cantidad (incluyendo el final).
     *
     * @param indice la posicion donde insertar
     * @param dato   el dato a agregar
     * @throws IndexOutOfBoundsException si el indice esta fuera del rango [0, cantidad]
     */
    public void agregarEnPosicion(int indice, Object dato) {
        if (indice < 0 || indice > cantidad) {
            throw new IndexOutOfBoundsException("Indice fuera de rango: " + indice);
        }
        if (indice == 0) {
            agregarAlInicio(dato);
            return;
        }
        Nodo nuevo = new Nodo(dato);
        Nodo aux = cabeza;
        for (int i = 0; i < indice - 1; i++) {
            aux = aux.getSiguiente();
        }
        nuevo.setSiguiente(aux.getSiguiente());
        aux.setSiguiente(nuevo);
        cantidad++;
    }

    /**
     * Elimina el primer elemento de la lista.
     * La cabeza se desplaza al siguiente nodo.
     *
     * @throws RuntimeException si la lista esta vacia
     */
    public void eliminarPrimero() {
        if (cabeza == null) {
            throw new RuntimeException("La lista esta vacia");
        }
        cabeza = cabeza.getSiguiente();
        cantidad--;
    }

    /**
     * Elimina el ultimo elemento de la lista.
     * Recorre hasta el penultimo nodo y establece su siguiente en null.
     *
     * @throws RuntimeException si la lista esta vacia
     */
    public void eliminarUltimo() {
        if (cabeza == null) {
            throw new RuntimeException("La lista esta vacia");
        }
        if (cabeza.getSiguiente() == null) {
            cabeza = null;
        } else {
            Nodo aux = cabeza;
            while (aux.getSiguiente().getSiguiente() != null) {
                aux = aux.getSiguiente();
            }
            aux.setSiguiente(null);
        }
        cantidad--;
    }

    /**
     * Elimina el elemento en la posicion especificada.
     * Reconecta el nodo anterior con el siguiente al eliminado.
     *
     * @param indice la posicion del elemento a eliminar
     * @throws IndexOutOfBoundsException si el indice esta fuera del rango [0, cantidad-1]
     */
    public void eliminarEnPosicion(int indice) {
        if (indice < 0 || indice >= cantidad) {
            throw new IndexOutOfBoundsException("Indice fuera de rango: " + indice);
        }
        if (indice == 0) {
            eliminarPrimero();
            return;
        }
        Nodo aux = cabeza;
        for (int i = 0; i < indice - 1; i++) {
            aux = aux.getSiguiente();
        }
        aux.setSiguiente(aux.getSiguiente().getSiguiente());
        cantidad--;
    }

    /**
     * Busca un elemento por su posicion indices y retorna su dato.
     *
     * @param indice la posicion del elemento (0-indexado)
     * @return el dato almacenado en esa posicion
     * @throws IndexOutOfBoundsException si el indice esta fuera del rango [0, cantidad-1]
     */
    public Object buscarDato(int indice) {
        if (indice < 0 || indice >= cantidad) {
            throw new IndexOutOfBoundsException("Indice fuera de rango: " + indice);
        }
        Nodo aux = cabeza;
        for (int i = 0; i < indice; i++) {
            aux = aux.getSiguiente();
        }
        return aux.getDato();
    }

    /**
     * Busca la posicion de un dato en la lista.
     * Usa el metodo equals() del objeto para la comparacion.
     *
     * @param dato el dato a buscar
     * @return la posicion del dato (0-indexado), o -1 si no se encuentra
     */
    public int buscarDato(Object dato) {
        Nodo aux = cabeza;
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

    /**
     * Verifica si la lista contiene un dato especifico.
     *
     * @param dato el dato a buscar
     * @return true si el dato existe en la lista, false en caso contrario
     */
    public boolean contiene(Object dato) {
        return buscarDato(dato) != -1;
    }

    /**
     * Retorna la cantidad de elementos en la lista.
     *
     * @return el numero de elementos almacenados
     */
    public int cuentaElementos() {
        return cantidad;
    }

    /**
     * Elimina todos los elementos de la lista.
     * La lista queda vacia lista para ser reutilizada.
     */
    public void limpiar() {
        cabeza = null;
        cantidad = 0;
    }

    /**
     * Genera una representacion textual de la lista desde la cabeza
     * hasta el final, con los elementos separados por " -> ".
     *
     * @return cadena con los elementos en orden de inicio a fin
     */
    public String mostrarAdelante() {
        StringBuilder sb = new StringBuilder();
        Nodo aux = cabeza;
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
     * Genera una representacion textual de la lista desde el final
     * hasta la cabeza (orden inverso), usando recursion.
     *
     * @return cadena con los elementos en orden inverso
     */
    public String mostrarAtras() {
        StringBuilder sb = new StringBuilder();
        mostrarAtrasRecursivo(cabeza, sb);
        return sb.toString();
    }

    /**
     * Metodo recursivo privado que construye la representacion
     * en orden inverso. Primero procesa el siguiente nodo y luego
     * inserta el actual al inicio del StringBuilder.
     *
     * @param nodo el nodo actual en la recursion
     * @param sb   el StringBuilder donde se construye la salida
     */
    private void mostrarAtrasRecursivo(Nodo nodo, StringBuilder sb) {
        if (nodo == null) {
            return;
        }
        mostrarAtrasRecursivo(nodo.getSiguiente(), sb);
        if (sb.length() > 0) {
            sb.insert(0, " -> ");
        }
        sb.insert(0, nodo.getDato().toString());
    }
}
