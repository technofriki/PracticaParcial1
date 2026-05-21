package com.practica.PracticaParcial1.features.estantes.dto;

public record EstantesResponse(
        Integer id,
        String codigoAlmacen,
        Double capacidadMaxima,
        Integer riesgoLimite,
        Integer riesgoActual ) {
}
