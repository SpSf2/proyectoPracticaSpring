package com.kvm.service;

import java.util.List;
import com.kvm.entities.Producto;

public interface ProductoService {

    List<Producto> listar();

    Producto guardar(Producto producto);

    List<Producto> buscarPorNombre(String nombre);

    boolean existePorNombre(String nombre);
}