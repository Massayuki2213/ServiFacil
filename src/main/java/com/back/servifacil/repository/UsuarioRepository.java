package com.back.servifacil.repository;

import com.back.servifacil.domain.usuario.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface UsuarioRepository extends JpaRepository<Usuario, UUID> {
   
    Optional<Usuario> findByEmail(String email);

    boolean existsByCpfCnpj(String cpfCnpj);
}