package com.worktime.exception;

public class JornadaNoEncontradaException extends RuntimeException {

    private static final long serialVersionUID = 1L;
    private final Integer jornadaId;

    public JornadaNoEncontradaException(Integer jornadaId) {
        super("Jornada con ID '" + jornadaId + "' no encontrada o no está activa");
        this.jornadaId = jornadaId;
    }

    public Integer getJornadaId() {
        return jornadaId;
    }
}

