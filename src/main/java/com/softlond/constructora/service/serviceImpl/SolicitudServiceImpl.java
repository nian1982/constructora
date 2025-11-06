package com.softlond.constructora.service.serviceImpl;

import java.util.List;
import java.util.Arrays;

import org.springframework.stereotype.Service;

import com.softlond.constructora.exception.CoordenadasExistentesException;
import com.softlond.constructora.exception.SinStockMaterialException;
import com.softlond.constructora.model.Solicitud;
import com.softlond.constructora.repository.ISolicitudRepository;
import com.softlond.constructora.service.ISolicitudservice;
import com.softlond.constructora.repository.ITipoConstruccionRepository;
import com.softlond.constructora.repository.IMaterialRepository;
import com.softlond.constructora.model.TipoConstruccion;
import com.softlond.constructora.model.enums.Estado;
import com.softlond.constructora.model.Material;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SolicitudServiceImpl implements ISolicitudservice {

    private final ISolicitudRepository solicitudRepository;
    private final ITipoConstruccionRepository tipoConstruccionRepository;
    private final IMaterialRepository materialRepository;

    public SolicitudServiceImpl(ISolicitudRepository solicitudRepository,
            ITipoConstruccionRepository tipoConstruccionRepository, IMaterialRepository materialRepository) {
        this.solicitudRepository = solicitudRepository;
        this.tipoConstruccionRepository = tipoConstruccionRepository;
        this.materialRepository = materialRepository;
    }

    @Override
    public List<Solicitud> getAll() {
        return solicitudRepository.findAll();
    }

    @Override
    public Solicitud getOne(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getOne'");
    }

    @Override
    @Transactional
    public Solicitud create(Solicitud rq) {
        System.out.println("\nsolicitud: " + rq);

        var estadosBloqueo = Arrays.asList(Estado.PROGRAMADA, Estado.EN_PROGRESO, Estado.FINALIZADO);
        boolean alreadyExists = solicitudRepository.existsByCoordenadaXAndCoordenadaYAndEstadoIn(
                rq.getCoordenadaX(), rq.getCoordenadaY(), estadosBloqueo);
        if (alreadyExists) {
            throw new CoordenadasExistentesException();
        }

        Long construccionId = rq.getConstruccion() != null ? rq.getConstruccion().getId() : null;
        if (construccionId != null) {
            var requerimientos = tipoConstruccionRepository.findByConstruccionId(construccionId);

            boolean hayFaltaMaterial = requerimientos.stream()
                    .map(TipoConstruccion::getMaterial)
                    .anyMatch(material -> {
                        int requerido = requerimientos.stream()
                                .filter(req -> req.getMaterial().getId().equals(material.getId()))
                                .mapToInt(TipoConstruccion::getCantidad).sum();
                        return material.getCantidad() < requerido;
                    });

            if (hayFaltaMaterial) {
                throw new SinStockMaterialException();
            }

            requerimientos.forEach(req -> materialRepository.actualizarCantidad(
                    req.getMaterial().getId(),
                    req.getMaterial().getCantidad() - req.getCantidad()));
        }

        // Si no viene estado, establecer PROGRAMADA por defecto
        if (rq.getEstado() == null) {
            rq.setEstado(Estado.PROGRAMADA);
        }

        return solicitudRepository.save(rq);
    }

    @Override
    public void delete(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

    @Override
    public Solicitud update(Long id, Solicitud rq) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public Solicitud updateEstado(Long id, Estado nuevoEstado) {
        Solicitud existente = solicitudRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Solicitud no encontrada"));

        if (existente.getEstado() == Estado.PROGRAMADA && nuevoEstado == Estado.EN_PROGRESO) {
            existente.setEstado(Estado.EN_PROGRESO);
        } else if (existente.getEstado() == Estado.EN_PROGRESO && nuevoEstado == Estado.FINALIZADO) {
            existente.setEstado(Estado.FINALIZADO);
        } else {
            throw new IllegalArgumentException("Transición de estado no permitida.");
        }

        return solicitudRepository.save(existente);
    }

}
