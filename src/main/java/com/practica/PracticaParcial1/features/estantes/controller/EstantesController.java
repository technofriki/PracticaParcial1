package com.practica.PracticaParcial1.features.estantes.controller;

import com.practica.PracticaParcial1.features.estantes.dto.EstantesCreateDTO;
import com.practica.PracticaParcial1.features.estantes.dto.EstantesResponse;
import com.practica.PracticaParcial1.features.estantes.dto.EstantesUpdateDTO;
import com.practica.PracticaParcial1.features.estantes.service.EstantesService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estantes")
@RequiredArgsConstructor
public class EstantesController {

        private final EstantesService estantesService;

        @PostMapping
        @ResponseStatus(HttpStatus.CREATED)
        public EstantesResponse crear (@RequestBody @Valid EstantesCreateDTO dto){
            return estantesService.crear(dto);
        }

        @PutMapping("/{id}")
        public EstantesResponse actualizar (@PathVariable Integer id, @RequestBody @Valid EstantesUpdateDTO dto){
            return estantesService.actualizar(id, dto);
        }

        @DeleteMapping
        @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar (@PathVariable Integer id){
            estantesService.eliminar(id);
        }

        @GetMapping
    public List<EstantesResponse> listarTodos(){
            return estantesService.listarTododPorRiesgo();
        }
}
