package com.practica.PracticaParcial1.features.lotes.controller;

import com.practica.PracticaParcial1.features.lotes.dto.ConsumoLoteDTO;
import com.practica.PracticaParcial1.features.lotes.dto.LotesCreateDTO;
import com.practica.PracticaParcial1.features.lotes.dto.LotesResponse;
import com.practica.PracticaParcial1.features.lotes.dto.LotesUpdateDTO;
import com.practica.PracticaParcial1.features.lotes.service.LotesService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lotes")
@RequiredArgsConstructor
public class LotesController {

    private final LotesService lotesService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LotesResponse crear(@RequestBody @Valid LotesCreateDTO dto){
        return lotesService.crear(dto);
    }

    @PutMapping("/{id}")
    public LotesResponse actualizar(@PathVariable Integer id, @RequestBody @Valid LotesUpdateDTO dto){
        return lotesService.actualizar(id, dto);
    }

    @PatchMapping("/{id}/consumir")
    public LotesResponse consumir(@PathVariable Integer id, @RequestBody @Valid ConsumoLoteDTO dto){
        return lotesService.consumir(id, dto);
    }

    @GetMapping
    public List<LotesResponse> listar(){
        return lotesService.listarTodos();
    }

}
