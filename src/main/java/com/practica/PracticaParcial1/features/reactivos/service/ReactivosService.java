package com.practica.PracticaParcial1.features.reactivos.service;

import com.practica.PracticaParcial1.features.lotes.service.LotesService;
import com.practica.PracticaParcial1.features.reactivos.dto.ReactivosCreateDTO;
import com.practica.PracticaParcial1.features.reactivos.dto.ReactivosResponse;
import com.practica.PracticaParcial1.features.reactivos.dto.ReactivosUpdateDTO;
import com.practica.PracticaParcial1.features.reactivos.entity.ReactivosEntity;
import com.practica.PracticaParcial1.features.reactivos.exception.ReactivoConLotesActivosException;
import com.practica.PracticaParcial1.features.reactivos.exception.ReactivoNotFoundException;
import com.practica.PracticaParcial1.features.reactivos.mapper.ReactivosMapper;
import com.practica.PracticaParcial1.features.reactivos.repository.ReactivosRepository;
import jakarta.transaction.Transactional;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReactivosService {

    private final ReactivosRepository reactivosRepository;
    private final ReactivosMapper reactivosMapper;
    private final LotesService lotesService;

    public ReactivosService(ReactivosRepository reactivosRepository, ReactivosMapper reactivosMapper, @Lazy LotesService lotesService) {
        this.reactivosRepository = reactivosRepository;
        this.reactivosMapper = reactivosMapper;
        this.lotesService = lotesService;
    }

    @Transactional
    public ReactivosResponse crear (ReactivosCreateDTO dto) {
        ReactivosEntity entity = reactivosMapper.toEntity(dto);
        entity.setActivo(true);
        return reactivosMapper.toResponse(reactivosRepository.save(entity));
    }

    @Transactional
    public ReactivosResponse actualizar (Integer id, ReactivosUpdateDTO dto) {
        ReactivosEntity entity = getReactivosById(id);
        entity.setNombre(dto.nombre());
        entity.setNivelPeligro(dto.nivelPeligro());
        entity.setEsPercusorQuimico(dto.esPercusorQuimico());
        entity.setActivo(dto.activo());
        return reactivosMapper.toResponse(reactivosRepository.save(entity));
    }

    @Transactional
    public void eliminar (Integer id) {
        ReactivosEntity entity = getReactivosById(id);
        if (lotesService.tieneLotesActivos(id))
        {
            throw new ReactivoConLotesActivosException("El reactivo con ID " + id + "no puede eliminarse porque posee lotes activos. ");
        }
        entity.setActivo(false);
        reactivosRepository.save(entity);/// preguntar que pasa aca
    }

    @Transactional
    public List<ReactivosResponse> filtrarReactivos(String nombre, Integer nivelPeligro, Boolean esPercusorQuimico) {

        return reactivosRepository.findAll().stream()
                .filter(r-> nombre == null || nombre.isBlank() || r.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                .filter(r-> nivelPeligro == null || r.getNivelPeligro().equals(nivelPeligro))
                .filter(r-> esPercusorQuimico == null || r.getEsPercusorQuimico().equals(esPercusorQuimico))
                .map(reactivosMapper::toResponse)
                .toList();

    }

    public ReactivosEntity getReactivosById(Integer id) {
        return reactivosRepository.findById(id)
                .orElseThrow(()-> new ReactivoNotFoundException("Reactivo no encontrado con ID: "+id));
    }
}
