package com.Luis.ReservaAulas_Luis.repository;

import com.Luis.ReservaAulas_Luis.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
}