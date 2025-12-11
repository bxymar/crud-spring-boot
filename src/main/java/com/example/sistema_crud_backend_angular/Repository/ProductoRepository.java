package com.example.sistema_crud_backend_angular.Repository;

import com.example.sistema_crud_backend_angular.Dto.ProductoListarDTO;
import com.example.sistema_crud_backend_angular.Entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

//Bean
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {

    // 1. Mapear los datos obtenidos de la consulta al DTO
    // 2. Alias para la tabla de la base de datos producto = p
    @Query("""
            SELECT new com.example.sistema_crud_backend_angular.Dto.ProductoListarDTO(
                p.idProducto,
                p.nombreProducto,
                p.precioCompra,
                p.stock,
                p.categoria.nombreCategoria
            )
            FROM Producto p
            WHERE p.estadoProducto = true
            """)
    List<ProductoListarDTO> listarProductos();
}