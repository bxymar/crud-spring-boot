package com.example.sistema_crud_backend_angular.Servicio;

import com.example.sistema_crud_backend_angular.Dto.ProductoListarDTO;
import com.example.sistema_crud_backend_angular.Dto.ProductoRequestDTO;
import com.example.sistema_crud_backend_angular.Dto.ProductoResponseDTO;
import com.example.sistema_crud_backend_angular.Dto.ProductoUpdateDTO;

import java.util.List;

public interface ProductoService {

    // Servicio para crear un nuevo producto
    ProductoResponseDTO crearProducto(ProductoRequestDTO productoRequestDTO);

    // Servicio para listar a todos los productos (activos)
    List<ProductoListarDTO> listarProductosService();

    // Servicio para actualizar un producto
    ProductoResponseDTO actualizarProductoService(ProductoUpdateDTO productoUpdateDTO);

    // Servicio para desactivar un producto
    ProductoResponseDTO desactivarProductoService(Integer idProducto);

    // Servicio para buscar un producto por id
    ProductoResponseDTO buscarProductoId(Integer idProducto);
}