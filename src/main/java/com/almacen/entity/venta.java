package com.almacen.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "venta")
@Data
public class venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "La fecha de venta es obligatoria")
    @Temporal(TemporalType.DATE)
    @Column(name = "fecha_venta")
    private Date fechaVenta;

    @NotNull(message = "El monto es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El monto debe ser mayor a cero")
    @Digits(integer=12, fraction=2, message = "El monto debe tener hasta 12 dígitos enteros y 2 decimales")
    private BigDecimal monto;

    private Integer estado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente", nullable = false)
    private Cliente cliente;
}
