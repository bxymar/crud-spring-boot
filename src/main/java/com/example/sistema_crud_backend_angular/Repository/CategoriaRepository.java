package com.example.sistema_crud_backend_angular.Repository;

import com.example.sistema_crud_backend_angular.Entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {

}