package com.thalesfreitas.barber.barber_manager.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.br.CPF;

import java.time.LocalDate;

@Entity
@Table(name = "client")
@Getter
@Setter
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Informe o nome!")
    @Column(nullable = false, length = 100)
    private String name;

    @Pattern(regexp = "\\(\\d{2}\\)\\d{5}-\\d{4}", message = "Telefone inválido!")
    @Column(length = 14, unique = true)
    private String phone;

    @Email(message = "E-mail inválido!")
    @Column(unique = true)
    private String email;

    @Column(nullable = true)
    private LocalDate birthDate;

    //Register Date will insert automatically, but won't update
    @Setter(AccessLevel.NONE)
    @PastOrPresent(message = "Data inválida!")
    @Column(nullable = false, updatable = false)
    private LocalDate registerDate;
    @PrePersist
    public void prePersist() { this.registerDate = LocalDate.now(); }

    public Client(String name, String phone, String email, LocalDate birthDate) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.birthDate = birthDate;
    }

    public Client() {
        //Empty
    }
}