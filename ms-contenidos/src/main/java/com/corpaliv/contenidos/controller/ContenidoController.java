package com.corpaliv.contenidos.controller;

import com.corpaliv.contenidos.model.ServicioInclusion;
import com.corpaliv.contenidos.repository.ServicioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/contenidos")
@CrossOrigin(origins = "*")
public class ContenidoController {

    private final ServicioRepository repository;

    public ContenidoController(ServicioRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<ServicioInclusion> listarPublicados() {
        return repository.findByPublicadoTrue();
    }

    @PostMapping
    public ResponseEntity<ServicioInclusion> crear(@RequestBody ServicioInclusion servicio) {
        return ResponseEntity.ok(repository.save(servicio));
    }
}