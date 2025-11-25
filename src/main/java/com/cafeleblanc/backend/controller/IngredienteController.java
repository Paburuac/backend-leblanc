// backend/src/main/java/com/cafeleblanc/backend/controller/IngredienteController.java
package com.cafeleblanc.backend.controller;

import com.cafeleblanc.backend.model.Ingrediente;
import com.cafeleblanc.backend.service.IngredienteService;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ingredientes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class IngredienteController {

    private final IngredienteService ingredienteService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','EMPLEADO')")
    public List<Ingrediente> listar() {
        return ingredienteService.listar();
    }

    @PutMapping("/{id}/stock")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','EMPLEADO')")
    public ResponseEntity<Ingrediente> actualizarStock(
            @PathVariable Long id,
            @RequestBody StockRequest req
    ) {
        return ResponseEntity.ok(
                ingredienteService.actualizarStock(id, req.getStock())
        );
    }

    @PostMapping("/{id}/ordenar")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','EMPLEADO')")
    public ResponseEntity<Ingrediente> ordenarMas(
            @PathVariable Long id,
            @RequestBody CantidadRequest req
    ) {
        return ResponseEntity.ok(
                ingredienteService.ordenarMas(id, req.getCantidad())
        );
    }

    @Getter
    @Setter
    public static class StockRequest {
        @NotNull
        private Integer stock;
    }

    @Getter
    @Setter
    public static class CantidadRequest {
        @NotNull
        private Integer cantidad;
    }
}
