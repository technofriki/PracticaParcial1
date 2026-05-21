package com.practica.PracticaParcial1.features.reactivos.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

public record ReactivosCreateDTO (

        @NotBlank String nombre,
        @NotNull @Positive Integer nivelPeligro,
        @NotNull Boolean esPercusorQuimico){}