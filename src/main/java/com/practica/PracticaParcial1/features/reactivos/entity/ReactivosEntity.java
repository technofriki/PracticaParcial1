package com.practica.PracticaParcial1.features.reactivos.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Entity
@Table(name = "reactivos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReactivosEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "nombre", nullable = false, length = 50, unique = true)
    private String nombre;

    @NotNull
    @Positive
    @Column(name = "nivel_peligro", nullable = false, length = 50)
    private Long nivelPeligro;

    @NotNull
    @Column(name = "es_percusor_quimico", nullable = false)
    private Boolean esPercusorQuimico;

    @NotNull
    @Column(name = "activo", nullable = false)
    private Boolean activo;
}
