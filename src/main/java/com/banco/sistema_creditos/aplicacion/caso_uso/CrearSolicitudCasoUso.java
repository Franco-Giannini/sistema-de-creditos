package com.banco.sistema_creditos.aplicacion.caso_uso;

import com.banco.sistema_creditos.dominio.modelo.SolicitudCredito;
import com.banco.sistema_creditos.dominio.servicio.SolicitudCreditoServicio;

public class CrearSolicitudCasoUso {

    private final SolicitudCreditoServicio solicitudCreditoServicio;

    // Inyecto servicio de dominio
    public CrearSolicitudCasoUso(SolicitudCreditoServicio solicitudCreditoServicio) {
        this.solicitudCreditoServicio = solicitudCreditoServicio;
    }

    public SolicitudCredito ejecutar(SolicitudCredito solicitud) {
        //puedo agregar lógica de aplicación (como enviar un mail o loguear)
        //llamar al dominio
        return solicitudCreditoServicio.procesar(solicitud);
    }
}
