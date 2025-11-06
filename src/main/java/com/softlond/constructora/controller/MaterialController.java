package com.softlond.constructora.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softlond.constructora.DTO.ApiResponse;
import com.softlond.constructora.DTO.MaterialResponse;
import com.softlond.constructora.exception.MaterialNotFoundException;
import com.softlond.constructora.model.Material;
import com.softlond.constructora.repository.IMaterialRepository;
import com.softlond.constructora.service.IMaterialService;

@RestController
@RequestMapping("/materiales")
public class MaterialController {

    private final IMaterialRepository materialRepository;
    private final IMaterialService materialService;

    public MaterialController(
            IMaterialRepository materialRepository,
            IMaterialService materialService) {
        this.materialRepository = materialRepository;
        this.materialService = materialService;
    }

    
    @PreAuthorize("hasAnyRole('ARQUITECTO','USUARIO')")
    @GetMapping
    public ResponseEntity<List<MaterialResponse>> getMateriales() {
        return ResponseEntity.ok().body(materialService.getAll());
    }

    @PreAuthorize("hasRole('ARQUITECTO')")
    @PostMapping
    public ResponseEntity<MaterialResponse> create(@RequestBody Material material) {
        return ResponseEntity.ok().body(materialService.create(material));
    }

    @PreAuthorize("hasAnyRole('ARQUITECTO','USUARIO')")
    @GetMapping("/{id}")
    public ResponseEntity<Material> getOne(@PathVariable Long id) {
        Material material = materialRepository.findById(id)
                .orElseThrow(() -> new MaterialNotFoundException(id));

        return ResponseEntity.ok().body(material);
    }

    @PreAuthorize("hasRole('ARQUITECTO')")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {
        materialService.delete(id);
        String message = "Material con ID " + id + " eliminado con éxito.";
        ApiResponse<String> response = new ApiResponse<>(
                HttpStatus.OK.value(), 
                "OK",                 
                message,              
                "/materiales/" + id   
        );
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
