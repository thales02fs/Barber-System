package com.thalesfreitas.barber.barber_manager.controller.rest;

import com.thalesfreitas.barber.barber_manager.model.Schedule;
import com.thalesfreitas.barber.barber_manager.service.ScheduleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/schedules")
public class ScheduleController {
    @Autowired
    private ScheduleService scheduleService;

    @GetMapping
    public List<Schedule> findAll() { return scheduleService.findAll(); }

    @PostMapping
    public Schedule save(@RequestBody @Valid Schedule schedule) { return scheduleService.save(schedule); }

    @PutMapping("/{id}")
    public Schedule update(@PathVariable Long id, @RequestBody @Valid Schedule schedule) { return scheduleService.update(id, schedule); }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) { scheduleService.deleteById(id); }
}