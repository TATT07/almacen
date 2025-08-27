package com.almacen.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.almacen.entity.Provedor;
import com.almacen.repository.provedor_repository;

@Service
public class provedor_service {

    @Autowired
    private provedor_repository provedorRepo;

    public Provedor guardar(Provedor request) {
        return provedorRepo.save(request);
    }

    public List<Provedor> listar() {
        return provedorRepo.findAll();
    }

    public Provedor get(Integer id) {
        return provedorRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado con ID: " + id));
    }

    public Provedor actualizar(Integer id, Provedor request) {
    	Provedor existente = provedorRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado con ID: " + id));

        existente.setNombre(request.getNombre());
        existente.setDireccion(request.getDireccion());
        existente.setTelefono(request.getTelefono());
        existente.setCorreo(request.getCorreo());
        /*existente.setEstado(request.getEstado());*/

        return provedorRepo.save(existente);
    }

    public boolean eliminar(Integer id) {
        if (provedorRepo.existsById(id)) {
            provedorRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
