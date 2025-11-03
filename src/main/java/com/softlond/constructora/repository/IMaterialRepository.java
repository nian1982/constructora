package com.softlond.constructora.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.softlond.constructora.model.Material;

public interface IMaterialRepository extends JpaRepository<Material, Long> {
    boolean existsByNombre(String nombre);

    @Modifying
    @Query("UPDATE Material m SET m.cantidad = :cantidad WHERE m.id = :id")
    int actualizarCantidad(@Param("id") Long id, @Param("cantidad") Integer cantidad);
}
