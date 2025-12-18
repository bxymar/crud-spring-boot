package com.example.sistema_crud_backend_angular.ServiceImpl;

import com.example.sistema_crud_backend_angular.Dto.ProductoListarDTO;
import com.example.sistema_crud_backend_angular.Dto.ProductoRequestDTO;
import com.example.sistema_crud_backend_angular.Dto.ProductoResponseDTO;
import com.example.sistema_crud_backend_angular.Dto.ProductoUpdateDTO;
import com.example.sistema_crud_backend_angular.Entity.Categoria;
import com.example.sistema_crud_backend_angular.Entity.Producto;
import com.example.sistema_crud_backend_angular.Repository.CategoriaRepository;
import com.example.sistema_crud_backend_angular.Repository.ProductoRepository;
import com.example.sistema_crud_backend_angular.Servicio.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoServicioImpl implements ProductoService {

    // Comunicarnos con el repositorio
    // Transformar de dto a entidad y viceversa.

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;


    @Override
    public ProductoResponseDTO crearProducto(ProductoRequestDTO productoRequestDTO) {

        Producto producto = convertirDtoAEntidad(productoRequestDTO);
        producto.setEstadoProducto(true);
        Producto productoGuardar = productoRepository.save(producto);

        return convertirEntidadADTO(productoGuardar);
    }

    @Override
    public List<ProductoListarDTO> listarProductosService() {
        return productoRepository.listarProductos();
    }

    @Override
    public ProductoResponseDTO actualizarProductoService(ProductoUpdateDTO productoUpdateDTO) {

        Producto producto = productoRepository.findById(productoUpdateDTO.getIdProducto())
                .orElseThrow(() -> new RuntimeException("No existe el producto"));

        producto.setNombreProducto(productoUpdateDTO.getNombreProducto());
        producto.setPrecioVenta(productoUpdateDTO.getPrecioVenta());
        producto.setProveedorProductor(productoUpdateDTO.getProveedorProducto());

        Producto productoGuardar = productoRepository.save(producto);

        return convertirEntidadADTO(productoGuardar);
    }

    @Override
    public ProductoResponseDTO desactivarProductoService(Integer idProducto) {

        Producto producto = productoRepository.findById(idProducto)
                .orElseThrow(() -> new RuntimeException("El producto no existe"));

        // Verificar si el producto tiene un estado activo ==> Por defecto devuelve un true
        if (producto.getEstadoProducto()){
            producto.setEstadoProducto(false);
        }

        Producto productoGuardar = productoRepository.save(producto);

        return convertirEntidadADTO(productoGuardar);
    }

    @Override
    public ProductoResponseDTO buscarProductoId(Integer idProducto) {
        Producto producto = productoRepository.findById(idProducto)
                .orElseThrow(() -> new RuntimeException("El producto no existe"));

        return convertirEntidadADTO(producto);
    }

    // Metodo para convertir de dto a entidad
    private Producto convertirDtoAEntidad(ProductoRequestDTO productoRequestDTO){
        Producto producto = new Producto();

        producto.setNombreProducto(productoRequestDTO.getNombreProducto());
        producto.setPrecioCompra(productoRequestDTO.getPrecioCompra());
        producto.setPrecioVenta(productoRequestDTO.getPrecioVenta());
        producto.setProveedorProductor(productoRequestDTO.getProveedor());
        producto.setStock(productoRequestDTO.getStock());

        Categoria categoria = categoriaRepository.findById(productoRequestDTO.getIdCategoria())
                .orElseThrow(() -> new RuntimeException("Categoria inexistente"));

        producto.setCategoria(categoria);

        return  producto;
    }

    // Metodo para convertir de entidad a dto
    private ProductoResponseDTO convertirEntidadADTO(Producto producto){
        ProductoResponseDTO productoResponseDTO = new ProductoResponseDTO();

        productoResponseDTO.setIdProducto(producto.getIdProducto());
        productoResponseDTO.setNombreProducto(producto.getNombreProducto());
        productoResponseDTO.setPrecioVenta(producto.getPrecioVenta());
        productoResponseDTO.setPrecioCompra(producto.getPrecioCompra());
        productoResponseDTO.setProveedor(producto.getProveedorProductor());
        productoResponseDTO.setStock(producto.getStock());
        productoResponseDTO.setCategoria(producto.getCategoria().getNombreCategoria());
        productoResponseDTO.setIdCategoria(producto.getCategoria().getIdCategoria());

        return productoResponseDTO;
    }
}