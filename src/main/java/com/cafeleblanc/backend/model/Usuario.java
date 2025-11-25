// backend/src/main/java/com/cafeleblanc/backend/model/Usuario.java
package com.cafeleblanc.backend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "usuarios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private String apellido;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    /**
     * rol en texto tal como lo usas en el frontend:
     * "administrador", "empleado", "cliente"
     */
    @Column(nullable = false)
    private String rol;
}
