package com.almacen.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.almacen.entity.venta_articulo;
import com.almacen.entity.venta;
import com.almacen.entity.articulo;
import com.almacen.repository.venta_articulo_repository;
import com.almacen.repository.venta_repository;
import com.almacen.repository.articulo_repository;

@Service
public class venta_articulo_service {

    @Autowired
    private venta_articulo_repository ventaArticuloRepo;

    @Autowired
    private venta_repository ventaRepo;

    @Autowired
    private articulo_repository articuloRepo;

    public venta_articulo guardar(venta_articulo request) {

        venta ven = ventaRepo.findById(request.getVenta().getId())
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));

        articulo art = articuloRepo.findById(request.getArticulo().getId())
                .orElseThrow(() -> new RuntimeException("Artículo no encontrado"));

        request.setVenta(ven);
        request.setArticulo(art);

        return ventaArticuloRepo.save(request);
    }

    public List<venta_articulo> listar() {
        return ventaArticuloRepo.findAll();
    }

    public venta_articulo get(Integer id) {
        return ventaArticuloRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Registro no encontrado con ID: " + id));
    }

    public venta_articulo actualizar(Integer id, venta_articulo request) {
        venta_articulo existente = ventaArticuloRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Registro no encontrado con ID: " + id));

        venta ven = ventaRepo.findById(request.getVenta().getId())
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));

        articulo art = articuloRepo.findById(request.getArticulo().getId())
                .orElseThrow(() -> new RuntimeException("Artículo no encontrado"));

        existente.setVenta(ven);
        existente.setArticulo(art);
        existente.setCantidad(request.getCantidad());
        existente.setPrecioVenta(request.getPrecioVenta());
        existente.setEstado(request.getEstado());

        return ventaArticuloRepo.save(existente);
    }

    public boolean eliminar(Integer id) {
        if (ventaArticuloRepo.existsById(id)) {
            ventaArticuloRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
