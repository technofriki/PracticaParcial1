package com.practica.PracticaParcial1.features.lotes.mapper;

import com.practica.PracticaParcial1.features.lotes.dto.LotesResponse;
import com.practica.PracticaParcial1.features.lotes.entity.LotesEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface LotesMapper {
    @Mapping(source = "reactivos.id", target = "idReactivo")
    @Mapping(source = "estantes.id", target = "idEstante")
    LotesResponse toResponse(LotesEntity entity);
    ///porque no necesito un mapper de request a entity?

}
