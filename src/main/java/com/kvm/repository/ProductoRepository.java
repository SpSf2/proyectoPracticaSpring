package com.kvm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.kvm.entities.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findByNombre(String nombre);
    boolean existsByNombre(String nombre);
}
