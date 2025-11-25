// backend/src/main/java/com/cafeleblanc/backend/repository/ProductoRepository.java
package com.cafeleblanc.backend.repository;

import com.cafeleblanc.backend.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findByActivoTrue();
}
