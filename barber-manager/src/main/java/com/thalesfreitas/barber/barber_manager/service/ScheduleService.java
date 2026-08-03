package com.thalesfreitas.barber.barber_manager.service;

import com.thalesfreitas.barber.barber_manager.model.Schedule;
import com.thalesfreitas.barber.barber_manager.repository.ScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScheduleService {
    @Autowired
    private ScheduleRepository scheduleRepository;

    public List<Schedule> findAll() { return scheduleRepository.findAll(); }

    public Schedule save(Schedule schedule) {
        validateScheduleConflict(schedule, null);
        return scheduleRepository.save(schedule);
    }

    public Schedule update(Long id, Schedule schedule) {
        if(scheduleRepository.existsById(id)) {
            validateScheduleConflict(schedule, id);
            schedule.setId(id);
            return scheduleRepository.save(schedule);
        }
        throw new RuntimeException("Agendamento não encontrado!");
    }

    public void deleteById(Long id) { scheduleRepository.deleteById(id); }

    //======================================
    //Method for Barber Date Time Validation
    //======================================
    private void validateScheduleConflict(Schedule schedule, Long id) {
        List<Schedule> schedules = scheduleRepository.findByBarberAndDate(schedule.getBarber(), schedule.getDate());
        for(Schedule existing : schedules) {
            if(!existing.getId().equals(id) && schedule.getStartTime().isBefore(existing.getEndTime()) && schedule.getEndTime().isAfter(existing.getStartTime())) {
                throw new RuntimeException("Barbeiro ocupado nesta data e horário!");
            }
        }
    }
}