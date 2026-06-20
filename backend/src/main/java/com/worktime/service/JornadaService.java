package com.worktime.service;

import com.worktime.dto.JornadaDTO;
import com.worktime.dto.request.IniciarJornadaRequest;
import com.worktime.dto.request.TerminarJornadaRequest;
import com.worktime.entity.Jornada;
import com.worktime.entity.Trabajador;
import com.worktime.exception.JornadaActivaDuplicadaException;
import com.worktime.exception.JornadaNoEncontradaException;
import com.worktime.repository.JornadaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class JornadaService {

    private final JornadaRepository jornadaRepository;
    private final TrabajadorService trabajadorService;

    /**
     * Inicia una nueva jornada laboral
     * ESCENARIO DE ERROR 2: Valida que no exista una jornada activa previa
     */
    public JornadaDTO iniciarJornada(IniciarJornadaRequest request) {
        log.info("Iniciando jornada para trabajador con código: {}", request.getCodigoTrabajador());

        // Buscar el trabajador
        Trabajador trabajador = trabajadorService.obtenerTrabajadorPorCodigo(request.getCodigoTrabajador());

        // ESCENARIO DE ERROR 2: Verificar si ya existe una jornada activa
        boolean tieneJornadaActiva = jornadaRepository.existsByTrabajadorIdAndEstado(
                trabajador.getId(),
                Jornada.EstadoJornada.ACTIVA
        );

        if (tieneJornadaActiva) {
            log.warn("Intento de iniciar jornada cuando ya existe una activa para el trabajador ID: {}", trabajador.getId());
            throw new JornadaActivaDuplicadaException(trabajador.getId());
        }

        // Crear nueva jornada
        Jornada jornada = Jornada.builder()
                .trabajador(trabajador)
                .fechaInicio(LocalDateTime.now())
                .estado(Jornada.EstadoJornada.ACTIVA)
                .build();

        Jornada jornadaGuardada = jornadaRepository.save(jornada);
        log.info("Jornada iniciada exitosamente con ID: {} para trabajador ID: {}",
                 jornadaGuardada.getId(), trabajador.getId());

        return convertirADTO(jornadaGuardada);
    }

    /**
     * Termina una jornada laboralactiva
     * ESCENARIO DE ERROR 3: Valida que la jornada exista y esté activa
     */
    public JornadaDTO terminarJornada(TerminarJornadaRequest request) {
        log.info("Terminando jornada con ID: {}", request.getJornadaId());

        // Buscar la jornada activa
        Jornada jornada = jornadaRepository.findById(request.getJornadaId())
                .orElseThrow(() -> {
                    log.warn("Jornada no encontrada con ID: {}", request.getJornadaId());
                    return new JornadaNoEncontradaException(request.getJornadaId());
                });

        // ESCENARIO DE ERROR 3: Verificar que la jornada esté activa
        if (!jornada.getEstado().equals(Jornada.EstadoJornada.ACTIVA)) {
            log.warn("Intento de terminar una jornada que no está activa. Estado actual: {}, ID: {}",
                     jornada.getEstado(), jornada.getId());
            throw new JornadaNoEncontradaException(request.getJornadaId());
        }

        // Terminar la jornada
        LocalDateTime ahora = LocalDateTime.now();
        jornada.setFechaFin(ahora);
        jornada.setTiempoTotalMinutos(jornada.calcularTiempoTotal());
        jornada.setEstado(Jornada.EstadoJornada.FINALIZADA);
        jornada.setObservaciones(request.getObservaciones());

        Jornada jornadaGuardada = jornadaRepository.save(jornada);
        log.info("Jornada finalizada exitosamente. ID: {}, Tiempo total: {} minutos",
                 jornadaGuardada.getId(), jornadaGuardada.getTiempoTotalMinutos());

        return convertirADTO(jornadaGuardada);
    }

    /**
     * Obtiene la jornada activa actual del trabajador
     */
    @Transactional(readOnly = true)
    public JornadaDTO obtenerJornadaActual(Integer trabajadorId) {
        log.debug("Buscando jornada activa para trabajador ID: {}", trabajadorId);

        Jornada jornada = jornadaRepository.findByTrabajadorIdAndEstado(
                trabajadorId,
                Jornada.EstadoJornada.ACTIVA
        ).orElse(null);

        if (jornada == null) {
            log.debug("No hay jornada activa para el trabajador ID: {}", trabajadorId);
            return null;
        }

        return convertirADTO(jornada);
    }

    /**
     * Obtiene el historial de jornadas de un trabajador
     */
    @Transactional(readOnly = true)
    public List<JornadaDTO> obtenerHistorial(Integer trabajadorId) {
        log.debug("Obteniendo historial de jornadas para trabajador ID: {}", trabajadorId);

        return jornadaRepository.obtenerHistorial(trabajadorId)
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene una jornada específica por ID
     */
    @Transactional(readOnly = true)
    public JornadaDTO obtenerJornada(Integer id) {
        log.debug("Buscando jornada por ID: {}", id);

        Jornada jornada = jornadaRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Jornada no encontrada con ID: {}", id);
                    return new JornadaNoEncontradaException(id);
                });

        return convertirADTO(jornada);
    }

    /**
     * Convierte una entidad Jornada a DTO
     */
    private JornadaDTO convertirADTO(Jornada jornada) {
        return JornadaDTO.builder()
                .id(jornada.getId())
                .trabajadorId(jornada.getTrabajador().getId())
                .codigoTrabajador(jornada.getTrabajador().getCodigo())
                .fechaInicio(jornada.getFechaInicio())
                .fechaFin(jornada.getFechaFin())
                .tiempoTotalMinutos(jornada.getTiempoTotalMinutos())
                .estado(jornada.getEstado().name())
                .observaciones(jornada.getObservaciones())
                .createdAt(jornada.getCreatedAt())
                .build();
    }
}

