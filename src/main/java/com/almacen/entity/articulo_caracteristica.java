package com.almacen.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Table(name = "articulo_caracteristica")
@Data
public class articulo_caracteristica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "articulo", nullable = false)
    private articulo articulo;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "caracteristica", nullable = false)
    private caracteristica caracteristica;

    @NotBlank(message = "El valor es obligatorio")
    private String valor;
}
