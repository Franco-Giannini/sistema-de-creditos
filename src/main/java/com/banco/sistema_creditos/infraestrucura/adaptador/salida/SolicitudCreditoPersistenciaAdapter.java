package com.banco.sistema_creditos.infraestrucura.adaptador.salida;

import com.banco.sistema_creditos.dominio.modelo.SolicitudCredito;
import com.banco.sistema_creditos.dominio.puerto.SolicitudCreditoRepositorioPort;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SolicitudCreditoPersistenciaAdapter implements SolicitudCreditoRepositorioPort {

    private final SolicitudCreditoJpaRepository jpaRepository;

    public SolicitudCreditoPersistenciaAdapter(SolicitudCreditoJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public SolicitudCredito guardar(SolicitudCredito solicitud) {
        //mapeo de Dominio a Entidad
        SolicitudCreditoEntity entity = new SolicitudCreditoEntity();
        entity.setClienteDni(solicitud.getCliente().getDni());
        entity.setClienteNombre(solicitud.getCliente().getNombre());
        entity.setClienteIngresos(solicitud.getCliente().getIngresosMensuales());
        entity.setClientePuntaje(solicitud.getCliente().getPuntajeCrediticio());
        entity.setMonto(solicitud.getMonto());
        entity.setCuotas(solicitud.getCuotas());
        entity.setEstado(solicitud.getEstado());
        entity.setMotivoRechazo(solicitud.getMotivoRechazo());
        entity.setFechaCreacion(solicitud.getFechaCreacion());

        SolicitudCreditoEntity guardado = jpaRepository.save(entity);

        solicitud.setId(guardado.getId());
        return solicitud;
    }

    @Override
    public List<SolicitudCredito> buscarTodas() {
        return List.of();
    }

    @Override
    public SolicitudCredito buscarPorId(Long id) {
        return null;
    }
}