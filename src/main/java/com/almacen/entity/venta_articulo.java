package com.almacen.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

@Entity
@Table(name = "venta_articulo")
@Data
public class venta_articulo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "venta", nullable = false)
    private venta venta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "articulo", nullable = false)
    private articulo articulo;

    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 1, message = "La cantidad debe ser al menos 1")
    private Integer cantidad;

    @NotNull(message = "El precio de venta es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio de venta debe ser mayor a cero")
    @Digits(integer=10, fraction=2, message = "El precio debe tener hasta 10 dígitos enteros y 2 decimales")
    @Column(name = "precio_venta")
    private BigDecimal precioVenta;

    private Integer estado;
}
