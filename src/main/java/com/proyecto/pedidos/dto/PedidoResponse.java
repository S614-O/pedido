package com.proyecto.pedidos.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class PedidoResponse {
    private Long id;

    private Long libroId;

    private String tituloLibro;

    private BigDecimal precioUnitario;

    private String cliente;

    private int cantidad;

    private LocalDateTime fechaPedido;
}
