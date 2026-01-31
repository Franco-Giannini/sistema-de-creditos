package com.banco.sistema_creditos.dominio.modelo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SolicitudCredito {
    private Long id;
    private Cliente cliente;
    private BigDecimal monto;
    private Integer cuotas;
    private String estado;
    private String motivoRechazo;
    private LocalDate fechaCreacion;
}
