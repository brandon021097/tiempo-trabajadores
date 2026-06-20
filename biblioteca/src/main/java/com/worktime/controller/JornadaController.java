package com.worktime.controller;

import com.worktime.dto.JornadaDTO;
import com.worktime.dto.request.IniciarJornadaRequest;
import com.worktime.dto.request.TerminarJornadaRequest;
import com.worktime.dto.response.ApiResponse;
import com.worktime.service.JornadaService;
//import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jornadas")
@RequiredArgsConstructor
@Slf4j
public class JornadaController {

    private final JornadaService jornadaService;

    /**
     * Inicia una nueva jornada laboral
     */
    @PostMapping("/iniciar")
    public ResponseEntity<ApiResponse<JornadaDTO>> iniciarJornada(
             @RequestBody IniciarJornadaRequest request) {

        log.info("POST /api/jornadas/iniciar - Iniciar jornada para código: {}", request.getCodigoTrabajador());
        JornadaDTO resultado = jornadaService.iniciarJornada(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(resultado, "Jornada iniciada exitosamente"));
    }

    /**
     * Termina una jornada activa
     */
    @PostMapping("/{id}/terminar")
    public ResponseEntity<ApiResponse<JornadaDTO>> terminarJornada(
            @PathVariable Integer id,
            @RequestBody TerminarJornadaRequest request) {

        log.info("POST /api/jornadas/{}/terminar - Terminar jornada", id);

        // Asegurar que el ID del request coincida con el path parameter
        request.setJornadaId(id);

        JornadaDTO resultado = jornadaService.terminarJornada(request);
        return ResponseEntity.ok(ApiResponse.ok(resultado, "Jornada finalizada exitosamente"));
    }

    /**
     * Obtiene la jornada activa del trabajador
     */
    @GetMapping("/activa/{trabajadorId}")
    public ResponseEntity<ApiResponse<JornadaDTO>> obtenerJornadaActual(
            @PathVariable Integer trabajadorId) {

        log.info("GET /api/jornadas/activa/{} - Obtener jornada activa", trabajadorId);
        JornadaDTO resultado = jornadaService.obtenerJornadaActual(trabajadorId);

        if (resultado == null) {
            return ResponseEntity.ok(ApiResponse.ok(null, "No hay jornada activa para este trabajador"));
        }

        return ResponseEntity.ok(ApiResponse.ok(resultado));
    }

    /**
     * Obtiene una jornada específica por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<JornadaDTO>> obtenerJornada(@PathVariable Integer id) {
        log.info("GET /api/jornadas/{} - Obtener jornada", id);
        JornadaDTO resultado = jornadaService.obtenerJornada(id);
        return ResponseEntity.ok(ApiResponse.ok(resultado));
    }

    /**
     * Obtiene el historial de jornadas de un trabajador
     */
    @GetMapping("/trabajador/{trabajadorId}")
    public ResponseEntity<ApiResponse<List<JornadaDTO>>> obtenerHistorial(
            @PathVariable Integer trabajadorId) {

        log.info("GET /api/jornadas/trabajador/{} - Obtener historial", trabajadorId);
        List<JornadaDTO> resultado = jornadaService.obtenerHistorial(trabajadorId);
        return ResponseEntity.ok(ApiResponse.ok(resultado, "Se encontraron " + resultado.size() + " jornadas"));
    }
}

