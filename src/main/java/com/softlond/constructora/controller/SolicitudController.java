package com.softlond.constructora.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softlond.constructora.model.Solicitud;
import com.softlond.constructora.model.enums.Estado;
import com.softlond.constructora.repository.ISolicitudRepository;
import com.softlond.constructora.service.ISolicitudservice;

@RestController
@RequestMapping("/solicitudes")
public class SolicitudController {

    private final ISolicitudRepository solicitudRepository;
    private final ISolicitudservice solicitudservice;

    public SolicitudController(
            ISolicitudRepository solicitudRepository,
            ISolicitudservice solicitudservice) {
        this.solicitudRepository = solicitudRepository;
        this.solicitudservice = solicitudservice;
    }

    @PreAuthorize("hasAnyRole('ARQUITECTO','USUARIO')")
    @GetMapping("/all")
    public ResponseEntity<List<Solicitud>> getAllSolicitudes(){
        return ResponseEntity.ok().body(solicitudservice.getAll());
    }

    @PreAuthorize("hasAnyRole('ARQUITECTO','USUARIO')")
    @GetMapping
    public ResponseEntity<List<Object[]>> getAll() {
        return ResponseEntity.ok().body(solicitudRepository.findAllWithJoin());
    }

    // @GetMapping
    // public ResponseEntity<Solicitud> create(@RequestBody Solicitud solicitud){
    // return ResponseEntity.ok().body(solicitudRepository.save(solicitud));
    // }

    @PreAuthorize("hasRole('ARQUITECTO')")
    @PostMapping
    public ResponseEntity<Solicitud> create(@RequestBody Solicitud solicitud) {
        return ResponseEntity.ok().body(solicitudservice.create(solicitud));
    }

    @PreAuthorize("hasRole('ARQUITECTO')")
    @PutMapping("/{id}/estado")
    public ResponseEntity<Solicitud> actualizarEstado(@PathVariable Long id, @RequestBody Estado nuevoEstado) {
        Solicitud solicitudActualizada = solicitudservice.updateEstado(id, nuevoEstado);
        return ResponseEntity.ok(solicitudActualizada);
    }

}
