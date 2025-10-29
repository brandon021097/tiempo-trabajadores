package com.ceiba.biblioteca.repository;

import com.ceiba.biblioteca.model.PrestamoEntidad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PrestamoRepository extends JpaRepository<PrestamoEntidad, Long> {

    List<PrestamoEntidad> findByIdentificacionUsuario(String identificacionUsuario);

}
