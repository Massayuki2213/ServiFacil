package com.back.servifacil.repository;

import com.back.servifacil.domain.pedido.Pedido;
import com.back.servifacil.domain.usuario.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface PedidoRepository extends JpaRepository<Pedido, UUID> {
    
    List<Pedido> findByCliente(Usuario cliente);

    List<Pedido> findByPrestador(Usuario prestador);
}