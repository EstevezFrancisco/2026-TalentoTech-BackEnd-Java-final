package com.techlab.verduleria.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.techlab.verduleria.model.Producto;
import com.techlab.verduleria.service.ProductoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/productos")
public class ProductoController {
    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Producto>> obtenerTodos() {
        return ResponseEntity.ok(service.obtenerTodo());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerProducto(@PathVariable Integer id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<Producto> crear(@Valid @RequestBody Producto nuevoProducto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(nuevoProducto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(
            @PathVariable Integer id, @Valid @RequestBody Producto datos) {
        return ResponseEntity.ok(service.actualizar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<List<Producto>> buscarPorNombre(@PathVariable String nombre) {
        return ResponseEntity.ok(service.obtenerPorNombre(nombre));
    }

    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<Producto>> buscarPorCategoria(@PathVariable String categoria) {
        return ResponseEntity.ok(service.obtenerPorCategoria(categoria));
    }

    @GetMapping("/stock/{stock}")
    public ResponseEntity<List<Producto>> buscarPorStock(@PathVariable Integer stock) {
        return ResponseEntity.ok(service.obtenerPorStock(stock));
    }

    @GetMapping("/stock-maximo/{stock}")
    public ResponseEntity<List<Producto>> buscarPorStockMaximo(@PathVariable Integer stock) {
        return ResponseEntity.ok(service.obtenerPorStockMaximo(stock));
    }

    @GetMapping("/precio-maximo/{precio}")
    public ResponseEntity<List<Producto>> buscarPorPrecioMaximo(@PathVariable Double precio) {
        return ResponseEntity.ok(service.obtenerPorPrecioMaximo(precio));
    }
}
