package com.practica.PracticaParcial1.features.reactivos.controller;

import com.practica.PracticaParcial1.features.reactivos.dto.ReactivosCreateDTO;
import com.practica.PracticaParcial1.features.reactivos.dto.ReactivosResponse;
import com.practica.PracticaParcial1.features.reactivos.dto.ReactivosUpdateDTO;
import com.practica.PracticaParcial1.features.reactivos.service.ReactivosService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reactivos")
@RequiredArgsConstructor
public class ReactivosController {
    private final ReactivosService reactivosService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReactivosResponse crear (@RequestBody @Valid ReactivosCreateDTO dto){
        return reactivosService.crear(dto);
    }

    @PutMapping("/{id}")
    public ReactivosResponse actualizar (@PathVariable Integer id, @RequestBody @Valid ReactivosUpdateDTO dto){
        return reactivosService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar (@PathVariable Integer id){
        reactivosService.eliminar(id);
    }

    @GetMapping
    public List<ReactivosResponse> filtrar(@RequestParam(required = false)String nombre,
                                           @RequestParam(required = false)Integer nivelPeligro,
                                           @RequestParam(required = false)Boolean esPercusor){

        return reactivosService.filtrarReactivos(nombre, nivelPeligro, esPercusor);
    }
}
