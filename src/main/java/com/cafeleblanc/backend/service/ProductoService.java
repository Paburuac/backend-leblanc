// backend/src/main/java/com/cafeleblanc/backend/service/ProductoService.java
package com.cafeleblanc.backend.service;

import com.cafeleblanc.backend.dto.ProductoRequest;
import com.cafeleblanc.backend.model.Producto;
import com.cafeleblanc.backend.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;

    // SOLO activos
    public List<Producto> listarActivos() {
        return productoRepository.findByActivoTrue();
    }

    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    @SuppressWarnings("null")
    public Producto crear(ProductoRequest req) {
        Producto producto = Producto.builder()
                .nombre(req.getNombre())
                .descripcion(req.getDescripcion())
                .precio(req.getPrecio())
                .stock(req.getStock())
                .imagen(req.getImagen())
                .activo(true)
                .creadoEn(Instant.now())
                .build();

        return productoRepository.save(producto);
    }

    @SuppressWarnings("null")
    public Producto actualizar(Long id, ProductoRequest req) {

        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        producto.setNombre(req.getNombre());
        producto.setDescripcion(req.getDescripcion());
        producto.setPrecio(req.getPrecio());
        producto.setStock(req.getStock());
        producto.setImagen(req.getImagen());

        return productoRepository.save(producto);
    }

    @SuppressWarnings("null")
    public void eliminarLogico(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        producto.setActivo(false);
        productoRepository.save(producto);
    }

    @SuppressWarnings("null")
    public void restaurar(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        producto.setActivo(true);
        productoRepository.save(producto);
    }
}
