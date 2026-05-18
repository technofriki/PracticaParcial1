package com.practica.PracticaParcial1.features.estantes.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(name = "estantes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EstantesEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "codigo_almacen", nullable = false, length = 50)
    private String codigoAlmacen;

    @NotNull
    @Column(name = "capacidad_max_kg", nullable = false)
    private Double capacidadMaxima;

    @NotNull
    @Column(name = "riesgo_limite", nullable = false)
    private Long riesgoLimite;
}
