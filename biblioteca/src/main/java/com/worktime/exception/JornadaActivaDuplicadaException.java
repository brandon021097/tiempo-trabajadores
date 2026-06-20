package com.worktime.exception;

public class JornadaActivaDuplicadaException extends RuntimeException {

    private static final long serialVersionUID = 1L;
    private final Integer trabajadorId;

    public JornadaActivaDuplicadaException(Integer trabajadorId) {
        super("El trabajador con ID " + trabajadorId + " ya tiene una jornada activa. " +
              "Debe terminar la jornada actual antes de iniciar una nueva.");
        this.trabajadorId = trabajadorId;
    }

    public Integer getTrabajadorId() {
        return trabajadorId;
    }
}

