package com.thalesfreitas.barber.barber_manager.repository;

import com.thalesfreitas.barber.barber_manager.model.Barber;
import com.thalesfreitas.barber.barber_manager.model.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    List<Schedule> findByBarberAndDate(Barber barber, LocalDate date);
}