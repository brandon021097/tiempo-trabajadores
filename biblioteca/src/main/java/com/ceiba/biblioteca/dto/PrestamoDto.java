package com.ceiba.biblioteca.dto;

import lombok.Data;

@Data
public class PrestamoDto {

    private Long id;

    private String isbn;
    private String identificacionUsuario;
    private Integer tipoUsuario;
    private String fechaMaximaDevolucion;
}
