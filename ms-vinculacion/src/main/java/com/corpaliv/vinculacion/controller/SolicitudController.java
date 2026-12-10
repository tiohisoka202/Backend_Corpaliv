package com.corpaliv.vinculacion.controller;

import com.corpaliv.vinculacion.model.SolicitudColaboracion;
import com.corpaliv.vinculacion.repository.SolicitudRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/solicitudes")
@CrossOrigin(origins = "*")
public class SolicitudController {

    private final SolicitudRepository repository;

    public SolicitudController(SolicitudRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<SolicitudColaboracion> listarTodas() {
        return repository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody SolicitudColaboracion solicitud) {
        if (solicitud.getNombreContacto() == null || solicitud.getNombreContacto().isBlank()) {
            return ResponseEntity.badRequest().body("El nombre es obligatorio");
        }
        boolean sinEmail = solicitud.getEmail() == null || solicitud.getEmail().isBlank();
        boolean sinTelefono = solicitud.getTelefono() == null || solicitud.getTelefono().isBlank();
        if (sinEmail && sinTelefono) {
            return ResponseEntity.badRequest().body("Debe ingresar al menos correo o teléfono");
        }

        solicitud.setEstado("RECIBIDA");
        solicitud.setFechaCreacion(LocalDateTime.now());
        return ResponseEntity.ok(repository.save(solicitud));
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<SolicitudColaboracion> actualizarEstado(@PathVariable Long id, @RequestParam String nuevoEstado) {
        return repository.findById(id)
                .map(sol -> {
                    sol.setEstado(nuevoEstado);
                    return ResponseEntity.ok(repository.save(sol));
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