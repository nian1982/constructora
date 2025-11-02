package com.softlond.constructora.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softlond.constructora.exception.ConstruccionNotFound;
import com.softlond.constructora.model.Construccion;
import com.softlond.constructora.repository.IConstruccionRepository;

@RestController
@RequestMapping("/construcciones")
public class ConstruccionController {

    private final IConstruccionRepository construccionRepository;

    public ConstruccionController(IConstruccionRepository construccionRepository){
        this.construccionRepository = construccionRepository;

    }

    @GetMapping
    public ResponseEntity<List<Construccion>> getAll(){
        return ResponseEntity.ok().body(construccionRepository.findAll());

    }

    @PostMapping
    public ResponseEntity<Construccion> create(@RequestBody Construccion construccion){
        Construccion newConstruccion = construccionRepository.save(construccion);
        return ResponseEntity.ok().body(newConstruccion);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Construccion> getOne(@PathVariable Long id){
        Construccion construccion = construccionRepository.findById(id).orElseThrow(
            () -> new ConstruccionNotFound(id)
        );
        return ResponseEntity.ok().body(construccion);
    }

}
