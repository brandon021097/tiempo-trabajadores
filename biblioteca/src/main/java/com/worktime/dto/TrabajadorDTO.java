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
public class TrabajadorDTO {
    private Integer id;
    private String codigo;
    private String nombre;
    private String apellido;
    private String email;
    private String estado;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

