package com.softlond.constructora.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.softlond.constructora.model.Material;

public interface IMaterialRepository extends JpaRepository<Material, Long> {

}
