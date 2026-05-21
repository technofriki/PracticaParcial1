package com.practica.PracticaParcial1.features.estantes.repository;

import com.practica.PracticaParcial1.features.estantes.entity.EstantesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstantesRepository extends JpaRepository<EstantesEntity, Integer> {
}
