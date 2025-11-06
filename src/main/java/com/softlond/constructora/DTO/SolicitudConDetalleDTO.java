package com.softlond.constructora.DTO;

import java.time.LocalDateTime;

import com.softlond.constructora.model.enums.Estado;

public class SolicitudConDetalleDTO {
    private Long solicitudId;
    private Double coordenadaX;
    private Double coordenadaY;
    private LocalDateTime fechaSolicitud;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFinalizacion;
    private Estado estado;

    private Long construccionId;
    private String construccionTipo;
    private Integer construccionTiempo;

    private Long tipoConstruccionId;
    private Long materialId;
    private String materialNombre;
    private String materialSigla;
    private Integer materialCantidad;

   
    public SolicitudConDetalleDTO(Object[] row) {
        this.solicitudId = (Long) row[0];
        this.coordenadaX = (Double) row[1];
        this.coordenadaY = (Double) row[2];
        this.fechaSolicitud = (LocalDateTime) row[3];
        this.fechaInicio = (LocalDateTime) row[4];
        this.fechaFinalizacion = (LocalDateTime) row[5];
        this.estado = (Estado) row[6];
        this.construccionId = (Long) row[7];
        this.construccionTipo = (String) row[8];
        this.construccionTiempo = (Integer) row[9];
        this.tipoConstruccionId = (Long) row[10];
        this.materialId = (Long) row[11];
        this.materialNombre = (String) row[12];
        this.materialSigla = (String) row[13];
        this.materialCantidad = (Integer) row[14];
    }

    public Long getSolicitudId() {
        return solicitudId;
    }

    public void setSolicitudId(Long solicitudId) {
        this.solicitudId = solicitudId;
    }

    public Double getCoordenadaX() {
        return coordenadaX;
    }

    public void setCoordenadaX(Double coordenadaX) {
        this.coordenadaX = coordenadaX;
    }

    public Double getCoordenadaY() {
        return coordenadaY;
    }

    public void setCoordenadaY(Double coordenadaY) {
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

    public Long getConstruccionId() {
        return construccionId;
    }

    public void setConstruccionId(Long construccionId) {
        this.construccionId = construccionId;
    }

    public String getConstruccionTipo() {
        return construccionTipo;
    }

    public void setConstruccionTipo(String construccionTipo) {
        this.construccionTipo = construccionTipo;
    }

    public Integer getConstruccionTiempo() {
        return construccionTiempo;
    }

    public void setConstruccionTiempo(Integer construccionTiempo) {
        this.construccionTiempo = construccionTiempo;
    }

    public Long getTipoConstruccionId() {
        return tipoConstruccionId;
    }

    public void setTipoConstruccionId(Long tipoConstruccionId) {
        this.tipoConstruccionId = tipoConstruccionId;
    }

    public Long getMaterialId() {
        return materialId;
    }

    public void setMaterialId(Long materialId) {
        this.materialId = materialId;
    }

    public String getMaterialNombre() {
        return materialNombre;
    }

    public void setMaterialNombre(String materialNombre) {
        this.materialNombre = materialNombre;
    }

    public String getMaterialSigla() {
        return materialSigla;
    }

    public void setMaterialSigla(String materialSigla) {
        this.materialSigla = materialSigla;
    }

    public Integer getMaterialCantidad() {
        return materialCantidad;
    }

    public void setMaterialCantidad(Integer materialCantidad) {
        this.materialCantidad = materialCantidad;
    }

    // Getters y setters...
}
