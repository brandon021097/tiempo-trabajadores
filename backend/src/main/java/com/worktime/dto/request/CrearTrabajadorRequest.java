package com.worktime.dto.request;

//import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CrearTrabajadorRequest {

    //@NotBlank(message = "El código del trabajador es requerido")
    private String codigo;

    //@NotBlank(message = "El nombre es requerido")
    private String nombre;

   // @NotBlank(message = "El apellido es requerido")
    private String apellido;

    private String email;
}

