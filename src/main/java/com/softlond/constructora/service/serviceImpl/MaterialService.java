package com.softlond.constructora.service.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;

import com.softlond.constructora.DTO.MaterialRequest;
import com.softlond.constructora.DTO.MaterialResponse;
import com.softlond.constructora.repository.IMaterialRepository;
import com.softlond.constructora.service.IMaterialService;

public class MaterialService implements IMaterialService {

    private final IMaterialRepository materialRepository;

    public MaterialService(IMaterialRepository materialRepository){
        this.materialRepository = materialRepository;
    }

    @Override
    public List<MaterialResponse> getAll() {
        return materialRepository.findAll().stream()
                             .map(m -> {
                                 MaterialResponse response = new MaterialResponse();
                                 try {
                                     BeanUtils.copyProperties(response, m);
                                 } catch (Exception e) {
                                     e.printStackTrace();
                                 }
                                 return response;
                             })
                             .toList();
    }

    @Override
    public MaterialResponse getOne(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getOne'");
    }

    @Override
    public MaterialResponse create(MaterialRequest rq) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'create'");
    }

    @Override
    public void delete(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

}
