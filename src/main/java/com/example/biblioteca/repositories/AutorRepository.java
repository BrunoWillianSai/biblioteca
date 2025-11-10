package com.example.biblioteca.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.biblioteca.entities.Autor;



@Repository
public interface AutorRepository extends JpaRepository<Autor, Long> {
}
