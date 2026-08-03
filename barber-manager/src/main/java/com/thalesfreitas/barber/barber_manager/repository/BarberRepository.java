package com.thalesfreitas.barber.barber_manager.repository;

import com.thalesfreitas.barber.barber_manager.model.Barber;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BarberRepository extends JpaRepository<Barber, Long> {
}