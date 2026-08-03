package com.thalesfreitas.barber.barber_manager.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.thalesfreitas.barber.barber_manager.enums.StatusBarber;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.br.CPF;

@Entity
@Table(name = "barber")
@Getter
@Setter
public class Barber {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String imageUrl;

    @NotBlank(message = "Informe o CPF!")
    @CPF(message = "CPF inválido!")
    @Column(unique = true, nullable = false, length = 14)
    private String cpf;

    @NotBlank(message = "Nome inválido!")
    @Column(nullable = false, length = 100)
    private String name;

    @NotNull(message = "Informe o salário!")
    @DecimalMin(value = "0.00", message = "Salário inválido!")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal salary;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Informe o status!")
    @Column(nullable = false)
    private StatusBarber statusBarber;

    @NotNull(message = "Informe a data de admissão!")
    @PastOrPresent(message = "Data inválida!")
    @Column(nullable = false)
    private LocalDate admissionDate;

    @PastOrPresent(message = "Data de demissão inválida!")
    private LocalDate firedDate;

    @Pattern(regexp = "\\(\\d{2}\\)\\d{5}-\\d{4}", message = "Telefone inválido!")
    @Column(unique = true, length = 14)
    private String phone;

    @NotBlank(message = "Informe o e-mail!")
    @Email(message = "E-mail inválido!")
    @Column(unique = true, nullable = false, length = 150)
    private String email;

    @NotBlank(message = "Informe o endereço!")
    @Column(nullable = false, length = 255)
    private String address;

    public Barber(String imageUrl, String cpf, String name, BigDecimal salary, LocalDate admissionDate, String phone, String email, String adress) {
        this.imageUrl = imageUrl;
        this.cpf = cpf;
        this.name = name;
        this.salary = salary;
        this.statusBarber = StatusBarber.ACTIVE;
        this.admissionDate = admissionDate;
        this.phone = phone;
        this.email = email;
        this.address = adress;
    }

    public Barber() {
        //Empty
    }
}