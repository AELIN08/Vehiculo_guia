package com.aerodesign.vehiculo_guia.repository;

import com.aerodesign.vehiculo_guia.model.ControlCommand;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ControlCommandRepository extends JpaRepository<ControlCommand, Long> {
    Optional<ControlCommand> findFirstByConsumidoFalseOrderByIdAsc();
}
