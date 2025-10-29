package com.ceiba.biblioteca.controller;


import com.ceiba.biblioteca.dto.PrestamoDto;
import com.ceiba.biblioteca.excepciones.InvitadoConLibroExcepcion;
import com.ceiba.biblioteca.service.PrestamoServicio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("prestamo")
public class PrestamoControlador {

    private final PrestamoServicio prestamoServicio;

    public PrestamoControlador(PrestamoServicio prestamoServicio) {
        this.prestamoServicio = prestamoServicio;
    }

    @PostMapping
    public ResponseEntity<?> guardarLibro(@RequestBody PrestamoDto prestamoDto) {
        try {
            return ResponseEntity.ok(prestamoServicio.guardarLibro(prestamoDto));
        } catch (InvitadoConLibroExcepcion excepcion) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("El usuario con identificación " +prestamoDto.getIdentificacionUsuario()+  " ya tiene un libro prestado por lo cual no se le puede realizar otro préstamo");
        } catch (IllegalArgumentException excepcion) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Tipo de usuario no permitido en la biblioteca");
        }
    }
}

