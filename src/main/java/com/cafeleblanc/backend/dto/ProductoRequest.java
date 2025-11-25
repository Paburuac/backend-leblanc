// backend/src/main/java/com/cafeleblanc/backend/dto/ProductoRequest.java
package com.cafeleblanc.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductoRequest {

    @NotBlank
    private String nombre;

    // Descripción YA NO obligatoria
    private String descripcion;

    @NotNull
    private BigDecimal precio;

    @NotNull
    private Integer stock;

    // Imagen YA NO obligatoria
    private String imagen;
}
