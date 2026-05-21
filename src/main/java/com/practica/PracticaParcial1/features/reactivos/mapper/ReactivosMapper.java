package com.practica.PracticaParcial1.features.reactivos.mapper;

import com.practica.PracticaParcial1.features.reactivos.dto.ReactivosCreateDTO;
import com.practica.PracticaParcial1.features.reactivos.dto.ReactivosResponse;
import com.practica.PracticaParcial1.features.reactivos.dto.ReactivosUpdateDTO;
import com.practica.PracticaParcial1.features.reactivos.entity.ReactivosEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ReactivosMapper {
    ReactivosEntity toEntity (ReactivosCreateDTO dto);
    ReactivosResponse toEntity (ReactivosUpdateDTO dto);
    ReactivosResponse toResponse (ReactivosEntity entity);


}
