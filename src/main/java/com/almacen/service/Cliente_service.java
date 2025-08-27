package com.almacen.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.almacen.entity.Cliente;
import com.almacen.repository.Cliente_repository;

@Service
public class Cliente_service {

    @Autowired
    private Cliente_repository clienteRepo;

    public Cliente guardar(Cliente request) {
        return clienteRepo.save(request);
    }

    public List<Cliente> listar() {
        return clienteRepo.findAll();
    }

    public Cliente get(Integer id) {
        return clienteRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + id));
    }

    public Cliente actualizar(Integer id, Cliente request) {
    	Cliente existente = clienteRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + id));

        existente.setNombre(request.getNombre());
        existente.setDireccion(request.getDireccion());
        existente.setTelefono(request.getTelefono());
        existente.setCorreo(request.getCorreo());
        /*existente.setEstado(request.getEstado());*/

        return clienteRepo.save(existente);
    }

    public boolean eliminar(Integer id) {
        if (clienteRepo.existsById(id)) {
            clienteRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
