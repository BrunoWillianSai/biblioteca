package com.example.biblioteca.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.biblioteca.dtos.LivroRequest;
import com.example.biblioteca.dtos.LivroResponse;
import com.example.biblioteca.entities.Livro;
import com.example.biblioteca.mappers.LivroMapper;
import com.example.biblioteca.repositories.LivroRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class LivroService {

        @Autowired
    private LivroRepository livroRepository;


    
    public List<LivroResponse> getAllLivro() {
        return livroRepository.findAll()
            .stream()
            .map(LivroMapper::toResponse)
            .toList();
    }
    
    public LivroResponse createLivro(LivroRequest request) {
        Livro livro = LivroMapper.toEntity(request);
        livro = livroRepository.save(livro);
        return LivroMapper.toResponse(livro);
    }
    
    public void deleteLivro(Long id) {
        if (!livroRepository.existsById(id)) {
            throw new EntityNotFoundException("Livro não encontrada");
        }
        livroRepository.deleteById(id);
    }
}
