package com.thalesfreitas.barber.barber_manager.service;

import com.thalesfreitas.barber.barber_manager.model.Barber;
import com.thalesfreitas.barber.barber_manager.repository.BarberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BarberService {
    @Autowired
    private BarberRepository barberRepository;

    public List<Barber> findAll() { return barberRepository.findAll(); }

    public Barber save(Barber barber) { return barberRepository.save(barber); }

    public Barber update(Long id, Barber barber) {
        if(barberRepository.existsById(id)) {
            barber.setId(id);
            return barberRepository.save(barber);
        }
        throw new RuntimeException("Barbeiro não encontrado!");
    }

    public void deleteById(Long id) { barberRepository.deleteById(id); }
}