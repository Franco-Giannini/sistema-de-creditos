package com.banco.sistema_creditos.dominio.servicio;

import com.banco.sistema_creditos.dominio.modelo.SolicitudCredito;

public interface ReglaAprobacionStrategy {
    boolean esValido(SolicitudCredito solicitud);
    String obtenerMotivoRechazo();
}