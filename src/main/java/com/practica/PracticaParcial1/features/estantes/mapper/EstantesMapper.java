package com.practica.PracticaParcial1.features.estantes.mapper;

import ch.qos.logback.core.model.ComponentModel;
import com.practica.PracticaParcial1.features.estantes.dto.EstantesCreateDTO;
import com.practica.PracticaParcial1.features.estantes.dto.EstantesResponse;
import com.practica.PracticaParcial1.features.estantes.dto.EstantesUpdateDTO;
import com.practica.PracticaParcial1.features.estantes.entity.EstantesEntity;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
public interface EstantesMapper {
EstantesResponse toResponse (EstantesEntity entity);
EstantesEntity toEntity(EstantesCreateDTO dto);
EstantesEntity toEntity(EstantesUpdateDTO dto);

}
