package com.ceiba.biblioteca.service.impl;

import com.ceiba.biblioteca.dto.PrestamoDto;
import com.ceiba.biblioteca.excepciones.InvitadoConLibroExcepcion;
import com.ceiba.biblioteca.model.PrestamoEntidad;
import com.ceiba.biblioteca.repository.PrestamoRepository;
import com.ceiba.biblioteca.service.PrestamoServicio;
import com.ceiba.biblioteca.utils.Mapper;
import com.ceiba.biblioteca.utils.TipoUsuario;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class PrestamoServicioImpl implements PrestamoServicio {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private final PrestamoRepository prestamoRepository;
    private final Mapper mapper;

    public PrestamoServicioImpl(PrestamoRepository prestamoRepository, Mapper mapper) {
        this.prestamoRepository = prestamoRepository;
        this.mapper = mapper;
    }

    @Override
    public PrestamoDto guardarLibro(PrestamoDto prestamoDto) {
        TipoUsuario tipoUsuarioBuscar = TipoUsuario.fromId(prestamoDto.getTipoUsuario());
        if (tipoUsuarioBuscar == TipoUsuario.INVITADO && exsiteLibroPrestado(prestamoDto.getIdentificacionUsuario())) {
            throw new InvitadoConLibroExcepcion("Ya tiene un libro");
        }
        prestamoDto.setFechaMaximaDevolucion(sumarDiasHabiles(tipoUsuarioBuscar));
        PrestamoEntidad prestamoEntidad = mapper.toEntity(prestamoDto, PrestamoEntidad.class);
        return mapper.toDTO(prestamoRepository.save(prestamoEntidad), PrestamoDto.class);
    }

    private boolean exsiteLibroPrestado(String identificacionUsuario) {
        List<PrestamoEntidad> prestamoEntidadList = prestamoRepository.findByIdentificacionUsuario(identificacionUsuario);
        return (prestamoEntidadList != null && !prestamoEntidadList.isEmpty());
    }

    private TipoUsuario validarTipoUsuario(Integer tipoUsuario) {
        TipoUsuario tipoUsuarioBuscar = TipoUsuario.fromId(tipoUsuario);
        return tipoUsuarioBuscar;
    }

    private String sumarDiasHabiles(TipoUsuario tipoUsuario) {
        LocalDate fecha = LocalDate.now();
        int diasAgregados = 0;

        while (diasAgregados < tipoUsuario.getDias()) {
            fecha = fecha.plusDays(1);
            DayOfWeek dia = fecha.getDayOfWeek();
            if (dia != DayOfWeek.SATURDAY && dia != DayOfWeek.SUNDAY) {
                diasAgregados++;
            }
        }

        return fecha.format(FORMATTER);
    }
}
