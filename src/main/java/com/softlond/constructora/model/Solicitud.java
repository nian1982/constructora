package com.softlond.constructora.model;

import java.time.LocalDateTime;

import com.softlond.constructora.model.enums.Estado;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "solicitudes")
public class    Solicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double coordenadaX;
    private double coordenadaY;
    private LocalDateTime fechaSolicitud;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFinalizacion;
    @Enumerated(EnumType.STRING)
    private Estado estado = Estado.PROGRAMADA;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "construccion_id")
    private Construccion construccion;

    public Solicitud() {
    }

    public Solicitud(Long id, double coordenadaX, double coordenadaY, LocalDateTime fechaSolicitud,
            LocalDateTime fechaInicio, LocalDateTime fechaFinalizacion, Estado estado, Construccion construccion) {
        this.id = id;
        this.coordenadaX = coordenadaX;
        this.coordenadaY = coordenadaY;
        this.fechaSolicitud = fechaSolicitud;
        this.fechaInicio = fechaInicio;
        this.fechaFinalizacion = fechaFinalizacion;
        this.estado = estado;
        this.construccion = construccion;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getCoordenadaX() {
        return coordenadaX;
    }

    public void setCoordenadaX(double coordenadaX) {
        this.coordenadaX = coordenadaX;
    }

    public double getCoordenadaY() {
        return coordenadaY;
    }

    public void setCoordenadaY(double coordenadaY) {
        this.coordenadaY = coordenadaY;
    }

    public LocalDateTime getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(LocalDateTime fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public LocalDateTime getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDateTime fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDateTime getFechaFinalizacion() {
        return fechaFinalizacion;
    }

    public void setFechaFinalizacion(LocalDateTime fechaFinalizacion) {
        this.fechaFinalizacion = fechaFinalizacion;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public Construccion getConstruccion() {
        return construccion;
    }

    public void setConstruccion(Construccion construccion) {
        this.construccion = construccion;
    }

    @Override
    public String toString() {
        return "Solicitud [id=" + id + ", coordenadaX=" + coordenadaX + ", coordenadaY=" + coordenadaY
                + ", fechaSolicitud=" + fechaSolicitud + ", fechaInicio=" + fechaInicio + ", fechaFinalizacion="
                + fechaFinalizacion + ", estado=" + estado + ", construccion=" + construccion + "]";
    }

}
