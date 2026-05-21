package com.practica.PracticaParcial1.features.reactivos.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Entity
@Table(name = "reactivos")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ReactivosEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nombre;

    @Positive
    @Column(name = "nivel_peligro", nullable = false)
    private Integer nivelPeligro;

    @Column(name = "es_percusor_quimico", nullable = false)
    private Boolean esPercusorQuimico;

    @Column(nullable = false)
    private Boolean activo;
}
