package com.banco.sistema_creditos.dominio.servicio;

import com.banco.sistema_creditos.dominio.modelo.SolicitudCredito;
import com.banco.sistema_creditos.dominio.puerto.SolicitudCreditoRepositorioPort;

import java.util.List;

public class SolicitudCreditoServicio {
    private final SolicitudCreditoRepositorioPort repositorio;
    private final List<ReglaAprobacionStrategy> reglas;

    public SolicitudCreditoServicio(SolicitudCreditoRepositorioPort repositorio, List<ReglaAprobacionStrategy> reglas) {
        this.repositorio = repositorio;
        this.reglas = reglas;
    }

    public SolicitudCredito procesar(SolicitudCredito solicitud) {
        solicitud.setEstado("APROBADO"); // Optimismo inicial

        for (ReglaAprobacionStrategy regla : reglas) {
            if (!regla.esValido(solicitud)) {
                solicitud.setEstado("RECHAZADO");
                solicitud.setMotivoRechazo(regla.obtenerMotivoRechazo());
                break;
            }
        }
        return repositorio.guardar(solicitud);
    }
}
