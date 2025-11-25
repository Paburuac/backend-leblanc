// backend/src/main/java/com/cafeleblanc/backend/repository/VentaRepository.java
package com.cafeleblanc.backend.repository;

import com.cafeleblanc.backend.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface VentaRepository extends JpaRepository<Venta, Long> {

    List<Venta> findByCreadoEnAfter(Instant desde);
}
