package com.worktime.repository;

import com.worktime.entity.Trabajador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TrabajadorRepository extends JpaRepository<Trabajador, Integer> {
    Optional<Trabajador> findByCodigo(String codigo);
    boolean existsByCodigo(String codigo);
}

