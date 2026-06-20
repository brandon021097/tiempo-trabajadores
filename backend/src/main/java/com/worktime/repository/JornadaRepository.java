package com.worktime.repository;

import com.worktime.entity.Jornada;
import com.worktime.entity.Trabajador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JornadaRepository extends JpaRepository<Jornada, Integer> {

    /**
     * Busca la jornada activa del trabajador
     */
    Optional<Jornada> findByTrabajadorIdAndEstado(Integer trabajadorId, Jornada.EstadoJornada estado);

    /**
     * Busca todas las jornadas finalizadas de un trabajador
     */
    List<Jornada> findByTrabajadorIdAndEstadoOrderByFechaInicioDesc(Integer trabajadorId, Jornada.EstadoJornada estado);

    /**
     * Busca si existe una jornada activa para el trabajador
     */
    boolean existsByTrabajadorIdAndEstado(Integer trabajadorId, Jornada.EstadoJornada estado);

    /**
     * Obtiene el historial de un trabajador
     */
    @Query("SELECT j FROM Jornada j WHERE j.trabajador.id = :trabajadorId ORDER BY j.fechaInicio DESC")
    List<Jornada> obtenerHistorial(@Param("trabajadorId") Integer trabajadorId);
}

