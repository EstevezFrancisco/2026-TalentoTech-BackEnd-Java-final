package com.techlab.verduleria.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.techlab.verduleria.exception.CategoriaNoEncontradaException;
import com.techlab.verduleria.model.Categoria;
import com.techlab.verduleria.repository.CategoriaRepository;

@Service
public class CategoriaService {
    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }

    public Categoria crear(Categoria categoria) {
        return repository.save(categoria);
    }

    public List<Categoria> obtenerTodo() {
        return repository.findAll();
    }

    public Categoria obtenerPorId(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new CategoriaNoEncontradaException("No se encontró una categoría con id " + id));
    }

    public Categoria actualizar(int id, Categoria datos) {
        Categoria categoria = obtenerPorId(id);

        categoria.setNombre(datos.getNombre());
        categoria.setDescripcion(datos.getDescripcion());

        return repository.save(categoria);
    }

    public void eliminar(int id) {
        repository.delete(obtenerPorId(id));
    }
}
