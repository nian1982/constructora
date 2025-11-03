package com.softlond.constructora.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.softlond.constructora.model.Construccion;

public interface IConstruccionRepository extends JpaRepository<Construccion, Long> {
    boolean existsByTipo(String tipo);
}
