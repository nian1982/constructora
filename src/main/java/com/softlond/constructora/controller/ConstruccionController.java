package com.softlond.constructora.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.DeleteExchange;

import com.softlond.constructora.DTO.ApiResponse;
import com.softlond.constructora.exception.ConstruccionNotFound;
import com.softlond.constructora.model.Construccion;
import com.softlond.constructora.repository.IConstruccionRepository;
import com.softlond.constructora.service.IConstruccionService;

@RestController
@RequestMapping("/construcciones")
public class ConstruccionController {

    private final IConstruccionRepository construccionRepository;
    private final IConstruccionService construccionService;

    public ConstruccionController(
            IConstruccionRepository construccionRepository,
            IConstruccionService construccionService) {
        this.construccionRepository = construccionRepository;
        this.construccionService = construccionService;
    }

    @PreAuthorize("hasAnyRole('ARQUITECTO','USUARIO')")
    @GetMapping
    public ResponseEntity<List<Construccion>> getAll() {
        return ResponseEntity.ok().body(construccionService.getAll());
    }

    @PreAuthorize("hasRole('ARQUITECTO')")
    @PostMapping
    public ResponseEntity<Construccion> create(@RequestBody Construccion construccion) {
        Construccion newConstruccion = construccionService.create(construccion);
        return ResponseEntity.ok().body(newConstruccion);
    }

    @PreAuthorize("hasAnyRole('ARQUITECTO','USUARIO')")
    @GetMapping("/{id}")
    public ResponseEntity<Construccion> getOne(@PathVariable Long id) {
        Construccion construccion = construccionRepository.findById(id).orElseThrow(
                () -> new ConstruccionNotFound(id));
        return ResponseEntity.ok().body(construccion);
    }

    @PreAuthorize("hasRole('ARQUITECTO')")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {
        construccionService.delete(id);
        String message = "Construccion con ID: " + id + " eliminado con éxito.";
        ApiResponse<String> response = new ApiResponse<>(
                HttpStatus.OK.value(),
                "OK",
                message,
                "/materiales/" + id);
        return ResponseEntity.ok().body(response);
    }

}
