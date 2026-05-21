package com.practica.PracticaParcial1.features.lotes.service;

import com.practica.PracticaParcial1.features.estantes.entity.EstantesEntity;
import com.practica.PracticaParcial1.features.estantes.exception.RiesgoMaximoExcedidoException;
import com.practica.PracticaParcial1.features.estantes.exception.SectorInvalidoParaPrecursorException;
import com.practica.PracticaParcial1.features.estantes.service.EstantesService;
import com.practica.PracticaParcial1.features.lotes.dto.ConsumoLoteDTO;
import com.practica.PracticaParcial1.features.lotes.dto.LotesCreateDTO;
import com.practica.PracticaParcial1.features.lotes.dto.LotesResponse;
import com.practica.PracticaParcial1.features.lotes.dto.LotesUpdateDTO;
import com.practica.PracticaParcial1.features.lotes.entity.LotesEntity;
import com.practica.PracticaParcial1.features.lotes.exception.CantidadInvalidaException;
import com.practica.PracticaParcial1.features.lotes.exception.FechaRecepcionInvalidaException;
import com.practica.PracticaParcial1.features.lotes.exception.FechaVencimientoInvalidaException;
import com.practica.PracticaParcial1.features.lotes.exception.LoteNotFoundException;
import com.practica.PracticaParcial1.features.lotes.mapper.LotesMapper;
import com.practica.PracticaParcial1.features.lotes.repository.LotesRepository;
import com.practica.PracticaParcial1.features.reactivos.entity.ReactivosEntity;
import com.practica.PracticaParcial1.features.reactivos.exception.ReactivoInactivoException;
import com.practica.PracticaParcial1.features.reactivos.service.ReactivosService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LotesService {

    private final LotesRepository lotesRepository;
    private final LotesMapper lotesMapper;
    private final ReactivosService reactivosService;
    private final EstantesService estantesService;


    @Transactional
    public LotesResponse crear(LotesCreateDTO dto){
        ReactivosEntity reactivo = reactivosService.getReactivosById(dto.idReactivo());
        EstantesEntity estante = estantesService.getEstanteById(dto.idEstante());

        if(Boolean.FALSE.equals(reactivo.getActivo())){
            throw new ReactivoInactivoException("No se puede crear un lote para el reactivo con ID " + reactivo.getId() + "porque esta inactivo");
        }

        if(dto.fechaRecepcion().isBefore(LocalDate.now())){
            throw new FechaRecepcionInvalidaException("La fecha de recepcion no puede ser anterior a la fecha actual");
        }

        if(dto.fechaVencimiento().isAfter(LocalDate.now().plusMonths(6))){
            throw new FechaVencimientoInvalidaException("La fecha de vencimiento debe ser al menos 6 meses desde hoy");
        }

        if(Boolean.TRUE.equals(reactivo.getEsPercusorQuimico()) && !"SEC-01".equals(estante.getCodigoAlmacen())){
            throw new SectorInvalidoParaPrecursorException("Los precursores quimicos solo pueden ir en el almacen SEC-01");
        }

        int riesgoAportado = (int) (dto.cantidadKg()*reactivo.getNivelPeligro());
        int riesgoActual = estantesService.calcularRiesgoActual(estante.getId());

        if((riesgoActual + riesgoAportado)> estante.getRiesgoLimite()){
            throw new RiesgoMaximoExcedidoException("Operacion rechazada: Supera el riesgo limite del estante");
        }

        LotesEntity lote = LotesEntity.builder()
                .numeroLote(dto.numeroLote())
                .fechaRecepcion(dto.fechaRecepcion())
                .fechaVencimiento(dto.fechaVencimiento())
                .cantidad(dto.cantidadKg())
                .reactivos(reactivo)
                .estantes(estante)
                .build();
        return lotesMapper.toResponse(lotesRepository.save(lote));
    }

    @Transactional
    public LotesResponse actualizar(Integer id, LotesUpdateDTO dto){
        LotesEntity entity = lotesRepository.findById(id)
                .orElseThrow(()-> new LoteNotFoundException("Lote no encontrado con ID: "+id));

        EstantesEntity estante = estantesService.getEstanteById(dto.idEstante());

        // Validar vencimiento
        if (dto.fechaVencimiento().isBefore(LocalDate.now().plusMonths(6))) {
            throw new FechaVencimientoInvalidaException("La fecha de vencimiento debe ser como minimo 6 meses a partir de la fecha");
        }

        //Calcular el riesgo del estante destino, excluyendo la contribucion actual de este lote
        int riesgoSinEsteLote = estantesService.calcularRiesgoActual(estante.getId()) - (int) (entity.getCantidad()*entity.getReactivos().getNivelPeligro());
        int riesgoNuevo = (int) (dto.cantidad()*entity.getReactivos().getNivelPeligro());

        if((riesgoSinEsteLote + riesgoNuevo)> estante.getRiesgoLimite()){
            throw new RiesgoMaximoExcedidoException("Operacion rechazada: Supera el riesgo limite del estante");
        }

        entity.setNumeroLote(dto.numeroLote());
        entity.setFechaVencimiento(dto.fechaVencimiento());
        entity.setCantidad(dto.cantidad());
        entity.setEstantes(estante);
        return lotesMapper.toResponse(lotesRepository.save(entity));
    }

    @Transactional
    public LotesResponse consumir(Integer id, ConsumoLoteDTO dto){
        LotesEntity lote = lotesRepository.findById(id)
                .orElseThrow(()-> new LoteNotFoundException("Lote no encontrado con ID: "+id));
        if (dto.cantidadAExtraer()>lote.getCantidad()){
            throw new CantidadInvalidaException("La cantidad a extraer no puede ser mayor a la cantidad disponible");
        }

        lote.setCantidad(lote.getCantidad()-dto.cantidadAExtraer());
        return lotesMapper.toResponse(lotesRepository.save(lote));
    }

    @Transactional
    public List<LotesResponse> listarTodos(){
        return lotesRepository.findAll().stream()
                .map(lotesMapper::toResponse)
                .toList();
    }


    public Boolean tieneLotesActivos(Integer reactivoId){
        return lotesRepository.existByReactivoAndFechaVencimientoGreaterThanEqualAndCantidadKgGreaterThan(
                reactivoId, LocalDate.now(), 0.0);
    }

    public List<LotesEntity> getLotesByEstanteId(Integer estanteId){
        return lotesRepository.findByEstante(estanteId);
    }
}
