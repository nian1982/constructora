package com.softlond.constructora.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softlond.constructora.exception.MaterialNotFoundException;
import com.softlond.constructora.model.Material;
import com.softlond.constructora.repository.IMaterialRepository;

@RestController
@RequestMapping("/materiales")
public class MaterialController {

    private final IMaterialRepository materialRepository;

    public MaterialController(IMaterialRepository materialRepository){
        this.materialRepository = materialRepository;
    }

    @GetMapping
    public ResponseEntity<List<Material>> getMateriales(){
        return ResponseEntity.ok().body(materialRepository.findAll());
    }

    @PostMapping
    public ResponseEntity<Material> create(@RequestBody Material material){
        Material newMaterial = materialRepository.save(material);
        return ResponseEntity.ok().body(newMaterial);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Material> getOne(@PathVariable Long id){
        Material material = materialRepository.findById(id).orElseThrow(
            () -> new MaterialNotFoundException(id)
        );
        return ResponseEntity.ok().body(material);
    }
}
