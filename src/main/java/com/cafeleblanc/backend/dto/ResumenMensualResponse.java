// backend/src/main/java/com/cafeleblanc/backend/dto/ResumenMensualResponse.java
package com.cafeleblanc.backend.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
public class ResumenMensualResponse {

    private Long cantidadVentas;
    private Long totalUnidades;
    private BigDecimal totalMonto;
}
