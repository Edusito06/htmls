package com.ejemplo.validacion.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class Producto {

    @NotBlank(message = "El nombre del producto no puede estar vacío")
    @Size(max = 40, message = "El nombre no puede exceder los 40 caracteres")
    private String nombre;

    private BigDecimal precioUnitario;

    @Min(value = 0, message = "El stock no puede ser negativo")
    private Integer unidadesEnStock;

    public Producto() {
    }

    public Producto(String nombre, BigDecimal precioUnitario, Integer unidadesEnStock) {
        this.nombre = nombre;
        this.precioUnitario = precioUnitario;
        this.unidadesEnStock = unidadesEnStock;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public Integer getUnidadesEnStock() {
        return unidadesEnStock;
    }

    public void setUnidadesEnStock(Integer unidadesEnStock) {
        this.unidadesEnStock = unidadesEnStock;
    }
}
