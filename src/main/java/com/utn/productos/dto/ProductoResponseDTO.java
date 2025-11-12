package com.utn.productos.dto;

import com.utn.productos.model.Categoria;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO de respuesta para productos")
public class ProductoResponseDTO {

    @Schema(description = "Identificador del producto", example = "1")
    private Long id;

    @Schema(description = "Nombre del producto", example = "Teclado mecánico")
    private String nombre;

    @Schema(description = "Descripción del producto", example = "Teclado mecánico retroiluminado")
    private String descripcion;

    @Schema(description = "Precio del producto", example = "19999.99")
    private Double precio;

    @Schema(description = "Stock disponible", example = "10")
    private Integer stock;

    @Schema(description = "Categoría del producto", example = "ELECTRONICA")
    private Categoria categoria;

    public ProductoResponseDTO() {
    }

    public ProductoResponseDTO(Long id, String nombre, String descripcion, Double precio, Integer stock, Categoria categoria) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Double getPrecio() {
        return precio;
    }

    public Integer getStock() {
        return stock;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}
