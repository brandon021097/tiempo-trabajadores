package com.ceiba.biblioteca.utils;

public enum TipoUsuario {

    AFILIADO(1, 10),
    EMPLEADO(2, 8),
    INVITADO(3, 7);

    private final int id;
    private final int dias;

    TipoUsuario(int id, int dias) {
        this.id = id;
        this.dias = dias;
    }

    public int getId() {
        return id;
    }

    public int getDias() {
        return dias;
    }

    public static TipoUsuario fromId(int id) {
        for (TipoUsuario tipo : values()) {
            if (tipo.getId() == id) {
                return tipo;
            }
        }
        throw new IllegalArgumentException("TipoUsuario no válido: " + id);
    }
}
