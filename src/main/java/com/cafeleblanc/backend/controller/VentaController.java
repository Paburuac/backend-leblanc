// backend/src/main/java/com/cafeleblanc/backend/controller/VentaController.java
package com.cafeleblanc.backend.controller;

import com.cafeleblanc.backend.dto.ResumenMensualResponse;
import com.cafeleblanc.backend.dto.VentaRequest;
import com.cafeleblanc.backend.model.Venta;
import com.cafeleblanc.backend.service.VentaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ventas")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class VentaController {

    private final VentaService ventaService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','EMPLEADO')")
    public List<Venta> listarTodas() {
        return ventaService.listarTodas();
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','EMPLEADO')")
    public ResponseEntity<Venta> registrar(
            @Valid @RequestBody VentaRequest request,
            Authentication authentication
    ) {
        String registradoPor = authentication != null ? authentication.getName() : "desconocido";
        return ResponseEntity.ok(ventaService.registrarVenta(request, registradoPor));
    }

    @GetMapping("/resumen-mensual")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','EMPLEADO')")
    public ResumenMensualResponse resumenMensual() {
        return ventaService.resumenUltimos30Dias();
    }
}
