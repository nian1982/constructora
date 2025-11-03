package com.softlond.constructora.service.serviceImpl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.softlond.constructora.DTO.TCConstruccionResponse;
import com.softlond.constructora.DTO.TCMaterialResponse;
import com.softlond.constructora.DTO.TipoConstruccionRequest;
import com.softlond.constructora.DTO.TipoConstruccionResponse;
import com.softlond.constructora.exception.ConstruccionNotFound;
import com.softlond.constructora.exception.MaterialNotFoundException;
import com.softlond.constructora.model.Construccion;
import com.softlond.constructora.model.Material;
import com.softlond.constructora.model.TipoConstruccion;
import com.softlond.constructora.repository.IConstruccionRepository;
import com.softlond.constructora.repository.IMaterialRepository;
import com.softlond.constructora.repository.ITipoConstruccionRepository;
import com.softlond.constructora.service.IConstruccionService;
import com.softlond.constructora.service.IMaterialService;
import com.softlond.constructora.service.ITipoConstruccionService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
public class TipoConstruccionServiceImpl implements ITipoConstruccionService {

    private final ITipoConstruccionRepository tipoConstruccionRepository;
    private final IConstruccionRepository construccionRepository;
    private final IMaterialRepository materialRepository;
    private final IMaterialService materialService;
    private final IConstruccionService construccionService;

    public TipoConstruccionServiceImpl(
            ITipoConstruccionRepository tipoConstruccionRepository,
            IMaterialRepository materialRepository,
            IConstruccionRepository construccionRepository,
            IMaterialService materialService,
            IConstruccionService construccionService) {
        this.tipoConstruccionRepository = tipoConstruccionRepository;
        this.materialRepository = materialRepository;
        this.construccionRepository = construccionRepository;
        this.materialService = materialService;
        this.construccionService = construccionService;
    }

    @Override
    public List<TipoConstruccionResponse> getAll() {
        List<TipoConstruccion> tipoConstrucciones = tipoConstruccionRepository.findAll();
        System.out.println(tipoConstrucciones);
        List<TipoConstruccionResponse> TipoConstruccionResponses = tipoConstrucciones.stream()
                .map(tipoConstruccion -> {
                    TCConstruccionResponse construccionResponse = new TCConstruccionResponse(
                            tipoConstruccion.getConstruccion().getId(),
                            tipoConstruccion.getConstruccion().getTipo());
                    TCMaterialResponse materialResponse = new TCMaterialResponse(
                            tipoConstruccion.getMaterial().getId(),
                            tipoConstruccion.getMaterial().getNombre());
                    // Long construccionId = tipoConstruccion.getConstruccion().getId();
                    // Long materialId = tipoConstruccion.getMaterial().getId();

                    return new TipoConstruccionResponse(
                            tipoConstruccion.getId(),
                            tipoConstruccion.getCantidad(),
                            construccionResponse,
                            materialResponse);
                })
                .toList();

        return TipoConstruccionResponses;
    }

    @Override
    public TipoConstruccionResponse getOne(Long id) {
        return tipoConstruccionRepository.findById(id)
                .map(t -> {
                    TCConstruccionResponse construccionResponse = new TCConstruccionResponse(
                            t.getConstruccion().getId(),
                            t.getConstruccion().getTipo());
                    TCMaterialResponse materialResponse = new TCMaterialResponse(
                            t.getMaterial().getId(),
                            t.getMaterial().getNombre());
                    return new TipoConstruccionResponse(
                            t.getId(),
                            t.getCantidad(),
                            construccionResponse,
                            materialResponse);
                })
                .orElseThrow(() -> new RuntimeException("TipoConstruccion no encontrado con id: " + id));
    }

    @Override
    public void delete(Long id) {
        tipoConstruccionRepository.deleteById(id);
    }

    @Override
    @Transactional
    public TipoConstruccionResponse create(TipoConstruccionRequest rq) {
        Material material = materialRepository.findById(rq.materialId())
                .orElseThrow(() -> new MaterialNotFoundException(rq.materialId()));

        if (rq.cantidadMaterial() > material.getCantidad()) {
            throw new IllegalArgumentException("La cantidad solicitada excede la cantidad disponible.");
        }

        Construccion construccion = construccionRepository.findById(rq.construccionId())
                .orElseThrow(() -> new ConstruccionNotFound(rq.construccionId()));

        int nuevaCantidad = material.getCantidad() - rq.cantidadMaterial();
        material.setCantidad(nuevaCantidad);

        materialRepository.save(material);

        TipoConstruccion tipoConstruccion = new TipoConstruccion();
        tipoConstruccion.setCantidad(rq.cantidadMaterial());
        tipoConstruccion.setMaterial(material);
        tipoConstruccion.setConstruccion(construccion);

        tipoConstruccionRepository.save(tipoConstruccion);

        TipoConstruccionResponse response = new TipoConstruccionResponse(
                tipoConstruccion.getId(),
                tipoConstruccion.getCantidad(),
                new TCConstruccionResponse(
                        tipoConstruccion.getConstruccion().getId(),
                        tipoConstruccion.getConstruccion().getTipo()),
                new TCMaterialResponse(
                        tipoConstruccion.getMaterial().getId(),
                        tipoConstruccion.getMaterial().getNombre()));

        System.out.println("Material actualizado: " + material.getNombre() + " => Cantidad: " + material.getCantidad());

        return response;
    }

    @Override
    public TipoConstruccionResponse update(Long id, TipoConstruccionRequest rq) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

}
