package com.example.sistema_crud_backend_angular.Dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductoResponseDTO {
    private String nombreProducto;
    private BigDecimal precioVenta;
    private BigDecimal precioCompra;
    private String proveedor;
    private Integer stock;
}