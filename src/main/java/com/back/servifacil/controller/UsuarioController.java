package com.back.servifacil.controller;

import com.back.servifacil.controller.dto.UsuarioCreateDTO;
import com.back.servifacil.domain.usuario.Usuario;
import com.back.servifacil.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService service;

    @PostMapping
    // Mudamos aqui: Recebe DTO, não Entidade direta
    public ResponseEntity<Usuario> criar(@RequestBody UsuarioCreateDTO dto) {
        
        // 1. Converter DTO para Entidade (Mapeamento manual simples)
        Usuario usuarioParaSalvar = Usuario.builder()
                .nome(dto.getNome())
                .email(dto.getEmail())
                .senhaHash(dto.getSenha()) // Passamos a senha pura para o campo hash temporariamente
                .cpfCnpj(dto.getCpfCnpj())
                .telefone(dto.getTelefone())
                .tipoUsuario(dto.getTipoUsuario())
                .cidade(dto.getCidade())
                .build();

        // 2. Chamar o serviço (que vai criptografar a senha e gerar o ID)
        Usuario novoUsuario = service.criarUsuario(usuarioParaSalvar);

        return ResponseEntity.status(HttpStatus.CREATED).body(novoUsuario);
    }

    @GetMapping
    public ResponseEntity<List<Usuario>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }
}