package com.banco.sistema_creditos.infraestrucura.adaptador.entrada;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class SolicitudCreditoRequest {
    private String clienteDni;
    private String clienteNombre;
    private BigDecimal clienteIngresos;
    private Integer clientePuntaje;
    private BigDecimal monto;
    private Integer cuotas;
}
