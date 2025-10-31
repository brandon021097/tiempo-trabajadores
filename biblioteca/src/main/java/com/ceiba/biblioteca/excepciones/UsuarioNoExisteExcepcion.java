package com.ceiba.biblioteca.excepciones;

public class UsuarioNoExisteExcepcion extends RuntimeException{
    public UsuarioNoExisteExcepcion(String mensaje) {
        super(mensaje);
    }
}
