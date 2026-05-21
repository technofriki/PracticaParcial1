package com.practica.PracticaParcial1.features.lotes.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDate;

public record LotesUpdateDTO(
        @NotBlank String numeroLote,
        @NotNull LocalDate fechaVencimiento,
        @NotNull @PositiveOrZero Double cantidad,
        @NotNull Integer idEstante

        ) {
}
