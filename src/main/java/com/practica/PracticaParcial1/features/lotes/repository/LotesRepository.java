package com.practica.PracticaParcial1.features.lotes.repository;

import com.practica.PracticaParcial1.features.lotes.entity.LotesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface LotesRepository extends JpaRepository<LotesEntity, Integer> {

        List<LotesEntity> findByEstante(Integer estanteId);
        Boolean existByReactivoAndFechaVencimientoGreaterThanEqualAndCantidadKgGreaterThan(Integer idReactivo, LocalDate fecha, Double cantidadKg);
}
