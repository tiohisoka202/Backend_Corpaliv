package com.corpaliv.contenidos;

import com.corpaliv.contenidos.controller.ContenidoController;
import com.corpaliv.contenidos.model.ServicioInclusion;
import com.corpaliv.contenidos.repository.ServicioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MsContenidosApplicationTests {

    @Mock
    private ServicioRepository repository;

    @InjectMocks
    private ContenidoController controller;

    private ServicioInclusion servicioDemo;

    @BeforeEach
    void setUp() {
        servicioDemo = new ServicioInclusion(
                "Taller de Estimulación Multisensorial",
                "Espacios adaptados",
                "PROGRAMA",
                true
        );
        servicioDemo.setId(1L);
    }

    @Test
    void listarPublicadosDebeRetornarServiciosActivos() {
        when(repository.findByPublicadoTrue()).thenReturn(List.of(servicioDemo));

        List<ServicioInclusion> resultado = controller.listarPublicados();

        assertEquals(1, resultado.size());
        assertEquals("Taller de Estimulación Multisensorial", resultado.get(0).getTitulo());
        verify(repository, times(1)).findByPublicadoTrue();
    }

    @Test
    void crearDebeGuardarYRetornarServicio() {
        when(repository.save(any(ServicioInclusion.class))).thenReturn(servicioDemo);

        ResponseEntity<ServicioInclusion> response = controller.crear(servicioDemo);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1L, response.getBody().getId());
        verify(repository, times(1)).save(any(ServicioInclusion.class));
    }
}