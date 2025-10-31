package com.ceiba.biblioteca.controller;


import com.ceiba.biblioteca.dto.PrestamoDto;
import com.ceiba.biblioteca.excepciones.InvitadoConLibroExcepcion;
import com.ceiba.biblioteca.excepciones.UsuarioNoExisteExcepcion;
import com.ceiba.biblioteca.service.PrestamoServicio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;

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
            return new ResponseEntity<>(prestamoServicio.guardarLibro(prestamoDto), HttpStatus.OK);

        } catch (InvitadoConLibroExcepcion excepcion) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Collections.singletonMap("mensaje", "El usuario con identificación " + prestamoDto.getIdentificacionUsuario() + " ya tiene un libro prestado por lo cual no se le puede realizar otro préstamo"));
        } catch (IllegalArgumentException excepcion) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Collections.singletonMap("mensaje", "Tipo de usuario no permitido en la biblioteca"));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPrestamoPorId(@PathVariable("id") Long id) {
        try {
            return new ResponseEntity<>(prestamoServicio.buscarPorId(id), HttpStatus.OK);

        } catch (UsuarioNoExisteExcepcion e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("El usuario no existe en la base de datos de la Biblioteca");
        }
    }
}




