package com.corpaliv.vinculacion.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "solicitud_colaboracion")
public class SolicitudColaboracion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombreContacto;
    private String rutOOrganizacion;
    private String email;
    private String telefono;
    private String tipoColaboracion;
    private String mensaje;
    private String estado = "RECIBIDA";
    private LocalDateTime fechaCreacion = LocalDateTime.now();

    public SolicitudColaboracion() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombreContacto() { return nombreContacto; }
    public void setNombreContacto(String nombreContacto) { this.nombreContacto = nombreContacto; }
    public String getRutOOrganizacion() { return rutOOrganizacion; }
    public void setRutOOrganizacion(String rutOOrganizacion) { this.rutOOrganizacion = rutOOrganizacion; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getTipoColaboracion() { return tipoColaboracion; }
    public void setTipoColaboracion(String tipoColaboracion) { this.tipoColaboracion = tipoColaboracion; }
    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }
}