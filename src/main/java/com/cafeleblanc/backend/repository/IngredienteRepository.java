// backend/src/main/java/com/cafeleblanc/backend/repository/IngredienteRepository.java
package com.cafeleblanc.backend.repository;

import com.cafeleblanc.backend.model.Ingrediente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IngredienteRepository extends JpaRepository<Ingrediente, Long> {
}
