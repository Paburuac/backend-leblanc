// backend/src/main/java/com/cafeleblanc/backend/controller/AuthController.java
package com.cafeleblanc.backend.controller;

import com.cafeleblanc.backend.dto.*;
import com.cafeleblanc.backend.model.Usuario;
import com.cafeleblanc.backend.repository.UsuarioRepository;
import com.cafeleblanc.backend.security.JwtUtils;
import com.cafeleblanc.backend.service.UsuarioService;
import io.jsonwebtoken.Claims;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthController {

    private final JwtUtils jwtUtils;
    private final UsuarioService usuarioService;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;


    // =====================================================
    // ======================= DEBUG ========================
    // =====================================================
    // Para probar acceso directo por navegador
    @GetMapping("/debug/password")
    public String debugPassword() {
        return "DEBUG OK - Endpoint accesible por GET";
    }


    // =====================================================
    // ======================= REGISTER ====================
    // =====================================================
    @PostMapping("/register")
    public ResponseEntity<UsuarioResponse> register(
            @Valid @RequestBody RegisterRequest request
    ) {
        Usuario usuario = usuarioService.crearCliente(
                request.getNombre(),
                request.getApellido(),
                request.getEmail(),
                request.getPassword()
        );
        return ResponseEntity.ok(usuarioService.toResponse(usuario));
    }


    // =====================================================
    // ======================== LOGIN ======================
    // =====================================================
    @PostMapping("/login")
    public ResponseEntity<?> login(
            @Valid @RequestBody LoginRequest request
    ) {
        try {
            // 1) Buscar usuario en DB
            Usuario usuario = usuarioRepository.findByEmail(request.getEmail())
                    .orElseThrow(() -> new BadCredentialsException("Credenciales inválidas"));

            // 2) Comparar contraseña texto plano vs hash BCrypt
            if (!passwordEncoder.matches(request.getPassword(), usuario.getPassword())) {
                throw new BadCredentialsException("Credenciales inválidas");
            }

            // 3) Claims extras del JWT
            Map<String, Object> claims = Map.of(
                    "rol", usuario.getRol(),
                    "id", usuario.getId(),
                    "nombre", usuario.getNombre()
            );

            // 4) Crear token JWT
            String token = jwtUtils.generateToken(usuario.getEmail(), claims);

            // 5) Convertir usuario a DTO
            UsuarioResponse userDto = usuarioService.toResponse(usuario);

            // 6) Construir respuesta final
            LoginResponse response = LoginResponse.builder()
                    .token(token)
                    .usuario(userDto)
                    .build();

            return ResponseEntity.ok(response);

        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Credenciales inválidas"));
        }
    }


    // =====================================================
    // ========================== ME =======================
    // =====================================================
    @GetMapping("/me")
    public ResponseEntity<UsuarioResponse> me(
            @RequestHeader("Authorization") String authHeader
    ) {

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.badRequest().build();
        }

        String token = authHeader.substring(7);

        if (!jwtUtils.isTokenValid(token)) {
            return ResponseEntity.status(401).build();
        }

        Claims claims = jwtUtils.getAllClaims(token);
        String email = claims.getSubject();

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        return ResponseEntity.ok(usuarioService.toResponse(usuario));
    }
}
