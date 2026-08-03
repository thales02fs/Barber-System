package com.thalesfreitas.barber.barber_manager.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "care")//The word "service" is reserved in SGBDs
@Getter
@Setter
public class Care {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String imageUrl;

    @NotBlank(message = "Informe o nome!")
    @Column(unique = true, nullable = false, length = 30)
    private String name;

    @NotBlank(message = "Informe a descrição!")
    @Column(nullable = false, length = 255)
    private String description;

    @NotNull(message = "Informe o preço!")
    @DecimalMin(value = "0.00", message = "Preço inválido!")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @NotNull(message = "Informe a duração!")
    @Min(value = 1, message = "Duração inválida!")
    @Column(nullable = false)
    private Integer durationMinutes;

    @Column(nullable = false)
    private Boolean active;

    @ManyToMany(mappedBy = "cares")
    @JsonIgnore
    private List<Schedule> schedules = new ArrayList<>();

    public Care(String imageUrl, String name, String description, BigDecimal price, Integer durationMinutes) {
        this.imageUrl = imageUrl;
        this.name = name;
        this.description = description;
        this.price = price;
        this.durationMinutes = durationMinutes;
        this.active = true;
    }

    public Care() {
        //Empty
    }
}