// backend/src/main/java/com/cafeleblanc/backend/model/Producto.java
package com.cafeleblanc.backend.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "productos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private String descripcion;

    private BigDecimal precio;

    private Integer stock;

    private String imagen;   // ruta de la imagen, ej: "src/imagenes/imagen1.png"

    private Boolean activo;

    private Instant creadoEn;
}
