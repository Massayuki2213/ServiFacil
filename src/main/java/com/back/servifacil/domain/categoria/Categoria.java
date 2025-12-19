package com.back.servifacil.domain.categoria;

import jakarta.persistence.*;
import lombok.*;

@Table(name = "ct_categoria") // Nome exato da tabela no banco
@Entity(name = "Categoria")
@Data // Lombok faz os Getters e Setters
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // <--- ATENÇÃO: Use IDENTITY porque no banco é SERIAL
    private Integer id;

    @Column(nullable = false, unique = true, length = 50)
    private String nome;

    @Column(columnDefinition = "TEXT") // Mapeia para o tipo TEXT do Postgres (String infinita)
    private String icone;
}