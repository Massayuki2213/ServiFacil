package com.back.servifacil.domain.servico;

import com.back.servifacil.domain.categoria.Categoria;
import com.back.servifacil.domain.usuario.Usuario;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Table(name = "sr_servico") // Nome exato da tabela no banco
@Entity(name = "Servico")
@Data 
@NoArgsConstructor //
@AllArgsConstructor 
@Builder
public class Servico {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID) // UUID automático
    private UUID id;

    @Column(length = 50)
    private String titulo;

    @Column(length = 50)
    private String descricao;

    @Column(name = "preco_medio")
    private BigDecimal precoMedio; // BigDecimal é obrigatório para dinheiro (evita erros de arredondamento)

    @Builder.Default // Garante que o Lombok respeite o valor padrão
    private Boolean ativo = true; // Já nasce ativo, igual ao default do banco

    // --- RELACIONAMENTOS (Foreign Keys) ---

    @ManyToOne // Vários serviços podem ter UM prestador
    @JoinColumn(name = "prestador_id", nullable = false) // A coluna FK na tabela sr_servico
    private Usuario prestador;

    @ManyToOne // Vários serviços podem ser de UMA categoria
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;
}