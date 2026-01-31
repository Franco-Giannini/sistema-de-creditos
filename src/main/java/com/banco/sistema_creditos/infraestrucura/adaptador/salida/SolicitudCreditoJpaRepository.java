package com.banco.sistema_creditos.infraestrucura.adaptador.salida;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SolicitudCreditoJpaRepository extends JpaRepository<SolicitudCreditoEntity, Long> {
}
