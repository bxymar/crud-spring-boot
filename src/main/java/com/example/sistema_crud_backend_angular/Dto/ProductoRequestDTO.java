package com.example.sistema_crud_backend_angular.Dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductoRequestDTO {
    //El DTO request tiene que tener todos los campos que se va a registrar para el producto
    @NonNull
    @NotBlank(message = "El nombre del producto es obligatorio")
    @Size(min = 3, max = 50)
    private String nombreProducto;

    @NonNull
    @NotNull
    @PositiveOrZero
    @Digits(integer = 5, fraction = 3)
    private BigDecimal precioCompra;

    @NonNull
    @NotNull
    @PositiveOrZero
    @Digits(integer = 5, fraction = 3)
    private BigDecimal precioVenta;

    @NonNull // Sirve para validar que no hayga campos nulos al instanciar.
    @NotBlank(message = "El nombre del producto es obligatorio") // (String) No permite que se registre datos nulos en la base de datos, tambien valida que no se registre cadenas vacias: "" ni espacios " ".
    @Size(min = 2, max = 40) // (String) El tamaño del texto sera de minimo 3 y maximo 50
    private String proveedor;

    @NonNull
    @NotNull
    @Positive
    private Integer stock;

    @NonNull
    @NotNull
    private Integer idCategoria;
}