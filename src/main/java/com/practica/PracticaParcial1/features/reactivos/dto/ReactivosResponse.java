package com.practica.PracticaParcial1.features.reactivos.dto;

public record ReactivosResponse(
        String nombre,
        Integer nivelPeligro,
        Boolean esPercusorQuimico,
        Boolean activo) { }
