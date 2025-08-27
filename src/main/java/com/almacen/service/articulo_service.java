package com.almacen.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.almacen.entity.articulo;
import com.almacen.entity.categoria;
import com.almacen.entity.Provedor; 
import com.almacen.repository.articulo_repository;
import com.almacen.repository.categoria_repository;
import com.almacen.repository.provedor_repository;

@Service
public class articulo_service {

    @Autowired
    private articulo_repository articuloRepo;

    @Autowired
    private categoria_repository categoriaRepo;

    @Autowired
    private provedor_repository provedorRepo;

    public articulo guardar(articulo request) {

        categoria cat = categoriaRepo.findById(request.getCategoria().getId())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

        Provedor prov = provedorRepo.findById(request.getProvedor().getId())
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));

        request.setCategoria(cat);
        request.setProvedor(prov);

        return articuloRepo.save(request);
    }


    public List<articulo> listar() {
        return articuloRepo.findAll();
    }


    public articulo get(Integer id) {
        return articuloRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Artículo no encontrado con ID: " + id));
    }


    public articulo actualizar(Integer id, articulo request) {

        articulo existente = articuloRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Artículo no encontrado con ID: " + id));

        categoria cat = categoriaRepo.findById(request.getCategoria().getId())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

        Provedor prov = provedorRepo.findById(request.getProvedor().getId())
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));

        existente.setNombre(request.getNombre());
        existente.setPrecio(request.getPrecio());
        existente.setStock(request.getStock());
        existente.setEstado(request.getEstado());
        existente.setCategoria(cat);
        existente.setProvedor(prov);

        return articuloRepo.save(existente);
    }


    public boolean eliminar(Integer id) {
        if (articuloRepo.existsById(id)) {
            articuloRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
