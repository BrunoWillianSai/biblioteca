package com.example.biblioteca.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.biblioteca.dtos.AutorRequest;
import com.example.biblioteca.dtos.AutorResponse;
import com.example.biblioteca.entities.Autor;
import com.example.biblioteca.mappers.AutorMapper;
import com.example.biblioteca.repositories.AutorRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class AutorService {

        @Autowired
    private AutorRepository autorRepository;


    
    public List<AutorResponse> getAllAutor() {
        return autorRepository.findAll()
            .stream()
            .map(AutorMapper::toResponse)
            .toList();
    }
    
    public AutorResponse createAutor(AutorRequest request) {
        Autor autor = AutorMapper.toEntity(request);
        autor = autorRepository.save(autor);
        return AutorMapper.toResponse(autor);
    }
    
    public void deleteAutor(Long id) {
        if (!autorRepository.existsById(id)) {
            throw new EntityNotFoundException("Autor não encontrada");
        }
        autorRepository.deleteById(id);
    }
}
