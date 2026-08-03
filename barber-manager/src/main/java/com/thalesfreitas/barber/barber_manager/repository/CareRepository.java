package com.thalesfreitas.barber.barber_manager.repository;

import com.thalesfreitas.barber.barber_manager.model.Care;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CareRepository extends JpaRepository<Care, Long> {
}