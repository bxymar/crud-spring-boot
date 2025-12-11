package com.example.sistema_crud_backend_angular.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
public class ProductoListarDTO {

    private Integer idProducto;
    private String nombreProducto;
    private BigDecimal precioCompra;
    private Integer stock;
    private String nombreCategoria;
}