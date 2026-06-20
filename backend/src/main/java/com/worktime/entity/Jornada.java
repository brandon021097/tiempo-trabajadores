package com.worktime.entity;

//import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "jornadas", indexes = {
    @Index(name = "idx_trabajador_id", columnList = "trabajador_id"),
    @Index(name = "idx_estado", columnList = "estado"),
    @Index(name = "idx_fecha_inicio", columnList = "fecha_inicio")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EntityListeners(AuditingEntityListener.class)
public class Jornada {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "trabajador_id", nullable = false)
    private Trabajador trabajador;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDateTime fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDateTime fechaFin;

    @Column(name = "tiempo_total_minutos")
    private Integer tiempoTotalMinutos;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    @Builder.Default
    private EstadoJornada estado = EstadoJornada.ACTIVA;

    @Column(columnDefinition = "TEXT")
    private String observaciones;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public enum EstadoJornada {
        ACTIVA, FINALIZADA, CANCELADA
    }

    /**
     * Calcula el tiempo total trabajado en minutos
     * @return tiempo total en minutos
     */
    public Integer calcularTiempoTotal() {
        if (fechaFin == null) {
            return 0;
        }
        return (int) java.time.temporal.ChronoUnit.MINUTES.between(fechaInicio, fechaFin);
    }
}

