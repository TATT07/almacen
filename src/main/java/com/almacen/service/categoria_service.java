package com.almacen.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.almacen.entity.categoria;
import com.almacen.repository.categoria_repository;

@Service
public class categoria_service {

    @Autowired
    private categoria_repository categoriaRepo;

    public categoria guardar(categoria request) {
        return categoriaRepo.save(request);
    }

    public List<categoria> listar() {
        return categoriaRepo.findAll();
    }

    public categoria get(Integer id) {
        return categoriaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con ID: " + id));
    }

    public categoria actualizar(Integer id, categoria request) {
        categoria existente = categoriaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con ID: " + id));

        existente.setDescripcion(request.getDescripcion());

        return categoriaRepo.save(existente);
    }

    public boolean eliminar(Integer id) {
        if (categoriaRepo.existsById(id)) {
            categoriaRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
