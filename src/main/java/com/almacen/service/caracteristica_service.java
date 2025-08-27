package com.almacen.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.almacen.entity.caracteristica;
import com.almacen.repository.caracteristicas_repository;

@Service
public class caracteristica_service {

    @Autowired
    private caracteristicas_repository caracteristicaRepo;

    public caracteristica guardar(caracteristica request) {
        return caracteristicaRepo.save(request);
    }

    public List<caracteristica> listar() {
        return caracteristicaRepo.findAll();
    }

    public caracteristica get(Integer id) {
        return caracteristicaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Característica no encontrada con ID: " + id));
    }

    public caracteristica actualizar(Integer id, caracteristica request) {
        caracteristica existente = caracteristicaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Característica no encontrada con ID: " + id));

        existente.setDescripcion(request.getDescripcion());

        return caracteristicaRepo.save(existente);
    }


    public boolean eliminar(Integer id) {
        if (caracteristicaRepo.existsById(id)) {
            caracteristicaRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
