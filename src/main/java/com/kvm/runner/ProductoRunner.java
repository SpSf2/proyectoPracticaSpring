package com.kvm.runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.kvm.entities.Producto;
import com.kvm.service.ProductoService;

@Component
public class ProductoRunner implements CommandLineRunner {

    private final ProductoService productoService;

    public ProductoRunner(ProductoService productoService) {
        this.productoService = productoService;
    }

    @Override
    public void run(String... args) throws Exception {
        Producto producto = new Producto();
        producto.setNombre("Teclado");
        producto.setPrecio(25.50);

        Producto producto1 = new Producto();
        producto1.setNombre("CPU");
        producto1.setPrecio(590.50);

        Producto guardado = productoService.guardar(producto);
        Producto guardado1 = productoService.guardar(producto1);

        System.out.println("Producto guardado: " + guardado);
        System.out.println("Producto guardado: " + guardado1);

        System.out.println("Lista de productos:");
        productoService.listar().forEach(System.out::println);

        

        System.out.println("Buscar por nombre CPU:");
        productoService.buscarPorNombre("CPU").forEach(System.out::println);

        System.out.println("¿Existe CPU?");
        System.out.println(productoService.existePorNombre("CPU"));
    }
}