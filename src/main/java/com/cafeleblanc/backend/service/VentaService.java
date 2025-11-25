package com.cafeleblanc.backend.service;

import com.cafeleblanc.backend.dto.ResumenMensualResponse;
import com.cafeleblanc.backend.dto.VentaRequest;
import com.cafeleblanc.backend.model.Producto;
import com.cafeleblanc.backend.model.Venta;
import com.cafeleblanc.backend.repository.ProductoRepository;
import com.cafeleblanc.backend.repository.VentaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VentaService {

    private final VentaRepository ventaRepository;
    private final ProductoRepository productoRepository;

    @SuppressWarnings("null") // ← elimina warning de getProductoId() y findById()
    public Venta registrarVenta(VentaRequest req, String registradoPor) {
        Producto producto = productoRepository.findById(req.getProductoId())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        if (producto.getStock() < req.getCantidad()) {
            throw new RuntimeException("Stock insuficiente");
        }

        producto.setStock(producto.getStock() - req.getCantidad());
        productoRepository.save(producto);

        BigDecimal precioUnitario = producto.getPrecio();
        BigDecimal total = precioUnitario.multiply(BigDecimal.valueOf(req.getCantidad()));

        Venta venta = Venta.builder()
                .producto(producto)
                .cantidad(req.getCantidad())
                .precioUnitario(precioUnitario)
                .total(total)
                .pago(req.getPago())
                .registradoPor(registradoPor)
                .creadoEn(Instant.now())
                .build();

        return ventaRepository.save(venta);
    }

    public List<Venta> listarTodas() {
        return ventaRepository.findAll();
    }

    public ResumenMensualResponse resumenUltimos30Dias() {
        Instant desde = Instant.now().minus(30, ChronoUnit.DAYS);
        List<Venta> ventas = ventaRepository.findByCreadoEnAfter(desde);

        long cantidadVentas = ventas.size();
        long totalUnidades = ventas.stream()
                .mapToLong(v -> v.getCantidad().longValue())
                .sum();
        BigDecimal totalMonto = ventas.stream()
                .map(Venta::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return ResumenMensualResponse.builder()
                .cantidadVentas(cantidadVentas)
                .totalUnidades(totalUnidades)
                .totalMonto(totalMonto)
                .build();
    }
}
