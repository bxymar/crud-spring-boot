package com.example.sistema_crud_backend_angular.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Entity // Para especificar que dicha clase pase como entidad o tabla en la bd
@Getter // Genera automaticamente getters de la clase
@Setter // Genera automaticamente setters de la clase
@RequiredArgsConstructor //Genera automaticamente un constructor con los atributos de la clase pero con la anotacion @NonNull
@NoArgsConstructor //Genera un constructor vacio
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idProducto; //Camel Casse

    @NonNull // Sirve para validar que no hayga campos nulos al instanciar.
    @NotBlank(message = "El nombre del producto es obligatorio") // (String) No permite que se registre datos nulos en la base de datos, tambien valida que no se registre cadenas vacias: "" ni espacios " ".
    @Size(min = 3, max = 50) // (String) El tamaño del texto sera de minimo 3 y maximo 50
    @Column(nullable = false) // Por defecto la columna de la base de datos (nombreProducto) no sera nulo
    private String nombreProducto;

    @NonNull
    @NotNull
    @PositiveOrZero
    @Digits(integer = 5, fraction = 3)
    @Column(nullable = false)
    private BigDecimal precioCompra;

    @NonNull
    @NotNull
    @PositiveOrZero
    @Digits(integer = 5, fraction = 3)
    @Column(nullable = false)
    private BigDecimal precioVenta;

    @NonNull // Sirve para validar que no hayga campos nulos al instanciar.
    @NotBlank(message = "El nombre del producto es obligatorio") // (String) No permite que se registre datos nulos en la base de datos, tambien valida que no se registre cadenas vacias: "" ni espacios " ".
    @Size(min = 2, max = 40) // (String) El tamaño del texto sera de minimo 3 y maximo 50
    @Column(nullable = false)
    private String proveedorProductor;

    @NonNull
    @NotNull
    @Positive
    @Column(nullable = false)
    private Integer stock;

    @NonNull
    @NotNull
    @Column(nullable = false)
    private Boolean estadoProducto = true;

    // Muchos productos pertenecen a una categoria
    @ManyToOne
    @JoinColumn(name = "id_categoria", nullable = false)
    private Categoria categoria;
}