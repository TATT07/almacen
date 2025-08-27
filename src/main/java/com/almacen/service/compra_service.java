package com.almacen.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.almacen.entity.compra;
import com.almacen.entity.Provedor;
import com.almacen.repository.compra_repository;
import com.almacen.repository.provedor_repository;

@Service
public class compra_service {

    @Autowired
    private compra_repository compraRepo;

    @Autowired
    private provedor_repository provedorRepo;

    public compra guardar(compra request) {

    	Provedor prov = provedorRepo.findById(request.getProvedor().getId())
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));

        request.setProvedor(prov);

        return compraRepo.save(request);
    }

    public List<compra> listar() {
        return compraRepo.findAll();
    }

    public compra get(Integer id) {
        return compraRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Compra no encontrada con ID: " + id));
    }

    public compra actualizar(Integer id, compra request) {
        compra existente = compraRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Compra no encontrada con ID: " + id));

        Provedor prov = provedorRepo.findById(request.getProvedor().getId())
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));

        existente.setFechaCompra(request.getFechaCompra());
        existente.setMonto(request.getMonto());
        existente.setEstado(request.getEstado());
        existente.setProvedor(prov);

        return compraRepo.save(existente);
    }

    public boolean eliminar(Integer id) {
        if (compraRepo.existsById(id)) {
            compraRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
