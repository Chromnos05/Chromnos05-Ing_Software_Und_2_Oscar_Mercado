package com.taller.modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class EquipoReparacion {

    private String codigoServicio;
    private String nombreCliente;
    private String descripcionProblema;
    private String tipoEquipo;
    private String estado;
    private String tecnicoAsignado;
    private String fechaIngreso;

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

    public String getCodigoServicio() {
        return codigoServicio;
    }

    public void setCodigoServicio(String codigoServicio) {
        this.codigoServicio = codigoServicio;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getDescripcionProblema() {
        return descripcionProblema;
    }

    public void setDescripcionProblema(String descripcionProblema) {
        this.descripcionProblema = descripcionProblema;
    }

    public String getTipoEquipo() {
        return tipoEquipo;
    }

    public void setTipoEquipo(String tipoEquipo) {
        this.tipoEquipo = tipoEquipo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getTecnicoAsignado() {
        return tecnicoAsignado;
    }

    public void setTecnicoAsignado(String tecnicoAsignado) {
        this.tecnicoAsignado = tecnicoAsignado;
    }

    public String getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(String fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        EquipoReparacion that = (EquipoReparacion) obj;
        return codigoServicio != null && codigoServicio.equals(that.codigoServicio);
    }
}
