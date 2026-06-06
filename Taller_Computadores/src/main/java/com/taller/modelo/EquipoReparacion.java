package com.taller.modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Entidad principal que representa un equipo de computo ingresado
 * al taller de reparacion. Contiene toda la informacion relevante
 * para el seguimiento de cada servicio.
 *
 * Atributos:
 * - codigoServicio: identificador unico del servicio (usado en equals())
 * - nombreCliente: nombre del dueno del equipo
 * - descripcionProblema: descripcion de la falla reportada
 * - tipoEquipo: clasificacion del equipo (laptop, desktop, tablet)
 * - estado: estado actual (PENDIENTE, PROCESADO, CANCELADO)
 * - tecnicoAsignado: tecnico encargado de la reparacion
 * - fechaIngreso: fecha y hora de registro automatico
 */
public class EquipoReparacion {

    /** Identificador unico del servicio. */
    private String codigoServicio;

    /** Nombre del cliente dueno del equipo. */
    private String nombreCliente;

    /** Descripcion del problema reportado. */
    private String descripcionProblema;

    /** Tipo de equipo: laptop, desktop o tablet. */
    private String tipoEquipo;

    /** Estado actual: PENDIENTE, PROCESADO o CANCELADO. */
    private String estado;

    /** Nombre del tecnico asignado a la reparacion. */
    private String tecnicoAsignado;

    /** Fecha y hora de ingreso al taller. */
    private String fechaIngreso;

    /**
     * Constructor completo del equipo de reparacion.
     * El estado se inicializa como "PENDIENTE" y la fecha de ingreso
     * se asigna automaticamente con la fecha y hora actual.
     *
     * @param codigoServicio   codigo unico del servicio
     * @param nombreCliente    nombre del cliente
     * @param descripcionProblema descripcion del problema
     * @param tipoEquipo       tipo de equipo (laptop/desktop/tablet)
     * @param tecnicoAsignado  tecnico responsable
     */
    public EquipoReparacion(String codigoServicio, String nombreCliente,
                            String descripcionProblema, String tipoEquipo,
                            String tecnicoAsignado) {
        this.codigoServicio = codigoServicio;
        this.nombreCliente = nombreCliente;
        this.descripcionProblema = descripcionProblema;
        this.tipoEquipo = tipoEquipo;
        this.tecnicoAsignado = tecnicoAsignado;
        this.estado = "PENDIENTE";
        this.fechaIngreso = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }

    /**
     * Retorna el codigo de servicio.
     *
     * @return codigoServicio
     */
    public String getCodigoServicio() {
        return codigoServicio;
    }

    /**
     * Establece el codigo de servicio.
     *
     * @param codigoServicio nuevo codigo
     */
    public void setCodigoServicio(String codigoServicio) {
        this.codigoServicio = codigoServicio;
    }

    /**
     * Retorna el nombre del cliente.
     *
     * @return nombreCliente
     */
    public String getNombreCliente() {
        return nombreCliente;
    }

    /**
     * Establece el nombre del cliente.
     *
     * @param nombreCliente nuevo nombre
     */
    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    /**
     * Retorna la descripcion del problema.
     *
     * @return descripcionProblema
     */
    public String getDescripcionProblema() {
        return descripcionProblema;
    }

    /**
     * Establece la descripcion del problema.
     *
     * @param descripcionProblema nueva descripcion
     */
    public void setDescripcionProblema(String descripcionProblema) {
        this.descripcionProblema = descripcionProblema;
    }

    /**
     * Retorna el tipo de equipo.
     *
     * @return tipoEquipo
     */
    public String getTipoEquipo() {
        return tipoEquipo;
    }

    /**
     * Establece el tipo de equipo.
     *
     * @param tipoEquipo nuevo tipo
     */
    public void setTipoEquipo(String tipoEquipo) {
        this.tipoEquipo = tipoEquipo;
    }

    /**
     * Retorna el estado actual del equipo.
     *
     * @return estado (PENDIENTE, PROCESADO o CANCELADO)
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Establece el estado del equipo.
     *
     * @param estado nuevo estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     * Retorna el tecnico asignado.
     *
     * @return tecnicoAsignado
     */
    public String getTecnicoAsignado() {
        return tecnicoAsignado;
    }

    /**
     * Establece el tecnico asignado.
     *
     * @param tecnicoAsignado nuevo tecnico
     */
    public void setTecnicoAsignado(String tecnicoAsignado) {
        this.tecnicoAsignado = tecnicoAsignado;
    }

    /**
     * Retorna la fecha de ingreso.
     *
     * @return fechaIngreso en formato dd/MM/yyyy HH:mm
     */
    public String getFechaIngreso() {
        return fechaIngreso;
    }

    /**
     * Establece la fecha de ingreso.
     *
     * @param fechaIngreso nueva fecha
     */
    public void setFechaIngreso(String fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    /**
     * Retorna una representacion legible del equipo con todos sus atributos.
     *
     * @return cadena descriptiva del equipo
     */
    @Override
    public String toString() {
        return "Codigo: " + codigoServicio
                + " | Cliente: " + nombreCliente
                + " | Problema: " + descripcionProblema
                + " | Equipo: " + tipoEquipo
                + " | Estado: " + estado
                + " | Tecnico: " + tecnicoAsignado
                + " | Ingreso: " + fechaIngreso;
    }

    /**
     * Compara dos equipos basandose unicamente en el codigo de servicio.
     * Dos equipos son iguales si tienen el mismo codigo, independientemente
     * de los demas atributos.
     *
     * @param obj el objeto a comparar
     * @return true si los codigos de servicio coinciden
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        EquipoReparacion that = (EquipoReparacion) obj;
        return codigoServicio != null && codigoServicio.equals(that.codigoServicio);
    }
}
