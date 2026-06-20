package com.worktime.dto.request;

//import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IniciarJornadaRequest {

    //@NotBlank(message = "El código del trabajador es requerido")
    private String codigoTrabajador;
}

