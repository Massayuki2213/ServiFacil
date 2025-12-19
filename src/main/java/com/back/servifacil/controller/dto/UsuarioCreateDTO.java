package com.back.servifacil.controller.dto;

import com.back.servifacil.domain.usuario.TipoUsuario;
import lombok.Data;

@Data
public class UsuarioCreateDTO {
    // NÃO TEM O ID AQUI (Isso resolve seu problema)
    
    private String nome;
    private String email;
    private String senha; // Recebemos a senha "pura" aqui
    private String cpfCnpj;
    private String telefone;
    private TipoUsuario tipoUsuario;
    private String cidade;
}