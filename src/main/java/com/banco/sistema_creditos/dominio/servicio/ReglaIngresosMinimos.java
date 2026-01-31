package com.banco.sistema_creditos.dominio.servicio;

import com.banco.sistema_creditos.dominio.modelo.SolicitudCredito;

import java.math.BigDecimal;

public class ReglaIngresosMinimos implements ReglaAprobacionStrategy {
    @Override
    public boolean esValido(SolicitudCredito solicitud) {
        BigDecimal minimo = solicitud.getMonto().multiply(new BigDecimal("0.15"));
        return solicitud.getCliente().getIngresosMensuales().compareTo(minimo) >= 0;
    }

    @Override
    public String obtenerMotivoRechazo() {
        return "Los ingresos mensuales son demasiado bajos para este monto.";
    }
}
