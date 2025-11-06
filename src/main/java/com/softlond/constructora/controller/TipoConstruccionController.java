package com.softlond.constructora.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softlond.constructora.DTO.TipoConstruccionRequest;
import com.softlond.constructora.DTO.TipoConstruccionResponse;
import com.softlond.constructora.model.Construccion;
import com.softlond.constructora.model.Material;
import com.softlond.constructora.model.TipoConstruccion;
import com.softlond.constructora.repository.IConstruccionRepository;
import com.softlond.constructora.repository.IMaterialRepository;
import com.softlond.constructora.repository.ITipoConstruccionRepository;
import com.softlond.constructora.service.ITipoConstruccionService;

@RestController
@RequestMapping("/tipo-construccion")
public class TipoConstruccionController {

    private final ITipoConstruccionRepository tipoConstruccionRepository;
    private final IConstruccionRepository construccionRepository;
    private final IMaterialRepository materialRepository;
    private final ITipoConstruccionService tipoConstruccionService;

    public TipoConstruccionController(
            ITipoConstruccionRepository tipoConstruccionRepository,
            IConstruccionRepository construccionRepository,
            IMaterialRepository materialRepository,
            ITipoConstruccionService tipoConstruccionService) {
        this.tipoConstruccionRepository = tipoConstruccionRepository;
        this.construccionRepository = construccionRepository;
        this.materialRepository = materialRepository;
        this.tipoConstruccionService = tipoConstruccionService;
    }

    @PreAuthorize("hasAnyRole('ARQUITECTO','USUARIO')")
    @GetMapping
    public ResponseEntity<List<TipoConstruccionResponse>> getAll() {
        return ResponseEntity.ok().body(tipoConstruccionService.getAll());
    }

    @PreAuthorize("hasAnyRole('ARQUITECTO','USUARIO')")
    @GetMapping("/{id}")
    public ResponseEntity<TipoConstruccionResponse> getOne(@PathVariable Long id) {
        return ResponseEntity.ok().body(tipoConstruccionService.getOne(id));
    }

    @PreAuthorize("hasRole('ARQUITECTO')")
    @PostMapping()
    public ResponseEntity<TipoConstruccion> create(@RequestBody TipoConstruccionRequest construccionRequest) {
        // Buscar las entidades Construccion y Material por sus IDs
        Construccion construccion = construccionRepository.findById(construccionRequest.construccionId())
                .orElseThrow(() -> new RuntimeException("Construcción no encontrada"));

        Material material = materialRepository.findById(construccionRequest.materialId())
                .orElseThrow(() -> new RuntimeException("Material no encontrado"));

        // Crear el objeto TipoConstruccion
        TipoConstruccion tipoConstruccion = new TipoConstruccion();
        tipoConstruccion.setCantidad(construccionRequest.cantidadMaterial());
        tipoConstruccion.setConstruccion(construccion);
        tipoConstruccion.setMaterial(material);

        // Guardar el objeto TipoConstruccion
        TipoConstruccion newTipoConstruccion = tipoConstruccionRepository.save(tipoConstruccion);

        // Retornar el objeto guardado
        return ResponseEntity.ok().body(newTipoConstruccion);
    }

    @PreAuthorize("hasRole('ARQUITECTO')")
    @PostMapping("/test")
    public ResponseEntity<TipoConstruccion> create(@RequestBody TipoConstruccion tipoConstruccion) {
        System.out.println("tipoConstruccion: " + tipoConstruccion);
        TipoConstruccion newTipoConstruccion = tipoConstruccionRepository.save(tipoConstruccion);
        return ResponseEntity.ok().body(newTipoConstruccion);

    }

    @PostMapping("/tp")
    public ResponseEntity<TipoConstruccionResponse> test(@RequestBody TipoConstruccionRequest construccionRequest) {
        return ResponseEntity.ok().body(tipoConstruccionService.create(construccionRequest));
    }

    @PreAuthorize("hasAnyRole('ARQUITECTO','USUARIO')")
    @GetMapping("/test/{id}")
    public ResponseEntity<List<TipoConstruccion>> getByConstruccionId(@PathVariable Long id) {
        // Obtenemos la lista de TipoConstruccion por el id de construccion
        List<TipoConstruccion> tipoConstruccionList = tipoConstruccionRepository.findByConstruccionId(id);

        // Verificamos si encontramos resultados
        if (tipoConstruccionList.isEmpty()) {
            // Si no se encuentran resultados, devolvemos un 404 Not Found
            return ResponseEntity.notFound().build();
        }

        // Si encontramos resultados, devolvemos un 200 OK con la lista
        return ResponseEntity.ok(tipoConstruccionList);
    }

}
