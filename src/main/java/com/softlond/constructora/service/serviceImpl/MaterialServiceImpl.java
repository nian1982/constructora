package com.softlond.constructora.service.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.softlond.constructora.DTO.MaterialResponse;
import com.softlond.constructora.exception.MaterialAlreadyExistsException;
import com.softlond.constructora.exception.MaterialNotFoundException;
import com.softlond.constructora.model.Material;
import com.softlond.constructora.repository.IMaterialRepository;
import com.softlond.constructora.service.IMaterialService;

@Service
public class MaterialServiceImpl implements IMaterialService {

    private final IMaterialRepository materialRepository;

    public MaterialServiceImpl(IMaterialRepository materialRepository) {
        this.materialRepository = materialRepository;
    }

    @Override
    public List<MaterialResponse> getAll() {
        return materialRepository.findAll().stream()
                .map(m -> new MaterialResponse(m.getId(), m.getNombre(), m.getCantidad()))
                .toList();
    }

    @Override
    public MaterialResponse getOne(Long id) {
        return materialRepository.findById(id)
                .map(m -> new MaterialResponse(m.getId(), m.getNombre(), m.getCantidad()))
                .orElseThrow(() -> new MaterialNotFoundException(id));
    }

    @Override
    public MaterialResponse create(Material rq) {
        Material newMaterial = materialRepository.save(rq);
        if (materialRepository.existsByNombre(rq.getNombre())) {
            throw new MaterialAlreadyExistsException(rq.getNombre());
        }
        return new MaterialResponse(newMaterial.getId(), newMaterial.getNombre(),
                newMaterial.getCantidad());
    }

    @Override
    public void delete(Long id) {
        materialRepository.deleteById(id);
    }

    @Override
    public MaterialResponse update(Long id, Material rq) {
        Material existingMaterial = materialRepository.findById(id)
                .orElseThrow(() -> new MaterialNotFoundException(id));

        existingMaterial.setNombre(rq.getNombre());
        existingMaterial.setCantidad(rq.getCantidad());

        Material updatedMaterial = materialRepository.save(existingMaterial);

        return new MaterialResponse(updatedMaterial.getId(), updatedMaterial.getNombre(),
                updatedMaterial.getCantidad());
    }

}
