package com.almacen.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.almacen.entity.Cliente;

public interface Cliente_repository extends JpaRepository<Cliente, Integer> {

}
