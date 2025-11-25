// backend/src/main/java/com/cafeleblanc/backend/config/DataLoader.java
package com.cafeleblanc.backend.config;

import com.cafeleblanc.backend.model.Usuario;
import com.cafeleblanc.backend.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @SuppressWarnings("null")   // <- esto silencia el warning de null-safety
    public void run(String... args) {
        if (usuarioRepository.count() == 0) {
            Usuario admin = Usuario.builder()
                    .nombre("Admin")
                    .apellido("System")
                    .email("admin@leblanc.cl")
                    .password(passwordEncoder.encode("Futaba123"))
                    .rol("administrador")
                    .build();

            Usuario empleado = Usuario.builder()
                    .nombre("Staff")
                    .apellido("Worker")
                    .email("empleado@leblanc.cl")
                    .password(passwordEncoder.encode("joker123"))
                    .rol("empleado")
                    .build();

            usuarioRepository.save(admin);
            usuarioRepository.save(empleado);
        }
    }
}
