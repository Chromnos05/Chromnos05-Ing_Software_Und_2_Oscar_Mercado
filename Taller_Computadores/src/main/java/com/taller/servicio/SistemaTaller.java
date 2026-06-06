package com.taller.servicio;

import com.taller.estructuras.Cola;
import com.taller.estructuras.Lista;
import com.taller.estructuras.Pila;
import com.taller.modelo.EquipoReparacion;

public class SistemaTaller {

    private final Lista listaGeneral;
    private final Cola colaPendientes;
    private final Pila historialProcesados;

    public SistemaTaller() {
        this.listaGeneral = new Lista();
        this.colaPendientes = new Cola();
        this.historialProcesados = new Pila();
    }

    public void registrarEquipo(EquipoReparacion equipo) {
        if (equipo == null) {
            throw new IllegalArgumentException("El equipo no puede ser nulo");
        }
        int pos = buscarPosicionPorCodigo(equipo.getCodigoServicio());
        if (pos != -1) {
            throw new RuntimeException("Ya existe un equipo con el codigo "
                    + equipo.getCodigoServicio());
        }
        listaGeneral.agregar(equipo);
        colaPendientes.encolar(equipo);
    }

    public EquipoReparacion procesarSiguiente() {
        if (colaPendientes.esVacia()) {
            throw new RuntimeException("No hay equipos pendientes por procesar");
        }
        EquipoReparacion equipo = (EquipoReparacion) colaPendientes.desencolar();
        equipo.setEstado("PROCESADO");
        historialProcesados.apilar(equipo);
        return equipo;
    }

    public void deshacerUltimoProcesamiento() {
        if (historialProcesados.esVacia()) {
            throw new RuntimeException("No hay procesamientos anteriores que deshacer");
        }
        EquipoReparacion equipo = (EquipoReparacion) historialProcesados.desapilar();
        equipo.setEstado("PENDIENTE");
        colaPendientes.encolar(equipo);
    }

    public void cancelarEquipoPendiente(String codigoServicio) {
        if (codigoServicio == null || codigoServicio.trim().isEmpty()) {
            throw new IllegalArgumentException("El codigo de servicio no puede estar vacio");
        }
        Cola colaAux = new Cola();
        boolean encontrado = false;

        while (!colaPendientes.esVacia()) {
            EquipoReparacion equipo = (EquipoReparacion) colaPendientes.desencolar();
            if (equipo.getCodigoServicio().equals(codigoServicio)) {
                equipo.setEstado("CANCELADO");
                encontrado = true;
            } else {
                colaAux.encolar(equipo);
            }
        }

        while (!colaAux.esVacia()) {
            colaPendientes.encolar(colaAux.desencolar());
        }

        if (!encontrado) {
            throw new RuntimeException("No se encontro un equipo pendiente con el codigo "
                    + codigoServicio);
        }
    }

    public String mostrarTodosLosEquipos() {
        if (listaGeneral.cuentaElementos() == 0) {
            return "No hay equipos registrados en el sistema";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < listaGeneral.cuentaElementos(); i++) {
            EquipoReparacion equipo = (EquipoReparacion) listaGeneral.buscarDato(i);
            sb.append(equipo.toString()).append("\n");
        }
        return sb.toString();
    }

    public String mostrarEquiposPendientes() {
        if (colaPendientes.esVacia()) {
            return "No hay equipos pendientes";
        }
        StringBuilder sb = new StringBuilder();
        int total = 0;
        for (int i = 0; i < listaGeneral.cuentaElementos(); i++) {
            EquipoReparacion equipo = (EquipoReparacion) listaGeneral.buscarDato(i);
            if (equipo.getEstado().equals("PENDIENTE")) {
                sb.append(equipo.toString()).append("\n");
                total++;
            }
        }
        if (total == 0) {
            return "No hay equipos pendientes";
        }
        return sb.toString();
    }

    public String mostrarHistorialProcesados() {
        if (historialProcesados.esVacia()) {
            return "No hay equipos procesados aun";
        }
        StringBuilder sb = new StringBuilder();
        int total = 0;
        for (int i = 0; i < listaGeneral.cuentaElementos(); i++) {
            EquipoReparacion equipo = (EquipoReparacion) listaGeneral.buscarDato(i);
            if (equipo.getEstado().equals("PROCESADO")) {
                sb.append(equipo.toString()).append("\n");
                total++;
            }
        }
        if (total == 0) {
            return "No hay equipos procesados aun";
        }
        return sb.toString();
    }

    public EquipoReparacion buscarPorCodigo(String codigoServicio) {
        if (codigoServicio == null || codigoServicio.trim().isEmpty()) {
            throw new IllegalArgumentException("El codigo de servicio no puede estar vacio");
        }
        int pos = buscarPosicionPorCodigo(codigoServicio);
        if (pos == -1) {
            throw new RuntimeException("No se encontro equipo con el codigo "
                    + codigoServicio);
        }
        return (EquipoReparacion) listaGeneral.buscarDato(pos);
    }

    public int contarEquipos() {
        return listaGeneral.cuentaElementos();
    }

    private int buscarPosicionPorCodigo(String codigoServicio) {
        for (int i = 0; i < listaGeneral.cuentaElementos(); i++) {
            EquipoReparacion equipo = (EquipoReparacion) listaGeneral.buscarDato(i);
            if (equipo.getCodigoServicio().equals(codigoServicio)) {
                return i;
            }
        }
        return -1;
    }
}
