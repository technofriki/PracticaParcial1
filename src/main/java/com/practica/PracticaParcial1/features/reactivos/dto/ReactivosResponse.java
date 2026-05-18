package com.practica.PracticaParcial1.features.reactivos.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReactivosResponse {
    private String nombre;
    private Long nivelPeligro;
    private Boolean esPercusorQuimico;
    private Boolean activo;
}
