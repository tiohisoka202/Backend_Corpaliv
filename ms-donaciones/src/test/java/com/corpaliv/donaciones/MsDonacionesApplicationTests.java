package com.corpaliv.donaciones;

import com.corpaliv.donaciones.controller.DonacionController;
import com.corpaliv.donaciones.model.Donacion;
import com.corpaliv.donaciones.repository.DonacionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MsDonacionesApplicationTests {

    @Mock
    private DonacionRepository repository;

    @InjectMocks
    private DonacionController controller;

    private Donacion donacionValida;

    @BeforeEach
    void setUp() {
        donacionValida = new Donacion();
        donacionValida.setId(1L);
        donacionValida.setNombreDonante("María González");
        donacionValida.setEmail("maria@correo.cl");
        donacionValida.setMonto(10000);
        donacionValida.setMetodoPago("TARJETA");
    }

    @Test
    void registrarDonacionConMontoInvalidoDebeRetornarBadRequest() {
        donacionValida.setMonto(0);

        ResponseEntity<?> response = controller.registrarDonacion(donacionValida);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        verify(repository, never()).save(any());
    }

    @Test
    void registrarDonacionConTarjetaDebeAprobarYAsignarFecha() {
        when(repository.save(any(Donacion.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ResponseEntity<?> response = controller.registrarDonacion(donacionValida);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        Donacion guardada = (Donacion) response.getBody();
        assertNotNull(guardada);
        assertEquals("APROBADA", guardada.getEstado());
        assertNotNull(guardada.getFechaCreacion());
    }

    @Test
    void registrarDonacionConTransferenciaDebeQuedarPendiente() {
        donacionValida.setMetodoPago("TRANSFERENCIA");
        when(repository.save(any(Donacion.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ResponseEntity<?> response = controller.registrarDonacion(donacionValida);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        Donacion guardada = (Donacion) response.getBody();
        assertNotNull(guardada);
        assertEquals("TRANSFERENCIA", guardada.getMetodoPago());
        assertEquals("PENDIENTE_TRANSFERENCIA", guardada.getEstado());
    }

    @Test
    void obtenerTotalRecaudadoDebeSumarSoloAprobadas() {
        Donacion aprobada = new Donacion();
        aprobada.setEstado("APROBADA");
        aprobada.setMonto(15000);

        Donacion pendiente = new Donacion();
        pendiente.setEstado("PENDIENTE_TRANSFERENCIA");
        pendiente.setMonto(50000);

        when(repository.findAll()).thenReturn(List.of(aprobada, pendiente));

        ResponseEntity<Integer> response = controller.obtenerTotalRecaudado();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(15000, response.getBody());
    }

    @Test
    void confirmarTransferenciaInexistenteDebeRetornarNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        ResponseEntity<Donacion> response = controller.confirmarTransferencia(99L);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void eliminarDonacionExistenteDebeRetornarNoContent() {
        when(repository.existsById(1L)).thenReturn(true);

        ResponseEntity<Void> response = controller.eliminar(1L);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(repository, times(1)).deleteById(1L);
    }
}