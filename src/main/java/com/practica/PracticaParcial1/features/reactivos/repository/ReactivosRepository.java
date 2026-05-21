package com.practica.PracticaParcial1.features.reactivos.repository;

import com.practica.PracticaParcial1.features.reactivos.entity.ReactivosEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ReactivosRepository extends JpaRepository<ReactivosEntity, Integer> {

}
