package com.thalesfreitas.barber.barber_manager.controller.rest;

import com.thalesfreitas.barber.barber_manager.model.Barber;
import com.thalesfreitas.barber.barber_manager.service.BarberService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/barbers")
public class BarberController {
    @Autowired
    private BarberService barberService;

    @GetMapping
    public List<Barber> findAll() { return barberService.findAll(); }

    @PostMapping
    public Barber save(@RequestBody @Valid Barber barber) { return barberService.save(barber); }

    @PutMapping("/{id}")
    public Barber update(@PathVariable Long id, @RequestBody @Valid Barber barber) { return barberService.update(id, barber); }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) { barberService.deleteById(id); }
}