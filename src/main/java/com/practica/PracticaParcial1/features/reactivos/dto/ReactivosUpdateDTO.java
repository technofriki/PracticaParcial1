package com.practica.PracticaParcial1.features.reactivos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ReactivosUpdateDTO(
        @NotBlank String nombre,
        @NotNull @Positive Integer nivelPeligro,
        @NotNull Boolean esPercusorQuimico,
        @NotNull Boolean activo) {
}
