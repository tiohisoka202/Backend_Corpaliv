package com.corpaliv.vinculacion.repository;

import com.corpaliv.vinculacion.model.SolicitudColaboracion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SolicitudRepository extends JpaRepository<SolicitudColaboracion, Long> {
}