package com.worktime.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JornadaDTO {
    private Integer id;
    private Integer trabajadorId;
    private String codigoTrabajador;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
    private Integer tiempoTotalMinutos;
    private String estado;
    private String observaciones;
    private LocalDateTime createdAt;
}

