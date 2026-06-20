/*
package com.worktime.exception;

import com.worktime.dto.response.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    */
/**
     * ESCENARIO DE ERROR 1: Maneja cuando el trabajador no es encontrado
     * HTTP Status: 404 NOT_FOUND
     *//*

    @ExceptionHandler(TrabajadorNoEncontradoException.class)
    public ResponseEntity<ApiResponse<?>> handleTrabajadorNoEncontrado(
            TrabajadorNoEncontradoException ex,
            WebRequest request) {

        log.error("Error: Trabajador no encontrado - {}", ex.getMessage());

        ApiResponse<?> response = ApiResponse.error(
                ex.getMessage(),
                "TRABAJADOR_NO_ENCONTRADO",
                //Map.of("codigo", ex.getCodigo())
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    */
/**
     * ESCENARIO DE ERROR 2: Maneja cuando ya existe una jornada activa
     * HTTP Status: 409 CONFLICT
     *//*

    @ExceptionHandler(JornadaActivaDuplicadaException.class)
    public ResponseEntity<ApiResponse<?>> handleJornadaActivaDuplicada(
            JornadaActivaDuplicadaException ex,
            WebRequest request) {

        log.error("Error: Jornada activa duplicada - {}", ex.getMessage());

        ApiResponse<?> response = ApiResponse.error(
                ex.getMessage(),
                "JORNADA_ACTIVA_DUPLICADA",
                /Map.of("trabajadorId", ex.getTrabajadorId())
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    */
/**
     * ESCENARIO DE ERROR 3: Maneja cuando la jornada no es encontrada o no está activa
     * HTTP Status: 400 BAD_REQUEST
     *//*

    @ExceptionHandler(JornadaNoEncontradaException.class)
    public ResponseEntity<ApiResponse<?>> handleJornadaNoEncontrada(
            JornadaNoEncontradaException ex,
            WebRequest request) {

        log.error("Error: Jornada no encontrada - {}", ex.getMessage());

        ApiResponse<?> response = ApiResponse.error(
                ex.getMessage(),
                "JORNADA_NO_ENCONTRADA",
                Map.of("jornadaId", ex.getJornadaId())
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    */
/**
     * Maneja errores de validación de argumentos
     *//*

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<?>> handleValidationExceptions(
            MethodArgumentNotValidException ex,
            WebRequest request) {

        Map<String, String> errores = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errores.put(fieldName, errorMessage);
        });

        log.warn("Error de validación: {}", errores);

        ApiResponse<?> response = ApiResponse.error(
                "Error de validación en los datos de entrada",
                "VALIDATION_ERROR",
                errores
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    */
/**
     * Maneja errores de argumento ilegal (como código duplicado)
     *//*

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<?>> handleIllegalArgumentException(
            IllegalArgumentException ex,
            WebRequest request) {

        log.error("Error: Argumento inválido - {}", ex.getMessage());

        ApiResponse<?> response = ApiResponse.error(
                ex.getMessage(),
                "INVALID_ARGUMENT",
                null
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    */
/**
     * Maneja excepciones genéricas no capturadas
     *//*

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleGlobalException(
            Exception ex,
            WebRequest request) {

        log.error("Error no manejado: ", ex);

        ApiResponse<?> response = ApiResponse.error(
                "Ocurrió un error interno en el servidor",
                "INTERNAL_SERVER_ERROR",
                null
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}

*/
