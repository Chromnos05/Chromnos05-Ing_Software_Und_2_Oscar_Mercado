package com.taller.estructuras;

public class Cola {

    private Nodo frente;
    private Nodo fin;
    private int cantidad;

    public Cola() {
        this.frente = null;
        this.fin = null;
        this.cantidad = 0;
    }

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

    public Object peek() {
        if (frente == null) {
            throw new RuntimeException("La cola esta vacia");
        }
        return frente.getDato();
    }

    public int tamanio() {
        return cantidad;
    }

    public boolean esVacia() {
        return frente == null;
    }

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

    public void limpiar() {
        frente = null;
        fin = null;
        cantidad = 0;
    }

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
