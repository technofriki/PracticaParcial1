package com.practica.PracticaParcial1.features.reactivos.service;

import com.practica.PracticaParcial1.features.reactivos.dto.ReactivosRequest;
import com.practica.PracticaParcial1.features.reactivos.dto.ReactivosResponse;

import java.util.List;

public interface ReactivosServiceInterface {
    ReactivosResponse create (ReactivosRequest request);
    ReactivosResponse findById (Long id);
    void delete (Long id);
    ReactivosResponse update(Long id, ReactivosRequest request);
    List<ReactivosResponse> findAll();
    ReactivosResponse getReactivo(String nombre, Long nivelPeligro, Boolean esPercusorQuimico);
}
