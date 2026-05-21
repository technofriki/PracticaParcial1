package com.practica.PracticaParcial1.features.lotes.exception;

public class LoteNotFoundException extends RuntimeException {
    public LoteNotFoundException(String message) {
        super(message);
    }
}
