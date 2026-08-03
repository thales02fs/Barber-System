package com.thalesfreitas.barber.barber_manager.controller.rest;

import com.thalesfreitas.barber.barber_manager.model.Care;
import com.thalesfreitas.barber.barber_manager.service.CareService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cares")
public class CareController {
    @Autowired
    private CareService careService;

    @GetMapping
    public List<Care> findAll() { return careService.findAll(); }

    @PostMapping
    public Care save(@RequestBody @Valid Care care) { return careService.save(care); }

    @PutMapping("/{id}")
    public Care update(@PathVariable Long id, @RequestBody @Valid Care care) { return careService.update(id, care); }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) { careService.deleteById(id); }
}