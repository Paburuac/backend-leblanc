// backend/src/main/java/com/cafeleblanc/backend/dto/UsuarioResponse.java
package com.cafeleblanc.backend.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class UsuarioResponse {

    private Long id;
    private String nombre;
    private String apellido;
    private String email;
    private String rol; // "administrador", "empleado", "cliente"
}
