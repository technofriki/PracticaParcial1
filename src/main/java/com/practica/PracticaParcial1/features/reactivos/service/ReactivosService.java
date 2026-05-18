package com.practica.PracticaParcial1.features.reactivos.service;

import com.practica.PracticaParcial1.features.reactivos.dto.ReactivosRequest;
import com.practica.PracticaParcial1.features.reactivos.dto.ReactivosResponse;
import com.practica.PracticaParcial1.features.reactivos.entity.ReactivosEntity;
import com.practica.PracticaParcial1.features.reactivos.mapper.ReactivosMapper;
import com.practica.PracticaParcial1.features.reactivos.repository.ReactivosRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReactivosService implements ReactivosServiceInterface{

    private final ReactivosRepository reactivosRepository;
    private final ReactivosMapper reactivosMapper;

    public ReactivosService(ReactivosRepository reactivosRepository, ReactivosMapper reactivosMapper) {
        this.reactivosRepository = reactivosRepository;
        this.reactivosMapper = reactivosMapper;
    }

    @Override
    public List<ReactivosResponse> findAll() {
        return reactivosMapper.toResponseList(reactivosRepository.findAll());
    }

    @Override
    public ReactivosResponse findById(Long id) {
        ReactivosEntity entity = reactivosRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("reactivo no encontrado"));
        return reactivosMapper.toResponse(entity);
    }

    @Override
    public ReactivosResponse create (ReactivosRequest request){
        if (reactivosRepository.existsByNombre(request.getNombre())){
            throw new RuntimeException("Reactivo ya existe");
        }

        ReactivosEntity created = reactivosMapper.toEntity(request);
        ReactivosEntity saved = reactivosRepository.save(created);
        return reactivosMapper.toResponse(saved);
    }

    @Override
    public ReactivosResponse update (Long id, ReactivosRequest request){
        ReactivosEntity existing = reactivosRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("reactivo no encontrado"));


       reactivosMapper.update(existing, request);
        ReactivosEntity saved = reactivosRepository.save(existing);


        return reactivosMapper.toResponse(existing);
    }

    @Override
    public void delete(Long id) {
        if(!reactivosRepository.existsById(id)){
            throw new RuntimeException("Reactivo no encontrado");
        }
        reactivosRepository.deleteById(id);
    }

    @Override
    public List<ReactivosResponse> getReactivo(String nombre, Long nivelPeligro, Boolean esPercusorQuimico){
        if (nombre == null || nivelPeligro == null || esPercusorQuimico == null){
            throw new RuntimeException("Falta un campo papu");
        }

        return reactivosRepository.findAll().stream()
                .filter(n-> n.getNombre().equalsIgnoreCase(nombre))
                .filter(d->d.getNivelPeligro(nivelPeligro))
                .filter(e-> e.getEsPercusorQuimico())
                .map(ReactivosMapper::toResponse)
                .toList();

    }

++

}
