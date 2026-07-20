package com.techlab.verduleria.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.techlab.verduleria.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
    
}
