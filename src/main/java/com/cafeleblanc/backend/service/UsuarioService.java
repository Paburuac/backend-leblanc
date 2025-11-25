package com.cafeleblanc.backend.service;

import com.cafeleblanc.backend.dto.UsuarioResponse;
import com.cafeleblanc.backend.model.Usuario;
import com.cafeleblanc.backend.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @SuppressWarnings("null") // quita warning por save(...)
    public Usuario crearCliente(String nombre, String apellido, String email, String rawPassword) {
        if (usuarioRepository.existsByEmail(email)) {
            throw new RuntimeException("El email ya está registrado");
        }
        Usuario usuario = Usuario.builder()
                .nombre(nombre)
                .apellido(apellido)
                .email(email)
                .password(passwordEncoder.encode(rawPassword))
                .rol("cliente") // por defecto
                .build();
        return usuarioRepository.save(usuario);
    }

    public UsuarioResponse toResponse(Usuario u) {
        return UsuarioResponse.builder()
                .id(u.getId())
                .nombre(u.getNombre())
                .apellido(u.getApellido())
                .email(u.getEmail())
                .rol(u.getRol())
                .build();
    }

    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    @SuppressWarnings("null") // quita warning por save(...)
    public Usuario crearUsuario(Usuario usuario, String rawPassword) {
        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new RuntimeException("El email ya está registrado");
        }
        usuario.setPassword(passwordEncoder.encode(rawPassword));
        return usuarioRepository.save(usuario);
    }

    @SuppressWarnings("null") // quita warning por save(...)
    public Usuario actualizar(Long id, Usuario patch) {
        Usuario existente = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        if (patch.getNombre() != null) existente.setNombre(patch.getNombre());
        if (patch.getApellido() != null) existente.setApellido(patch.getApellido());
        if (patch.getRol() != null) existente.setRol(patch.getRol());
        return usuarioRepository.save(existente);
    }

    @SuppressWarnings("null") // quita warning por deleteById(...)
    public void eliminar(Long id) {
        usuarioRepository.deleteById(id);
    }
}
