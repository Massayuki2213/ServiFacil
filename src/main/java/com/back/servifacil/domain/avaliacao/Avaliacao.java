package com.back.servifacil.domain.avaliacao;

import com.back.servifacil.domain.pedido.Pedido;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Table(name = "tb_avaliacoes") // Nome exato da tabela no banco
@Entity(name = "Avaliacao")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Avaliacao {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private Integer nota; // 1 a 5

    @Column(columnDefinition = "TEXT")
    private String comentario;

    @CreationTimestamp // O Hibernate preenche a data atual automaticamente ao salvar
    @Column(name = "data_avaliacao")
    private LocalDateTime dataAvaliacao;

    // --- RELACIONAMENTO ---
    
    @OneToOne // Um pedido só tem uma avaliação
    @JoinColumn(name = "pedido_id", nullable = false, unique = true)
    private Pedido pedido;
}
