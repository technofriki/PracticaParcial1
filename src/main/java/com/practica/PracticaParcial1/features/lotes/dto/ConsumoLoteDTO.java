package com.practica.PracticaParcial1.features.lotes.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ConsumoLoteDTO(
        @NotNull @Positive Double cantidadAExtraer
) {
}
