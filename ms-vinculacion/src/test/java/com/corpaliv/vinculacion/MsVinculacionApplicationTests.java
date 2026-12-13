package com.corpaliv.vinculacion;

import com.corpaliv.vinculacion.controller.SolicitudController;
import com.corpaliv.vinculacion.model.SolicitudColaboracion;
import com.corpaliv.vinculacion.repository.SolicitudRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MsVinculacionApplicationTests {

    @Mock
    private SolicitudRepository repository;

    @InjectMocks
    private SolicitudController controller;

    private SolicitudColaboracion solicitudValida;

    @BeforeEach
    void setUp() {
        solicitudValida = new SolicitudColaboracion();
        solicitudValida.setId(1L);
        solicitudValida.setNombreContacto("Juan Pérez");
        solicitudValida.setEmail("juan@corpaliv.cl");
        solicitudValida.setTipoColaboracion("VOLUNTARIADO");
    }

    @Test
    void crearSinContactoDebeRetornarBadRequest() {
        solicitudValida.setEmail("");
        solicitudValida.setTelefono("");

        ResponseEntity<?> response = controller.crear(solicitudValida);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        verify(repository, never()).save(any());
    }

    @Test
    void crearSolicitudValidaDebeAsignarEstadoRecibidaYFecha() {
        when(repository.save(any(SolicitudColaboracion.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ResponseEntity<?> response = controller.crear(solicitudValida);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        SolicitudColaboracion guardada = (SolicitudColaboracion) response.getBody();
        assertNotNull(guardada);
        assertEquals("RECIBIDA", guardada.getEstado());
        assertNotNull(guardada.getFechaCreacion());
    }

    @Test
    void actualizarEstadoInexistenteDebeRetornarNotFound() {
        when(repository.findById(50L)).thenReturn(Optional.empty());

        ResponseEntity<SolicitudColaboracion> response = controller.actualizarEstado(50L, "APROBADA");

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void eliminarInexistenteDebeRetornarNotFound() {
        when(repository.existsById(50L)).thenReturn(false);

        ResponseEntity<Void> response = controller.eliminar(50L);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(repository, never()).deleteById(any());
    }
}