package com.example.sistema_crud_backend_angular.Dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductoUpdateDTO {
    private Integer idProducto;
    private String nombreProducto;
    private BigDecimal precioVenta;
    private String proveedorProducto;
}