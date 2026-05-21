package com.practica.PracticaParcial1.features.lotes.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record LotesCreateDTO(
        @NotBlank String numeroLote,
        @NotNull LocalDate fechaRecepcion,
        @NotNull LocalDate fechaVencimiento,
        @NotNull @Positive Double cantidadKg,
        @NotNull Integer idReactivo,
        @NotNull Integer idEstante
        ) {
}
