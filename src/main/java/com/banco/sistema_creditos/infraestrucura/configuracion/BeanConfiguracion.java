package com.banco.sistema_creditos.infraestrucura.configuracion;

import com.banco.sistema_creditos.aplicacion.caso_uso.CrearSolicitudCasoUso;
import com.banco.sistema_creditos.dominio.puerto.SolicitudCreditoRepositorioPort;
import com.banco.sistema_creditos.dominio.servicio.ReglaAprobacionStrategy;
import com.banco.sistema_creditos.dominio.servicio.ReglaIngresosMinimos;
import com.banco.sistema_creditos.dominio.servicio.SolicitudCreditoServicio;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class BeanConfiguracion {

    @Bean
    public SolicitudCreditoServicio solicitudCreditoServicio(SolicitudCreditoRepositorioPort repositorioPort) {
        //lista de reglas que el banco use.
        List<ReglaAprobacionStrategy> reglas = List.of(
                new ReglaIngresosMinimos()
        );

        return new SolicitudCreditoServicio(repositorioPort, reglas);
    }

    //Defino el Caso de Uso como un Bean
    @Bean
    public CrearSolicitudCasoUso crearSolicitudCasoUso(SolicitudCreditoServicio servicio) {
        return new CrearSolicitudCasoUso(servicio);
    }
}
