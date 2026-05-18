package com.practica.PracticaParcial1.features.lotes.entity;

import com.practica.PracticaParcial1.features.estantes.entity.EstantesEntity;
import com.practica.PracticaParcial1.features.reactivos.entity.ReactivosEntity;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "lotes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LotesEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "nro_lote",nullable = false, length = 50)
    private String numeroLote;

    @NotNull
    @Column(name = "fecha_recepcion", nullable = false)
    private LocalDate fechaRecepcion;

    @NotNull
    @Column(name = "fecha_vencimiento", nullable = false)
    private LocalDate fechaVencimiento;

    @NotNull
    @Column(name = "cantidad_kg", nullable = false)
    private Double cantidad;

    @Valid
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_reactivo")
    private ReactivosEntity reactivos;

    @Valid
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estante")
    private EstantesEntity estantes;
}
