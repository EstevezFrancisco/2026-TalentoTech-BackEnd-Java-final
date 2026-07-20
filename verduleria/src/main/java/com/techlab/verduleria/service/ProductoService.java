package com.techlab.verduleria.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.techlab.verduleria.exception.ProductoNoEncontradoException;
import com.techlab.verduleria.model.Producto;
import com.techlab.verduleria.repository.ProductoRepository;

@Service
public class ProductoService {
    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public Producto crear(Producto producto) {
        return repository.save(producto);
    }

    public List<Producto> obtenerTodo() {
        return repository.findAll();
    }

    public Producto obtenerPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductoNoEncontradoException("No se encontró un producto con id " + id));
    }

    public List<Producto> obtenerPorNombre(String nombre) {
        return repository.findByNombreContainingIgnoreCase(nombre);
    }

    public List<Producto> obtenerPorCategoria(String categoria) {
        return repository.findByCategoriaNombreContainingIgnoreCase(categoria);
    }

    public List<Producto> obtenerPorStock(Integer stock) {
        return repository.findByStockEquals(stock);
    }

    public List<Producto> obtenerPorStockMaximo(Integer stock) {
        return repository.findByStockLessThanEqual(stock);
    }

    public List<Producto> obtenerPorPrecioMaximo(Double precio) {
        return repository.findByPrecioLessThanEqual(precio);
    }

    public Producto actualizar(Integer id, Producto datos) {
        Producto producto = obtenerPorId(id);

        producto.setNombre(datos.getNombre());
        producto.setPrecio(datos.getPrecio());
        producto.setStock(datos.getStock());
        producto.setCategoria(datos.getCategoria());

        return repository.save(producto);
    }

    public void eliminar(Integer id) {
        repository.delete(obtenerPorId(id));
    }

}
