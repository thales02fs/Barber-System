package com.thalesfreitas.barber.barber_manager.dto;

import com.thalesfreitas.barber.barber_manager.enums.UserRole;

public record RegisterDTO(String email, String cpf, String name, String password, UserRole role) {
}