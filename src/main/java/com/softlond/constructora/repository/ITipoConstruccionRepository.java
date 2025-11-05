package com.softlond.constructora.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.softlond.constructora.model.TipoConstruccion;

public interface ITipoConstruccionRepository extends JpaRepository<TipoConstruccion, Long> {
    List<TipoConstruccion> findByConstruccionId(Long construccionId);
}
