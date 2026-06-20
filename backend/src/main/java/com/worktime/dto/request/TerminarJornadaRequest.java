package com.worktime.dto.request;

//import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TerminarJornadaRequest {

    //@NotNull(message = "El ID de la jornada es requerido")
    private Integer jornadaId;

    private String observaciones;
}

