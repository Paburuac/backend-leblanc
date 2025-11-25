// backend/src/main/java/com/cafeleblanc/backend/repository/UsuarioRepository.java
package com.cafeleblanc.backend.repository;

import com.cafeleblanc.backend.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmail(String email);

    boolean existsByEmail(String email);

    // ⬇⬇⬇ MÉTODO NUEVO PARA ARREGLAR LA CONTRASEÑA
    @Transactional
    @Modifying
    @Query("UPDATE Usuario u SET u.password = :password WHERE u.email = :email")
    void updatePasswordForEmail(@Param("password") String password, @Param("email") String email);
}
