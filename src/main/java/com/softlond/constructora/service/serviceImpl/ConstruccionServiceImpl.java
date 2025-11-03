package com.softlond.constructora.service.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.softlond.constructora.exception.ConstruccionAlreadyExistsException;
import com.softlond.constructora.exception.ConstruccionNotFound;
import com.softlond.constructora.model.Construccion;
import com.softlond.constructora.repository.IConstruccionRepository;
import com.softlond.constructora.service.IConstruccionService;

@Service
public class ConstruccionServiceImpl implements IConstruccionService {

    private final IConstruccionRepository construccionRepository;

    public ConstruccionServiceImpl(IConstruccionRepository construccionRepository) {
        this.construccionRepository = construccionRepository;
    }

    @Override
    public List<Construccion> getAll() {
        return construccionRepository.findAll();
    }

    @Override
    public Construccion getOne(Long id) {
        return construccionRepository.findById(id)
                .orElseThrow(() -> new ConstruccionNotFound(id));
    }

    @Override
    public Construccion create(Construccion rq) {
        if (construccionRepository.existsByTipo(rq.getTipo())) {
        throw new ConstruccionAlreadyExistsException(rq.getTipo());
        }
        return construccionRepository.save(rq);
    }

    @Override
    public void delete(Long id) {
        construccionRepository.deleteById(id);
    }

    @Override
    public Construccion update(Long id, Construccion rq) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

}
