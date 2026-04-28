package com.proyecto.pedidos.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.pedidos.dto.PedidoRequest;
import com.proyecto.pedidos.dto.PedidoResponse;
import com.proyecto.pedidos.service.PedidoService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("api/pedidos")
@RequiredArgsConstructor
@Slf4j
public class PedidosController {
    private final PedidoService service;

    @PostMapping("/crear")
    public ResponseEntity<PedidoResponse> crearUsuario (@RequestBody PedidoRequest request){
        PedidoResponse creado = service.crearPedido(request);
        return new ResponseEntity<>(creado, HttpStatus.CREATED);
    }

    @GetMapping("/obtener")
    public ResponseEntity<Page<PedidoResponse>> obtenerTodo(Pageable pageable){
        Page<PedidoResponse> p = service.obtenerTodosLosPedidos(pageable);
        return ResponseEntity.ok(p);
    }


    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponse> obtenerPorId(@PathVariable Long id){
        log.info("GET /api/pedidos/{}");
        PedidoResponse u = service.buscarId(id);
        return ResponseEntity.ok(u);
    }

    


}
