package com.ejemplo.validacion.repository;

import com.ejemplo.validacion.entity.Cita;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CitaRepository extends JpaRepository<Cita, Integer> {
}
