package com.practica.PracticaParcial1.features.lotes.dto;

import java.time.LocalDate;

public record LotesResponse(
        Integer id,
        String numeroLote,
        LocalDate fechaRecepcion,
        LocalDate fechaVencimiento,
        Double cantidad,
        Integer idReactivo,
        Integer idEstante
) {
}
