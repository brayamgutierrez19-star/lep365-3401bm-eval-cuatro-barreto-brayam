package co.edu.iutepal.biblioteca_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class PrestamoRequest {

    @NotNull(message = "El ID del material es obligatorio")
    private Long materialId;

    @NotBlank(message = "El usuario es obligatorio")
    private String usuario;

    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;

    public PrestamoRequest() {
    }

    public PrestamoRequest(Long materialId, String usuario, LocalDate fechaPrestamo, LocalDate fechaDevolucion) {
        this.materialId = materialId;
        this.usuario = usuario;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
    }

    public Long getMaterialId() { return materialId; }
    public void setMaterialId(Long materialId) { this.materialId = materialId; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public LocalDate getFechaPrestamo() { return fechaPrestamo; }
    public void setFechaPrestamo(LocalDate fechaPrestamo) { this.fechaPrestamo = fechaPrestamo; }

    public LocalDate getFechaDevolucion() { return fechaDevolucion; }
    public void setFechaDevolucion(LocalDate fechaDevolucion) { this.fechaDevolucion = fechaDevolucion; }
}