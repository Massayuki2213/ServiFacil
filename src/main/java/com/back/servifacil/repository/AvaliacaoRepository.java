package com.back.servifacil.repository;

import com.back.servifacil.domain.avaliacao.Avaliacao;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface AvaliacaoRepository extends JpaRepository<Avaliacao, UUID> {
    
    List<Avaliacao> findByPedidoId(UUID pedidoId);
}