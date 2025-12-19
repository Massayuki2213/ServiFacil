package com.back.servifacil.domain.usuario;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import lombok.*;
import jakarta.persistence.Id;


import java.util.UUID;

@Table(name = "us_usuario")
@Entity(name = "Usuario")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String nome;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(name = "senha_hash", nullable = false) 
    private String senhaHash;

    @Column(name = "cpf_cnpj", length = 18)
    private String cpfCnpj;

    private String telefone;

    @Enumerated(EnumType.STRING) 
    @Column(name = "tipo_usuario")
    private TipoUsuario tipoUsuario;

    private String cidade;
}
