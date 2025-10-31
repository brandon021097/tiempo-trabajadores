package com.ceiba.biblioteca.service;

import com.ceiba.biblioteca.dto.PrestamoDto;
import com.ceiba.biblioteca.dto.RespuestaDto;

public interface PrestamoServicio {
    RespuestaDto guardarLibro(PrestamoDto prestamoDto);

    PrestamoDto buscarPorId(Long id);
}
