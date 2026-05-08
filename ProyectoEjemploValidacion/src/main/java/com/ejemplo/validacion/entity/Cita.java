package com.ejemplo.validacion.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Entity
@Table(name = "citas")
public class Cita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Debe seleccionar una mascota")
    @ManyToOne
    @JoinColumn(name = "mascota_id")
    private Mascota mascota;

    @NotNull(message = "Debe seleccionar una especialidad")
    @ManyToOne
    @JoinColumn(name = "especialidad_id")
    private Especialidad especialidad;

    @NotNull(message = "La fecha no puede estar vacía")
    @FutureOrPresent(message = "La cita no puede estar en el pasado")
    @Column(nullable = false)
    private LocalDate fecha;

    @NotBlank(message = "Debe ingresar un motivo para la cita")
    @Size(max = 200, message = "El motivo no puede exceder 200 caracteres")
    @Column(nullable = false, length = 200)
    private String motivo;

    @Column(length = 20)
    private String estado = "Pendiente";

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public Especialidad getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(Especialidad especialidad) {
        this.especialidad = especialidad;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
