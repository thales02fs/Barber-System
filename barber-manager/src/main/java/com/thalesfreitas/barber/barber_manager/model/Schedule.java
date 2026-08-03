package com.thalesfreitas.barber.barber_manager.model;

import com.thalesfreitas.barber.barber_manager.enums.StatusSchedule;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "schedule")
@Getter
@Setter
public class Schedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Many Schedule(PK) for One Client(FK)
    @ManyToOne
    @JoinColumn(name = "client_code", nullable = true)//It can have NULL if the Client didn't register
    private Client client;

    //Many Schedule(FK) for One Barber(PK)
    @ManyToOne
    @JoinColumn(name = "barber_code", nullable = false)
    private Barber barber;

    @ManyToMany
    @JoinTable(
            name = "schedule_care",
            joinColumns = @JoinColumn(name = "schedule_code"),
            inverseJoinColumns = @JoinColumn(name = "care_code")
    )
    private List<Care> cares = new ArrayList<>();

    private String nameAssited;

    @NotNull(message = "Informe a data do agendamento!")
    @FutureOrPresent(message = "Data inválida!")
    @Column(nullable = false)
    private LocalDate date;

    @NotNull(message = "Informe o horário que inicia o agendamento!")
    @Column(nullable = false)
    private LocalTime startTime;

    @NotNull(message = "Informe o horário que finaliza o agendamento!")
    @Column(nullable = false)
    private LocalTime endTime;

    @NotNull(message = "Informe a minutagem!")
    @Column(nullable = false)
    private Integer totalDurationMinutes;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Informe o status!")
    @Column(nullable = false)
    private StatusSchedule statusSchedule;

    @NotNull(message = "Informe o preço!")
    @DecimalMin(value = "0.00", message = "Preço inválido!")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal totalPrice;

    public Schedule(Client client, Barber barber, List<Care> cares, LocalDate date, LocalTime startTime) {
        this.client = client;
        this.barber = barber;
        this.cares = cares;
        this.date = date;
        this.startTime = startTime;
        this.totalDurationMinutes = calculateTotalDuration();
        this.endTime = startTime.plusMinutes(this.totalDurationMinutes);
        this.statusSchedule = StatusSchedule.PENDING;
        this.totalPrice = calculateTotalPrice();
    }

    public Schedule() {
        //Empty
    }

    private BigDecimal calculateTotalPrice() {
        BigDecimal totalPrice = BigDecimal.ZERO;
        for(Care care : this.cares) {
            totalPrice = totalPrice.add(care.getPrice());
        }
        return totalPrice;
    }

    private Integer calculateTotalDuration() {
        int totalMinutes = 0;
        for(Care care : this.cares) {
            totalMinutes += care.getDurationMinutes();
        }
        return totalMinutes;
    }
}