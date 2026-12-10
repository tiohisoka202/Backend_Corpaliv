package com.corpaliv.donaciones.repository;

import com.corpaliv.donaciones.model.Donacion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DonacionRepository extends JpaRepository<Donacion, Long> {
}