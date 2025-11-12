package com.utn.productos.controller;

import com.utn.productos.dto.ActualizarStockDTO;
import com.utn.productos.dto.ProductoDTO;
import com.utn.productos.dto.ProductoResponseDTO;
import com.utn.productos.exception.ProductoNotFoundException;
import com.utn.productos.model.Categoria;
import com.utn.productos.model.Producto;
import com.utn.productos.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@Tag(name = "Productos", description = "API REST para gestión de productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    @Operation(summary = "Listar todos los productos",
            description = "Retorna la lista completa de productos")
    @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente")
    public ResponseEntity<List<ProductoResponseDTO>> obtenerTodos() {
        List<ProductoResponseDTO> respuesta =
                productoService.mapToResponseDTOList(productoService.obtenerTodos());
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener producto por ID",
            description = "Retorna un producto específico por su identificador")
    @ApiResponse(responseCode = "200", description = "Producto encontrado")
    @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    public ResponseEntity<ProductoResponseDTO> obtenerPorId(@PathVariable Long id) {
        Producto producto = productoService.obtenerPorId(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));
        return ResponseEntity.ok(productoService.mapToResponseDTO(producto));
    }

    @GetMapping("/categoria/{categoria}")
    @Operation(summary = "Listar productos por categoría",
            description = "Filtra productos según la categoría indicada")
    @ApiResponse(responseCode = "200", description = "Listado filtrado obtenido correctamente")
    public ResponseEntity<List<ProductoResponseDTO>> obtenerPorCategoria(@PathVariable String categoria) {
        Categoria cat = Categoria.valueOf(categoria.toUpperCase());
        List<ProductoResponseDTO> respuesta =
                productoService.mapToResponseDTOList(productoService.obtenerPorCategoria(cat));
        return ResponseEntity.ok(respuesta);
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo producto",
            description = "Crea un nuevo producto a partir de los datos enviados")
    @ApiResponse(responseCode = "201", description = "Producto creado correctamente",
            content = @Content(schema = @Schema(implementation = ProductoResponseDTO.class)))
    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    public ResponseEntity<ProductoResponseDTO> crearProducto(@Valid @RequestBody ProductoDTO dto) {
        Producto entidad = productoService.mapToEntity(dto);
        Producto creado = productoService.crearProducto(entidad);
        ProductoResponseDTO respuesta = productoService.mapToResponseDTO(creado);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un producto existente",
            description = "Actualiza completamente un producto identificado por su ID")
    @ApiResponse(responseCode = "200", description = "Producto actualizado correctamente")
    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    public ResponseEntity<ProductoResponseDTO> actualizarProducto(@PathVariable Long id,
                                                                  @Valid @RequestBody ProductoDTO dto) {
        Producto entidadActualizada = productoService.mapToEntity(dto);
        Producto actualizado = productoService.actualizarProducto(id, entidadActualizada);
        ProductoResponseDTO respuesta = productoService.mapToResponseDTO(actualizado);
        return ResponseEntity.ok(respuesta);
    }

    @PatchMapping("/{id}/stock")
    @Operation(summary = "Actualizar el stock de un producto",
            description = "Actualiza solo el stock del producto indicado")
    @ApiResponse(responseCode = "200", description = "Stock actualizado correctamente")
    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    public ResponseEntity<ProductoResponseDTO> actualizarStock(@PathVariable Long id,
                                                               @Valid @RequestBody ActualizarStockDTO dto) {
        Producto actualizado = productoService.actualizarStock(id, dto.getStock());
        ProductoResponseDTO respuesta = productoService.mapToResponseDTO(actualizado);
        return ResponseEntity.ok(respuesta);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un producto",
            description = "Elimina un producto por su ID")
    @ApiResponse(responseCode = "204", description = "Producto eliminado correctamente")
    @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        productoService.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }
}
