package com.example.sistema_crud_backend_angular.Controller;

import com.example.sistema_crud_backend_angular.Dto.ProductoListarDTO;
import com.example.sistema_crud_backend_angular.Dto.ProductoRequestDTO;
import com.example.sistema_crud_backend_angular.Dto.ProductoResponseDTO;
import com.example.sistema_crud_backend_angular.Dto.ProductoUpdateDTO;
import com.example.sistema_crud_backend_angular.Servicio.ProductoService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@AllArgsConstructor
@RequestMapping("/api/producto")
public class ProductoController {

    @Autowired
    private final ProductoService productoService;

    // Api para crear un producto
    @PostMapping("/crearProducto")
    public ResponseEntity<ProductoResponseDTO> crearProductoController(
            @Valid @RequestBody ProductoRequestDTO productoRequestDTO
    ){
        ProductoResponseDTO productoResponseDTO = productoService.crearProducto(productoRequestDTO);

        return ResponseEntity.ok(productoResponseDTO);
    }

    // Api para listar productos
    @GetMapping("/listarProductos")
    public ResponseEntity<List<ProductoListarDTO>> listarProductosController(){
        return ResponseEntity.ok(productoService.listarProductosService());
    }

    // Api para actualizar el producto
    @PutMapping("/actualizarProducto/{id}")
    public ResponseEntity<ProductoResponseDTO> actualizarProductoController(
            @PathVariable Integer id,
            @Valid @RequestBody ProductoUpdateDTO productoUpdateDTO
            ){
        productoUpdateDTO.setIdProducto(id);
        ProductoResponseDTO productoResponseDTO = productoService.actualizarProductoService(productoUpdateDTO);
        return ResponseEntity.ok(productoResponseDTO);
    }

    // Api para desactivar un producto
    @PutMapping("/desactivarProducto/{idProducto}")
    public ResponseEntity<ProductoResponseDTO> desactivarProductoController(
            @PathVariable Integer idProducto
    ){
        return ResponseEntity.ok(productoService.desactivarProductoService(idProducto));
    }

    // Api para buscar un producto por id
    @GetMapping("/buscarProducto/{idProducto}")
    public ResponseEntity<ProductoResponseDTO> buscarProductoController(@PathVariable Integer idProducto){
        return ResponseEntity.ok(productoService.buscarProductoId(idProducto));
    }
}