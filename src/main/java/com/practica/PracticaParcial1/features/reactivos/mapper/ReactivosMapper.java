package com.practica.PracticaParcial1.features.reactivos.mapper;

import com.practica.PracticaParcial1.features.reactivos.dto.ReactivosRequest;
import com.practica.PracticaParcial1.features.reactivos.dto.ReactivosResponse;
import com.practica.PracticaParcial1.features.reactivos.entity.ReactivosEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ReactivosMapper {
    ReactivosEntity toEntity (ReactivosRequest request);

    ReactivosResponse toResponse (ReactivosEntity entity);

    List<ReactivosResponse> toResponseList (List<ReactivosEntity> list);
    void update (@MappingTarget ReactivosEntity entity,  ReactivosRequest request);

}
