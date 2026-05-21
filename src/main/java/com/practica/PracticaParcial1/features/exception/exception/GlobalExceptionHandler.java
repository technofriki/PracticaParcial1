package com.practica.PracticaParcial1.features.exception.exception;

import com.practica.PracticaParcial1.features.estantes.exception.EstanteNotFoundException;
import com.practica.PracticaParcial1.features.estantes.exception.RiesgoMaximoExcedidoException;
import com.practica.PracticaParcial1.features.estantes.exception.SectorInvalidoParaPrecursorException;
import com.practica.PracticaParcial1.features.exception.dto.ErrorResponse;
import com.practica.PracticaParcial1.features.lotes.exception.CantidadInvalidaException;
import com.practica.PracticaParcial1.features.lotes.exception.FechaRecepcionInvalidaException;
import com.practica.PracticaParcial1.features.lotes.exception.FechaVencimientoInvalidaException;
import com.practica.PracticaParcial1.features.lotes.exception.LoteNotFoundException;
import com.practica.PracticaParcial1.features.reactivos.exception.ReactivoConLotesActivosException;
import com.practica.PracticaParcial1.features.reactivos.exception.ReactivoInactivoException;
import com.practica.PracticaParcial1.features.reactivos.exception.ReactivoNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 404 NOT FOUND

    @ExceptionHandler(ReactivoNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleReactivoNotFoundException(ReactivoNotFoundException ex){
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(EstanteNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleEstanteNotFoundException(EstanteNotFoundException ex){
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(LoteNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleLoteNotFOundException(LoteNotFoundException ex){
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    // 409 CONFLICT

    @ExceptionHandler(ReactivoConLotesActivosException.class)
    public ResponseEntity<ErrorResponse> handleReactivoConLotesActivosException(ReactivoConLotesActivosException ex){
        return buildResponse(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(RiesgoMaximoExcedidoException.class)
    public ResponseEntity<ErrorResponse> handleRiesgoMaximoExcedidoException(RiesgoMaximoExcedidoException ex){
        return buildResponse(HttpStatus.CONFLICT, ex.getMessage());
    }

    //422 UNPROCESSABLE ENTITY
    // Reglas de negocio que hacen que los datos sean invalidos

    @ExceptionHandler(FechaVencimientoInvalidaException.class)
    public ResponseEntity<ErrorResponse> handleFechaVencimientoInvalidaException(FechaVencimientoInvalidaException ex) {
        return buildResponse(HttpStatus.UNPROCESSABLE_ENTITY, ex.getMessage());
    }

    @ExceptionHandler(FechaRecepcionInvalidaException.class)
    public ResponseEntity<ErrorResponse> handleFechaRecepcionInvalidaException(FechaRecepcionInvalidaException ex) {
        return buildResponse(HttpStatus.UNPROCESSABLE_ENTITY, ex.getMessage());
    }

    @ExceptionHandler(CantidadInvalidaException.class)
    public ResponseEntity<ErrorResponse> handleCantidadInvalidaException(CantidadInvalidaException ex) {
        return buildResponse(HttpStatus.UNPROCESSABLE_ENTITY, ex.getMessage());
    }

    @ExceptionHandler(SectorInvalidoParaPrecursorException.class)
    public ResponseEntity<ErrorResponse> handleSectorInvalidoParaPrecursorException(SectorInvalidoParaPrecursorException ex) {
        return buildResponse(HttpStatus.UNPROCESSABLE_ENTITY, ex.getMessage());
    }

    @ExceptionHandler(ReactivoInactivoException.class)
    public ResponseEntity<ErrorResponse> handleReactivoInactivoException(ReactivoInactivoException ex) {
        return buildResponse(HttpStatus.UNPROCESSABLE_ENTITY, ex.getMessage());
    }

    // 400 BAD REQUEST - validaciones de @Valid

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException ex) {
        String errors = ex.getBindingResult().getFieldErrors().stream()
                .map(e->e.getField()+": "+ e.getDefaultMessage())
                .collect(Collectors.joining(", "));
        return buildResponse(HttpStatus.BAD_REQUEST, errors);
    }

    //500 INTERNAL SERVER ERROR - catch-all de seguridad

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception ex){
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Error interno del servidor.");
    }


    private ResponseEntity<ErrorResponse> buildResponse(HttpStatus status, String message) {
        ErrorResponse error = new ErrorResponse(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                message
        );
        return new ResponseEntity<>(error, status);
    }
}
