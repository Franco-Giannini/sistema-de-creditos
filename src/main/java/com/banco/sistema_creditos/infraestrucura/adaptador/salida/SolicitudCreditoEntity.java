package com.banco.sistema_creditos.infraestrucura.adaptador.salida;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "solicitudes_credito")
@Data
public class SolicitudCreditoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //datos cliente
    private String clienteDni;
    private String clienteNombre;
    private BigDecimal clienteIngresos;
    private Integer clientePuntaje;

    private BigDecimal monto;
    private Integer cuotas;
    private String estado;
    private String motivoRechazo;
    private LocalDate fechaCreacion;
}
