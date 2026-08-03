package com.thalesfreitas.barber.barber_manager.repository;

import com.thalesfreitas.barber.barber_manager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByCpf(String cpf);
}