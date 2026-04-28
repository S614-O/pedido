package com.proyecto.pedidos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.pedidos.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long>{

}
