package com.corpaliv.contenidos.repository;

import com.corpaliv.contenidos.model.ServicioInclusion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ServicioRepository extends JpaRepository<ServicioInclusion, Long> {
    List<ServicioInclusion> findByPublicadoTrue();
}