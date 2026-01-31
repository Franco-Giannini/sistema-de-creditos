package com.banco.sistema_creditos.dominio.modelo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cliente {
    private Long id;
    private String dni;
    private String nombre;
    private BigDecimal ingresosMensuales;
    private Integer puntajeCrediticio;
}