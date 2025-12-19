package com.back.servifacil.repository;

import com.back.servifacil.domain.categoria.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
    // Exemplo: Buscar categoria pelo nome para ver se já existe
    boolean existsByNome(String nome);
}