package com.thalesfreitas.barber.barber_manager.repository;

import com.thalesfreitas.barber.barber_manager.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}