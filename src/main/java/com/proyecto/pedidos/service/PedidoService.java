package com.proyecto.pedidos.service;

import com.proyecto.pedidos.dto.PedidoResponse;

import org.springframework.data.domain.Page;

import com.proyecto.pedidos.dto.PedidoRequest;
public interface PedidoService {

    PedidoResponse crearPedido(PedidoRequest request);

    PedidoResponse buscarId(Long id);

    Page<PedidoResponse> obtenerTodosLosPedidos(Pageable pageable);

    void eliminarPedido(Long id);
}
