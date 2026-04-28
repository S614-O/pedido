package com.proyecto.pedidos.service.serviceImpl;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.proyecto.pedidos.dto.PedidoRequest;
import com.proyecto.pedidos.dto.PedidoResponse;
import com.proyecto.pedidos.model.Pedido;
import com.proyecto.pedidos.repository.PedidoRepository;
import com.proyecto.pedidos.service.PedidoService;


import org.springframework.data.domain.Pageable;

import jakarta.transaction.Transactional;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional

public class PedidoServiceImpl implements PedidoService{

    private final PedidoRepository repository;

    private PedidoResponse entidadADTO(Pedido pedido){
        return PedidoResponse.builder()
        .id(pedido.getId())
        .libroId(pedido.getLibroId())
        .tituloLibro(pedido.getTituloLibro())
        .precioUnitario(pedido.getPrecioUnitario())
        .cliente(pedido.getCliente())
        .cantidad(pedido.getCantidad())
        .fechaPedido(pedido.getFechaPedido())
        .build();
    }


    private Pedido dtoAEntidad(PedidoRequest dto){
        Pedido pedido = new Pedido();
        pedido.setLibroId(dto.getLibroId());
        pedido.setTituloLibro(dto.getTituloLibro());
        pedido.setPrecioUnitario(dto.getPrecioUnitario());
        pedido.setCliente(dto.getCliente());
        pedido.setCantidad(dto.getCantidad());
        pedido.setFechaPedido(dto.getFechaPedido());
        return pedido;
    }

    @Override
    public PedidoResponse crearPedido(PedidoRequest request) {
        Pedido pedido = new Pedido();
        Pedido nuevoPedido = repository.save(pedido);
        return entidadADTO(nuevoPedido);
    }

    @Override
    public PedidoResponse buscarId(Long id) {
        Pedido pedido = repository.findById(id)
        .orElseThrow(() -> new RuntimeException("Error"));
        return entidadADTO(pedido);
    }

    @Override
    public Page<PedidoResponse> obtenerTodosLosPedidos(Pageable pageable) {
        Page<Pedido> page = repository.findAll(pageable);
        return page.map(this::entidadADTO);
    }

    @Override
    public void eliminarPedido(Long id) {
        if(!repository.existsById(id)){
            log.error("No existe");
        }
        
        repository.deleteById(id);
        log.info("Eliminado correctamente");

    }   
}
