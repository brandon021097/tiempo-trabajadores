package com.worktime.service;

import com.worktime.dto.TrabajadorDTO;
import com.worktime.dto.request.CrearTrabajadorRequest;
import com.worktime.entity.Trabajador;
import com.worktime.exception.TrabajadorNoEncontradoException;
import com.worktime.repository.TrabajadorRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class TrabajadorService {

    private final TrabajadorRepository trabajadorRepository;

    /**
     * Crea un nuevo trabajador
     */
    public TrabajadorDTO crearTrabajador(CrearTrabajadorRequest request) {
        log.info("Creando nuevo trabajador con código: {}", request.getCodigo());

        if (trabajadorRepository.existsByCodigo(request.getCodigo())) {
            log.warn("Intento de crear trabajador con código duplicado: {}", request.getCodigo());
            throw new IllegalArgumentException("Ya existe un trabajador con el código: " + request.getCodigo());
        }

        Trabajador trabajador = Trabajador.builder()
                .codigo(request.getCodigo())
                .nombre(request.getNombre())
                .apellido(request.getApellido())
                .email(request.getEmail())
                .estado(Trabajador.EstadoTrabajador.ACTIVO)
                .build();

        Trabajador guardado = trabajadorRepository.save(trabajador);
        log.info("Trabajador creado exitosamente con ID: {}", guardado.getId());

        return convertirADTO(guardado);
    }

    /**
     * Obtiene un trabajador por ID
     */
    @Transactional(readOnly = true)
    public TrabajadorDTO obtenerTrabajador(Integer id) {
        log.debug("Buscando trabajador por ID: {}", id);
        Trabajador trabajador = trabajadorRepository.findById(id)
                .orElseThrow(() -> new TrabajadorNoEncontradoException("ID: " + id));
        return convertirADTO(trabajador);
    }

    /**
     * Obtiene un trabajador por código
     * ESCENARIO DE ERROR 1: Lanza excepción si no encuentra el trabajador
     */
    @Transactional(readOnly = true)
    public Trabajador obtenerTrabajadorPorCodigo(String codigo) {
        log.debug("Buscando trabajador por código: {}", codigo);

        Trabajador trabajador = trabajadorRepository.findByCodigo(codigo)
                .orElseThrow(() -> {
                    log.warn("Trabajador no encontrado con código: {}", codigo);
                    return new TrabajadorNoEncontradoException(codigo);
                });

        return trabajador;
    }

    /**
     * Obtiene todos los trabajadores
     */
    @Transactional(readOnly = true)
    public List<TrabajadorDTO> obtenerTodos() {
        log.debug("Obteniendo todos los trabajadores");
        return trabajadorRepository.findAll()
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    /**
     * Convierte una entidad Trabajador a DTO
     */
    private TrabajadorDTO convertirADTO(Trabajador trabajador) {
        return TrabajadorDTO.builder()
                .id(trabajador.getId())
                .codigo(trabajador.getCodigo())
                .nombre(trabajador.getNombre())
                .apellido(trabajador.getApellido())
                .email(trabajador.getEmail())
                .estado(trabajador.getEstado().name())
                .createdAt(trabajador.getCreatedAt())
                .updatedAt(trabajador.getUpdatedAt())
                .build();
    }
}

