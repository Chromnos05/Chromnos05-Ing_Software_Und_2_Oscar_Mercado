package com.taller.estructuras;

public class Pila {

    private Nodo cima;
    private int cantidad;

    public Pila() {
        this.cima = null;
        this.cantidad = 0;
    }

    public void apilar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.setSiguiente(cima);
        cima = nuevo;
        cantidad++;
    }

    public Object desapilar() {
        if (cima == null) {
            throw new RuntimeException("La pila esta vacia");
        }
        Object dato = cima.getDato();
        cima = cima.getSiguiente();
        cantidad--;
        return dato;
    }

    public Object peek() {
        if (cima == null) {
            throw new RuntimeException("La pila esta vacia");
        }
        return cima.getDato();
    }

    public int tamanio() {
        return cantidad;
    }

    public boolean esVacia() {
        return cima == null;
    }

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

    public void limpiar() {
        cima = null;
        cantidad = 0;
    }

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
