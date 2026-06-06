package com.taller.estructuras;

public class Lista {

    private Nodo cabeza;
    private int cantidad;

    public Lista() {
        this.cabeza = null;
        this.cantidad = 0;
    }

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

    public void agregarAlInicio(Object dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.setSiguiente(cabeza);
        cabeza = nuevo;
        cantidad++;
    }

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

    public void eliminarPrimero() {
        if (cabeza == null) {
            throw new RuntimeException("La lista esta vacia");
        }
        cabeza = cabeza.getSiguiente();
        cantidad--;
    }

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

    public boolean contiene(Object dato) {
        return buscarDato(dato) != -1;
    }

    public int cuentaElementos() {
        return cantidad;
    }

    public void limpiar() {
        cabeza = null;
        cantidad = 0;
    }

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

    public String mostrarAtras() {
        StringBuilder sb = new StringBuilder();
        mostrarAtrasRecursivo(cabeza, sb);
        return sb.toString();
    }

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
