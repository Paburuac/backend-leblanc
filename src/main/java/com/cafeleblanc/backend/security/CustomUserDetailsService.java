// backend/src/main/java/com/cafeleblanc/backend/security/CustomUserDetailsService.java
package com.cafeleblanc.backend.security;

import com.cafeleblanc.backend.model.Usuario;
import com.cafeleblanc.backend.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        // Rol tal cual está en la BD ("administrador", "empleado", "cliente")
        String rol = usuario.getRol();
        if (rol == null || rol.isBlank()) {
            rol = "cliente";
        }

        return new User(
                usuario.getEmail(),
                usuario.getPassword(), // ❗ No tocar el hash
                List.of(new SimpleGrantedAuthority("ROLE_" + rol.toUpperCase()))
        );
    }
}
