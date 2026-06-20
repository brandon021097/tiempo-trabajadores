package com.worktime.exception;

public class TrabajadorNoEncontradoException extends RuntimeException {

    private static final long serialVersionUID = 1L;
    private final String codigo;

    public TrabajadorNoEncontradoException(String codigo) {
        super("Trabajador con código '" + codigo + "' no encontrado");
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }
}

