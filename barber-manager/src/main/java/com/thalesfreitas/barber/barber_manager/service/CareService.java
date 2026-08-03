package com.thalesfreitas.barber.barber_manager.service;

import com.thalesfreitas.barber.barber_manager.model.Care;
import com.thalesfreitas.barber.barber_manager.repository.CareRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CareService {
    @Autowired
    private CareRepository careRepository;

    public List<Care> findAll() {
        return careRepository.findAll();
    }

    public Care save(Care care) {
        if(care.getImageUrl() == null || care.getImageUrl().isBlank()) {
            care.setImageUrl("/uploads/care/default.png");
        }
        return careRepository.save(care);
    }

    public Care update(Long id, Care care) {
        if(careRepository.existsById(id)) {
            care.setId(id);
            return careRepository.save(care);
        }
        throw new RuntimeException("Serviço não encontrado!");
    }

    public void deleteById(Long id) {
        careRepository.deleteById(id);
    }
}