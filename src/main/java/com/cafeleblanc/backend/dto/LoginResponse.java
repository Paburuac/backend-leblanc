// backend/src/main/java/com/cafeleblanc/backend/dto/LoginResponse.java
package com.cafeleblanc.backend.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class LoginResponse {

    private String token;
    private UsuarioResponse usuario;
}
