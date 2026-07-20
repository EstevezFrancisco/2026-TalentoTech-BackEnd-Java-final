package com.techlab.verduleria.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.techlab.verduleria.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    List<Producto> findByNombreContainingIgnoreCase(String nombre);
    List<Producto> findByCategoriaNombreContainingIgnoreCase(String nombre);
    List<Producto> findByPrecioLessThanEqual(Double precio);
    List<Producto> findByStockEquals(Integer stock);
    List<Producto> findByStockLessThanEqual(Integer stock);
}
