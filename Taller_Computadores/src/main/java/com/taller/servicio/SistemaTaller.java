package com.taller.servicio;

import com.taller.estructuras.Cola;
import com.taller.estructuras.Lista;
import com.taller.estructuras.Pila;
import com.taller.modelo.EquipoReparacion;

/**
 * Servicio central del taller de computadores.
 * Gestiona toda la logica de negocio utilizando las tres estructuras
 * de datos personalizadas: listaGeneral (todos los equipos),
 * colaPendientes (equipos pendientes FIFO) e
 * historialProcesados (equipos procesados LIFO).
 */
public class SistemaTaller {

    /** Lista general con todos los equipos registrados. */
    private final Lista listaGeneral;

    /** Cola FIFO de equipos pendientes por procesar. */
    private final Cola colaPendientes;

    /** Pila LIFO del historial de equipos procesados. */
    private final Pila historialProcesados;

    /**
     * Constructor que inicializa las tres estructuras vacias.
     */
    public SistemaTaller() {
        this.listaGeneral = new Lista();
        this.colaPendientes = new Cola();
        this.historialProcesados = new Pila();
    }

    /**
     * Registra un nuevo equipo en el sistema.
     * Valida que el codigo de servicio no este duplicado.
     * El equipo se agrega a la lista general y a la cola de pendientes
     * con estado inicial PENDIENTE.
     *
     * @param equipo el equipo a registrar
     * @throws IllegalArgumentException si el equipo es nulo
     * @throws RuntimeException si ya existe un equipo con el mismo codigo
     */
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

    /**
     * Procesa el siguiente equipo en la cola de pendientes (FIFO).
     * Cambia su estado a PROCESADO y lo mueve al historial (pila LIFO).
     *
     * @return el equipo que fue procesado
     * @throws RuntimeException si no hay equipos pendientes
     */
    public EquipoReparacion procesarSiguiente() {
        if (colaPendientes.esVacia()) {
            throw new RuntimeException("No hay equipos pendientes por procesar");
        }
        EquipoReparacion equipo = (EquipoReparacion) colaPendientes.desencolar();
        equipo.setEstado("PROCESADO");
        historialProcesados.apilar(equipo);
        return equipo;
    }

    /**
     * Deshace el ultimo procesamiento realizado.
     * Toma el ultimo equipo procesado de la pila (LIFO) y lo regresa
     * a la cola de pendientes con estado PENDIENTE.
     *
     * @throws RuntimeException si no hay procesamientos anteriores
     */
    public void deshacerUltimoProcesamiento() {
        if (historialProcesados.esVacia()) {
            throw new RuntimeException("No hay procesamientos anteriores que deshacer");
        }
        EquipoReparacion equipo = (EquipoReparacion) historialProcesados.desapilar();
        equipo.setEstado("PENDIENTE");
        colaPendientes.encolar(equipo);
    }

    /**
     * Cancela un equipo pendiente usando una cola auxiliar.
     * Desencola todos los elementos de la cola de pendientes y los
     * reconstruye en una cola auxiliar, omitiendo el equipo a cancelar.
     * Finalmente restaura la cola original desde la auxiliar.
     * El equipo cancelado permanece en la lista general con estado CANCELADO.
     *
     * @param codigoServicio codigo del equipo a cancelar
     * @throws IllegalArgumentException si el codigo es nulo o vacio
     * @throws RuntimeException si no se encuentra un pendiente con ese codigo
     */
    public void cancelarEquipoPendiente(String codigoServicio) {
        if (codigoServicio == null || codigoServicio.trim().isEmpty()) {
            throw new IllegalArgumentException("El codigo de servicio no puede estar vacio");
        }
        /* Cola auxiliar para reconstruir la cola sin el elemento cancelado.
         * No se permite eliminar directamente desde el centro de la cola,
         * por lo que se desencolan todos y se reconstruyen excepto el cancelado. */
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

        /* Restaura la cola de pendientes con los elementos no cancelados. */
        while (!colaAux.esVacia()) {
            colaPendientes.encolar(colaAux.desencolar());
        }

        if (!encontrado) {
            throw new RuntimeException("No se encontro un equipo pendiente con el codigo "
                    + codigoServicio);
        }
    }

    /**
     * Retorna una cadena con todos los equipos registrados en el sistema.
     *
     * @return listado completo de equipos o mensaje si no hay ninguno
     */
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

    /**
     * Retorna una cadena con los equipos en estado PENDIENTE.
     *
     * @return listado de equipos pendientes o mensaje si no hay
     */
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

    /**
     * Retorna una cadena con los equipos en estado PROCESADO.
     *
     * @return listado de equipos procesados o mensaje si no hay
     */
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

    /**
     * Busca un equipo por su codigo de servicio en la lista general.
     *
     * @param codigoServicio el codigo a buscar
     * @return el equipo encontrado
     * @throws IllegalArgumentException si el codigo es nulo o vacio
     * @throws RuntimeException si no se encuentra ningun equipo con ese codigo
     */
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

    /**
     * Retorna la cantidad total de equipos registrados.
     *
     * @return numero de equipos en la lista general
     */
    public int contarEquipos() {
        return listaGeneral.cuentaElementos();
    }

    /**
     * Busca la posicion de un equipo en la lista general por su codigo.
     * Metodo auxiliar privado usado internamente.
     *
     * @param codigoServicio el codigo a buscar
     * @return la posicion del equipo (0-indexado), o -1 si no existe
     */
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
