package com.banco.sistema_creditos.infraestrucura.adaptador.entrada;

import com.banco.sistema_creditos.aplicacion.caso_uso.CrearSolicitudCasoUso;
import com.banco.sistema_creditos.dominio.modelo.Cliente;
import com.banco.sistema_creditos.dominio.modelo.SolicitudCredito;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/creditos")
public class SolicitudCreditoController {

    private final CrearSolicitudCasoUso crearSolicitudCasoUso;

    public SolicitudCreditoController(CrearSolicitudCasoUso crearSolicitudCasoUso) {
        this.crearSolicitudCasoUso = crearSolicitudCasoUso;
    }

    @PostMapping("/solicitar")
    public ResponseEntity<SolicitudCredito> crear(@RequestBody SolicitudCreditoRequest request) {
        //Convierto DTO a objetos de Dominio
        Cliente cliente = new Cliente(null, request.getClienteDni(), request.getClienteNombre(), request.getClienteIngresos(), request.getClientePuntaje());
        SolicitudCredito solicitud = new SolicitudCredito(null, cliente, request.getMonto(), request.getCuotas(), null, null, null);

        return ResponseEntity.ok(crearSolicitudCasoUso.ejecutar(solicitud));
    }
}
