package com.worktime.controller;

import com.worktime.dto.TrabajadorDTO;
import com.worktime.dto.request.CrearTrabajadorRequest;
import com.worktime.dto.response.ApiResponse;
import com.worktime.service.TrabajadorService;
//import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trabajadores")
@RequiredArgsConstructor
@Slf4j
public class TrabajadorController {

    private final TrabajadorService trabajadorService;

    /**
     * Crea un nuevo trabajador
     */
    @PostMapping
    public ResponseEntity<ApiResponse<TrabajadorDTO>> crearTrabajador(
            //@Valid
            @RequestBody CrearTrabajadorRequest request) {

        log.info("POST /api/trabajadores - Crear nuevo trabajador");
        TrabajadorDTO resultado = trabajadorService.crearTrabajador(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(resultado, "Trabajador creado exitosamente"));
    }

    /**
     * Obtiene un trabajador por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TrabajadorDTO>> obtenerTrabajador(@PathVariable Integer id) {
        log.info("GET /api/trabajadores/{} - Obtener trabajador", id);
        TrabajadorDTO resultado = trabajadorService.obtenerTrabajador(id);
        return ResponseEntity.ok(ApiResponse.ok(resultado));
    }

    /**
     * Obtiene todos los trabajadores
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<TrabajadorDTO>>> obtenerTodos() {
        log.info("GET /api/trabajadores - Obtener todos los trabajadores");
        List<TrabajadorDTO> resultado = trabajadorService.obtenerTodos();
        return ResponseEntity.ok(ApiResponse.ok(resultado, "Se encontraron " + resultado.size() + " trabajadores"));
    }
}

