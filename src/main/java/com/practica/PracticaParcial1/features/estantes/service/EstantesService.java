package com.practica.PracticaParcial1.features.estantes.service;

import com.practica.PracticaParcial1.features.estantes.dto.EstantesCreateDTO;
import com.practica.PracticaParcial1.features.estantes.dto.EstantesResponse;
import com.practica.PracticaParcial1.features.estantes.dto.EstantesUpdateDTO;
import com.practica.PracticaParcial1.features.estantes.entity.EstantesEntity;
import com.practica.PracticaParcial1.features.estantes.exception.EstanteNotFoundException;
import com.practica.PracticaParcial1.features.estantes.mapper.EstantesMapper;
import com.practica.PracticaParcial1.features.estantes.repository.EstantesRepository;
import com.practica.PracticaParcial1.features.lotes.entity.LotesEntity;
import com.practica.PracticaParcial1.features.lotes.service.LotesService;
import jakarta.transaction.Transactional;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

@Service
public class EstantesService {

    private final EstantesRepository estantesRepository;
    private final EstantesMapper estantesMapper;
    private final LotesService lotesService;

    public EstantesService(EstantesRepository estantesRepository, EstantesMapper estantesMapper, @Lazy LotesService lotesService) {
        this.estantesRepository = estantesRepository;
        this.estantesMapper = estantesMapper;
        this.lotesService = lotesService;
    }

    @Transactional
    public EstantesResponse crear (EstantesCreateDTO dto){
        return toDTOWithCalculatedRisk(estantesRepository.save(estantesMapper.toEntity(dto)));
    }

    @Transactional
    public EstantesResponse actualizar (Integer id, EstantesUpdateDTO dto){
        EstantesEntity entity = getEstanteById(id);
        entity.setCapacidadMaxima(dto.capacidadMaxima());
        entity.setCodigoAlmacen(dto.codigoAlmacen());
        entity.setRiesgoLimite(dto.riesgoLimite());
        return toDTOWithCalculatedRisk(estantesRepository.save(entity));
    }

    @Transactional
    public void eliminar (Integer id){
        estantesRepository.delete(getEstanteById(id));
    }

    @Transactional
    public List<EstantesResponse> listarTododPorRiesgo(){
        return estantesRepository.findAll().stream()
                .map(this::toDTOWithCalculatedRisk)
                .sorted(Comparator.comparingInt(EstantesResponse::riesgoActual))
                .toList();
    }

    public EstantesEntity getEstanteById (Integer id){
        return estantesRepository.findById(id)
                .orElseThrow(()-> new EstanteNotFoundException("Estante no encontrado con id: "+id));
    }

    public int calcularRiesgoActual (Integer estanteId)
    {
        List<LotesEntity> lotes = lotesService.getLotesByEstanteId(estanteId);
        LocalDate hoy = LocalDate.now();
        return lotes.stream()
                .filter(l-> l.getCantidad()>0 && !l.getFechaVencimiento().isBefore(hoy))
                .mapToInt(l->(int) (l.getCantidad()*l.getReactivos().getNivelPeligro()))
                .sum();
    }

    private EstantesResponse toDTOWithCalculatedRisk (EstantesEntity estante){
        Integer riesgo = calcularRiesgoActual(estante.getId());
        return new EstantesResponse(estante.getId(),
                                    estante.getCodigoAlmacen(),
                                    estante.getCapacidadMaxima(),
                                    estante.getRiesgoLimite(),
                                    riesgo);
    }
}
