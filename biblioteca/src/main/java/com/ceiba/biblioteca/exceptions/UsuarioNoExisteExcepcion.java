package com.ceiba.biblioteca.exceptions;

public class UsuarioNoExisteExcepcion extends RuntimeException{
    public UsuarioNoExisteExcepcion(String mensaje) {
        super(mensaje);
    }
}
