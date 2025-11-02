package com.softlond.constructora.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softlond.constructora.DTO.TipoConstruccionDTO;
import com.softlond.constructora.model.Construccion;
import com.softlond.constructora.model.Material;
import com.softlond.constructora.model.TipoConstruccion;
import com.softlond.constructora.repository.IConstruccionRepository;
import com.softlond.constructora.repository.IMaterialRepository;
import com.softlond.constructora.repository.ITipoConstruccionRepository;

@RestController
@RequestMapping("/tipo-construccion")
public class TipoConstruccionController {

    private final ITipoConstruccionRepository tipoConstruccionRepository;
    private final IConstruccionRepository construccionRepository;
    private final IMaterialRepository materialRepository;

    public TipoConstruccionController(
            ITipoConstruccionRepository tipoConstruccionRepository,
            IConstruccionRepository construccionRepository,
            IMaterialRepository materialRepository) {
        this.tipoConstruccionRepository = tipoConstruccionRepository;
        this.construccionRepository = construccionRepository;
        this.materialRepository = materialRepository;
    }

    @GetMapping
    public ResponseEntity<List<TipoConstruccion>> getAll() {
        return ResponseEntity.ok().body(tipoConstruccionRepository.findAll());
    }

    @PostMapping()
    public ResponseEntity<TipoConstruccion> create(@RequestBody TipoConstruccionDTO tipoConstruccionDTO) {
        // Buscar las entidades Construccion y Material por sus IDs
        Construccion construccion = construccionRepository.findById(tipoConstruccionDTO.construccionId())
                .orElseThrow(() -> new RuntimeException("Construcción no encontrada"));

        Material material = materialRepository.findById(tipoConstruccionDTO.materialId())
                .orElseThrow(() -> new RuntimeException("Material no encontrado"));

        // Crear el objeto TipoConstruccion
        TipoConstruccion tipoConstruccion = new TipoConstruccion();
        tipoConstruccion.setCantidad(tipoConstruccionDTO.cantidad());
        tipoConstruccion.setConstruccion(construccion);
        tipoConstruccion.setMaterial(material);

        // Guardar el objeto TipoConstruccion
        TipoConstruccion newTipoConstruccion = tipoConstruccionRepository.save(tipoConstruccion);

        // Retornar el objeto guardado
        return ResponseEntity.ok().body(newTipoConstruccion);
    }

    @PostMapping("/test")
    public ResponseEntity<TipoConstruccion> create(@RequestBody TipoConstruccion
        tipoConstruccion) {
        System.out.println("tipoConstruccion: " + tipoConstruccion);
        TipoConstruccion newTipoConstruccion =
        tipoConstruccionRepository.save(tipoConstruccion);
        return ResponseEntity.ok().body(newTipoConstruccion);

    }
}
