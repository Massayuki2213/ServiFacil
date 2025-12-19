package com.back.servifacil.service;

import com.back.servifacil.domain.usuario.Usuario;
import com.back.servifacil.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service // Avisa ao Spring: "Aqui tem regras de negócio"
@RequiredArgsConstructor // O Lombok cria o construtor com as injeções de dependência automaticamente
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder; // Lembra dele no SecurityConfig?

    // 1. Regra para CRIAR usuário
    public Usuario criarUsuario(Usuario usuario) {
        // Regra 1: Não permitir e-mail duplicado
        if (repository.findByEmail(usuario.getEmail()).isPresent()) {
            throw new RuntimeException("Já existe um usuário com o e-mail: " + usuario.getEmail());
        }
        // Regra adicional: Não permitir CPF/CNPJ duplicado
        if (usuario.getCpfCnpj() != null && repository.existsByCpfCnpj(usuario.getCpfCnpj())) {
        throw new RuntimeException("Já existe um usuário com este CPF/CNPJ: " + usuario.getCpfCnpj());
        }
        // Regra 2: Criptografar a senha antes de salvar
        String senhaCriptografada = passwordEncoder.encode(usuario.getSenhaHash());
        usuario.setSenhaHash(senhaCriptografada);

        // Regra 3: Salvar
        return repository.save(usuario);
    }

    // 2. Regra para BUSCAR usuario por ID
    public Usuario buscarPorId(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com ID: " + id));
    }
    
    // 3. Listar todos (Para o admin ver)
    public List<Usuario> listarTodos() {
        return repository.findAll();
    }
}