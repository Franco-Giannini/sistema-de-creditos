package com.banco.sistema_creditos.dominio.puerto;

import com.banco.sistema_creditos.dominio.modelo.SolicitudCredito;
import java.util.List;

public interface SolicitudCreditoRepositorioPort {
    SolicitudCredito guardar(SolicitudCredito solicitud);
    List<SolicitudCredito> buscarTodas();
    SolicitudCredito buscarPorId(Long id);
}
