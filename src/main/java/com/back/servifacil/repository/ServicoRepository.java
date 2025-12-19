package com.back.servifacil.repository;

import com.back.servifacil.domain.servico.Servico;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface ServicoRepository extends JpaRepository<Servico, UUID> {
    
    List<Servico> findByPrestadorId(UUID prestadorId);
    
    List<Servico> findByCategoriaIdAndAtivoTrue(Integer categoriaId);
}