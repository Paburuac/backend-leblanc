// backend/src/main/java/com/cafeleblanc/backend/dto/VentaRequest.java
package com.cafeleblanc.backend.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VentaRequest {

    @NotNull
    private Long productoId;

    @NotNull
    private Integer cantidad;

    private String pago; // opcional
}
