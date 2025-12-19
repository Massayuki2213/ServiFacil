package com.back.servifacil.domain.pedido;

import com.back.servifacil.domain.categoria.Categoria;
import com.back.servifacil.domain.servico.Servico;
import com.back.servifacil.domain.usuario.Usuario;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Table(name = "pd_pedido")
@Entity(name = "Pedido")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "descricao_problema", columnDefinition = "TEXT")
    private String descricaoProblema;

    @Column(name = "data_agendamento")
    private LocalDateTime dataAgendamento;

    @Column(name = "valor_fechado")
    private BigDecimal valorFechado;

    @Enumerated(EnumType.STRING)
    private StatusPedido status; 

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_contratacao", nullable = false)
    private TipoContratacao tipoContratacao;

    @Version 
    private Long versao;

    private String cep;
    private String logradouro;
    private String numero;
    private String bairro;
    private String cidade;
    private String uf;


    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Usuario cliente; 

    @ManyToOne
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria; 

    @ManyToOne
    @JoinColumn(name = "prestador_id") 
    private Usuario prestador;

    @ManyToOne
    @JoinColumn(name = "servico_id") 
    private Servico servico; 
}