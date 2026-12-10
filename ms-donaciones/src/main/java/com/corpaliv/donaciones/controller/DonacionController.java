package com.corpaliv.donaciones.controller;

import com.corpaliv.donaciones.model.Donacion;
import com.corpaliv.donaciones.repository.DonacionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/donaciones")
@CrossOrigin(origins = "*")
public class DonacionController {

    private final DonacionRepository repository;

    public DonacionController(DonacionRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Donacion> listarTodas() {
        return repository.findAll();
    }

    @GetMapping("/total-recaudado")
    public ResponseEntity<Integer> obtenerTotalRecaudado() {
        int total = repository.findAll().stream()
                .filter(d -> "APROBADA".equals(d.getEstado()))
                .mapToInt(d -> d.getMonto() != null ? d.getMonto() : 0)
                .sum();
        return ResponseEntity.ok(total);
    }

    @PostMapping
    public ResponseEntity<?> registrarDonacion(@RequestBody Donacion donacion) {
        if (donacion.getNombreDonante() == null || donacion.getNombreDonante().isBlank()) {
            return ResponseEntity.badRequest().body("El nombre del donante es obligatorio");
        }
        if (donacion.getEmail() == null || donacion.getEmail().isBlank()) {
            return ResponseEntity.badRequest().body("El correo electrónico es obligatorio");
        }
        if (donacion.getMonto() == null || donacion.getMonto() <= 0) {
            return ResponseEntity.badRequest().body("El monto debe ser mayor a 0");
        }

        if ("TARJETA".equalsIgnoreCase(donacion.getMetodoPago())) {
            donacion.setEstado("APROBADA");
        } else {
            donacion.setMetodoPago("TRANSFERENCIA");
            donacion.setEstado("PENDIENTE_TRANSFERENCIA");
        }

        donacion.setFechaCreacion(LocalDateTime.now());
        return ResponseEntity.ok(repository.save(donacion));
    }

    @PutMapping("/{id}/confirmar")
    public ResponseEntity<Donacion> confirmarTransferencia(@PathVariable Long id) {
        return repository.findById(id)
                .map(don -> {
                    don.setEstado("APROBADA");
                    return ResponseEntity.ok(repository.save(don));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}