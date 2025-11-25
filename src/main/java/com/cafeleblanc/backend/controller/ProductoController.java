// backend/src/main/java/com/cafeleblanc/backend/controller/ProductoController.java
package com.cafeleblanc.backend.controller;

import com.cafeleblanc.backend.dto.ProductoRequest;
import com.cafeleblanc.backend.model.Producto;
import com.cafeleblanc.backend.service.ProductoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProductoController {

    private final ProductoService productoService;

    // ---------------- LISTAR ----------------

    @GetMapping
    public List<Producto> listarActivos() {
        return productoService.listarActivos();
    }

    @GetMapping("/todos")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','EMPLEADO')")
    public List<Producto> listarTodos() {
        return productoService.listarTodos();
    }

    // ---------------- CREAR ----------------

    @PostMapping
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public ResponseEntity<Producto> crear(@Valid @RequestBody ProductoRequest request) {
        return ResponseEntity.ok(productoService.crear(request));
    }

    // ---------------- ACTUALIZAR ----------------

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','EMPLEADO')")
    public ResponseEntity<Producto> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ProductoRequest request
    ) {
        Producto actualizado = productoService.actualizar(id, request);
        return ResponseEntity.ok(actualizado);
    }

    // ---------------- BAJA LÓGICA ----------------

    @PatchMapping("/{id}/eliminar")
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public ResponseEntity<Void> eliminarLogico(@PathVariable Long id) {
        productoService.eliminarLogico(id);
        return ResponseEntity.noContent().build();
    }

    // ---------------- RESTAURAR ----------------

    @PatchMapping("/{id}/restaurar")
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public ResponseEntity<Void> restaurar(@PathVariable Long id) {
        productoService.restaurar(id);
        return ResponseEntity.noContent().build();
    }
}
