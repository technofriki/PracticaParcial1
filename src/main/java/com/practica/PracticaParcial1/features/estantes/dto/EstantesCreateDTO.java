package com.practica.PracticaParcial1.features.estantes.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record EstantesCreateDTO(
        @NotBlank String codigoAlmacen,
        @NotNull @Positive Double capacidadMaxima,
        @NotNull @PositiveOrZero Integer riesgoLimite
) {
}
