package com.practica.PracticaParcial1.features.reactivos.dto;

import com.practica.PracticaParcial1.features.reactivos.entity.ReactivosEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReactivosRequest {

    @NotBlank(message = "Pone un nombre muerto")
    @Size(min = 1, max = 50)
    private String nombre;

    @NotNull
    @Positive
    private Long nivelPeligro;

    @NotNull
    private Boolean esPercusorQuimico;

    @NotNull
    private Boolean activo;
}
