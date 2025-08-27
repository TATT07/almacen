package com.almacen.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.almacen.entity.compra_articulo;
import com.almacen.entity.compra;
import com.almacen.entity.articulo;
import com.almacen.repository.compra_articulo_repository;
import com.almacen.repository.compra_repository;
import com.almacen.repository.articulo_repository;

@Service
public class compra_articulo_service {

    @Autowired
    private compra_articulo_repository compraArticuloRepo;

    @Autowired
    private compra_repository compraRepo;

    @Autowired
    private articulo_repository articuloRepo;

    public compra_articulo guardar(compra_articulo request) {

        compra comp = compraRepo.findById(request.getCompra().getId())
                .orElseThrow(() -> new RuntimeException("Compra no encontrada"));

        articulo art = articuloRepo.findById(request.getArticulo().getId())
                .orElseThrow(() -> new RuntimeException("Artículo no encontrado"));

        request.setCompra(comp);
        request.setArticulo(art);

        return compraArticuloRepo.save(request);
    }

    public List<compra_articulo> listar() {
        return compraArticuloRepo.findAll();
    }

    public compra_articulo get(Integer id) {
        return compraArticuloRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Registro no encontrado con ID: " + id));
    }

    public compra_articulo actualizar(Integer id, compra_articulo request) {
        compra_articulo existente = compraArticuloRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Registro no encontrado con ID: " + id));

        compra comp = compraRepo.findById(request.getCompra().getId())
                .orElseThrow(() -> new RuntimeException("Compra no encontrada"));

        articulo art = articuloRepo.findById(request.getArticulo().getId())
                .orElseThrow(() -> new RuntimeException("Artículo no encontrado"));

        existente.setCompra(comp);
        existente.setArticulo(art);
        existente.setCantidad(request.getCantidad());
        existente.setPrecioCompra(request.getPrecioCompra());
        existente.setEstado(request.getEstado());

        return compraArticuloRepo.save(existente);
    }


    public boolean eliminar(Integer id) {
        if (compraArticuloRepo.existsById(id)) {
            compraArticuloRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
