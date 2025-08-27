package com.almacen.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.almacen.entity.articulo;
import com.almacen.entity.articulo_caracteristica;
import com.almacen.entity.caracteristica;
import com.almacen.repository.articulo_caracteristica_repository;
import com.almacen.repository.articulo_repository;
import com.almacen.repository.caracteristicas_repository;

@Service
public class articulo_caracteristica_service {

    @Autowired
    private articulo_caracteristica_repository articuloCaracteristicaRepo;

    @Autowired
    private articulo_repository articuloRepo;

    @Autowired
    private articulo_caracteristica_repository caracteristicaRepo;


    public articulo_caracteristica guardar(articulo_caracteristica request) {

        articulo art = articuloRepo.findById(request.getArticulo().getId())
                .orElseThrow(() -> new RuntimeException("Artículo no encontrado"));

        articulo_caracteristica car = caracteristicaRepo.findById(request.getCaracteristica().getId())
                .orElseThrow(() -> new RuntimeException("Característica no encontrada"));

        request.setArticulo(art);
        request.setCaracteristica(car);

        return articuloCaracteristicaRepo.save(request);
    }


    public List<articulo_caracteristica> listar() {
        return articuloCaracteristicaRepo.findAll();
    }


    public articulo_caracteristica get(Integer id) {
        return articuloCaracteristicaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Relación artículo-característica no encontrada con ID: " + id));
    }


    public articulo_caracteristica actualizar(Integer id, articulo_caracteristica request) {

        articulo_caracteristica registroExistente = articuloCaracteristicaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Relación no encontrada con ID: " + id));

        articulo art = articuloRepo.findById(request.getArticulo().getId())
                .orElseThrow(() -> new RuntimeException("Artículo no encontrado"));

        articulo_caracteristica car = caracteristicaRepo.findById(request.getCaracteristica().getId())
                .orElseThrow(() -> new RuntimeException("Característica no encontrada"));

        registroExistente.setArticulo(art);
        registroExistente.setCaracteristica(car);
        registroExistente.setValor(request.getValor());

        return articuloCaracteristicaRepo.save(registroExistente);
    }


    public boolean eliminar(Integer id) {
        if (articuloCaracteristicaRepo.existsById(id)) {
            articuloCaracteristicaRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
