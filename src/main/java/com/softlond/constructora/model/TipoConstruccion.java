package com.softlond.constructora.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tipo_construccion")
public class TipoConstruccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer cantidad;

    @ManyToOne
    @JoinColumn(name = "construccion_id")
    private Construccion construccion;

    @ManyToOne
    @JoinColumn(name = "material_id")
    private Material material;

    public TipoConstruccion() {
    }

    public TipoConstruccion(Long id, Integer cantidad, Construccion construccion, Material material) {
        this.id = id;
        this.cantidad = cantidad;
        this.construccion = construccion;
        this.material = material;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Construccion getConstruccion() {
        return construccion;
    }

    public void setConstruccion(Construccion construccion) {
        this.construccion = construccion;
    }

    public Material getMaterial() {
        return material;
    }

    public void setMaterial(Material material) {
        this.material = material;
    }

    @Override
    public String toString() {
        return "TipoConstruccion{" +
                "id=" + id +
                ", cantidad=" + cantidad +
                ", construccion=" + (construccion != null ? construccion.getId() : null) + // Solo mostrar el ID de la
                                                                                           // construcción
                ", material=" + (material != null ? material.getId() : null) + // Solo mostrar el ID del material
                '}';
    }

}
