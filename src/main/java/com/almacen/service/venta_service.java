package com.almacen.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.almacen.entity.articulo;
import com.almacen.entity.Cliente;
import com.almacen.entity.venta;
import com.almacen.entity.venta_articulo;
import com.almacen.repository.articulo_repository;
import com.almacen.repository.Cliente_repository;
import com.almacen.repository.venta_articulo_repository;
import com.almacen.repository.venta_repository;

@Service
public class venta_service {

    @Autowired
    private venta_repository ventaRepository;

    @Autowired
    private venta_articulo_repository ventaArtRepository;

    @Autowired
    private Cliente_repository clienteRepository;

    @Autowired
    private articulo_repository articuloRepository;

    public venta guardar(venta request) {
        Cliente cliente = clienteRepository.findById(request.getCliente().getId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + request.getCliente().getId()));
        request.setCliente(cliente);
        request.setFecha(LocalDateTime.now());

        for (venta_articulo detalle : request.getDetalles()) {
            articulo art = articuloRepository.findById(detalle.getArticulo().getId())
                    .orElseThrow(() -> new RuntimeException("Artículo no encontrado con ID: " + detalle.getArticulo().getId()));
            if (art.getCantidad() < detalle.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para el artículo con ID: " + art.getId());
            }
        }

        for (venta_articulo detalle : request.getDetalles()) {
            articulo art = articuloRepository.findById(detalle.getArticulo().getId()).get();
            detalle.setArticulo(art);
            detalle.setVenta(request);
            art.setCantidad(art.getCantidad() - detalle.getCantidad());
            articuloRepository.save(art);
        }

        return ventaRepository.save(request);
    }

    public List<venta> listar() {
        return ventaRepository.findAll();
    }

    public venta get(Integer id) {
        return ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada con ID: " + id));
    }

    public venta actualizar(Integer id, venta request) {
        venta ventaExistente = ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada con ID: " + id));

        cliente cliente = clienteRepository.findById(request.getCliente().getId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + request.getCliente().getId()));

        ventaExistente.setCliente(cliente);
        ventaExistente.setFecha(LocalDateTime.now());
        ventaExistente.setMonto(request.getMonto());
        ventaExistente.setEstado(request.getEstado());

        if (ventaExistente.getDetalles() != null) {
            ventaExistente.getDetalles().clear();
        } else {
            ventaExistente.setDetalles(new ArrayList<>());
        }

        for (venta_articulo detalle : request.getDetalles()) {
            articulo art = articuloRepository.findById(detalle.getArticulo().getId())
                    .orElseThrow(() -> new RuntimeException("Artículo no encontrado con ID: " + detalle.getArticulo().getId()));
            if (art.getCantidad() < detalle.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para el artículo con ID: " + art.getId());
            }
        }

        for (venta_articulo detalle : request.getDetalles()) {
            articulo art = articuloRepository.findById(detalle.getArticulo().getId())
                    .orElseThrow(() -> new RuntimeException("Artículo no encontrado con ID: " + detalle.getArticulo().getId()));
            detalle.setArticulo(art);
            detalle.setVenta(ventaExistente);
            ventaExistente.getDetalles().add(detalle);
            art.setCantidad(art.getCantidad() - detalle.getCantidad());
            articuloRepository.save(art);
        }

        return ventaRepository.save(ventaExistente);
    }

    public boolean eliminar(Integer id) {
        if (ventaRepository.existsById(id)) {
            ventaRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
