package com.example.biblioteca.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.example.biblioteca.dtos.LivroRequest;
import com.example.biblioteca.dtos.LivroResponse;
import com.example.biblioteca.services.LivroService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/livro")
@CrossOrigin
public class LivroController {
    
    @Autowired
    private LivroService livroService;


    
    @GetMapping
    public ResponseEntity<List<LivroResponse>> getAllLivro() {
        List<LivroResponse> livro = livroService.getAllLivro();
        return ResponseEntity.ok(livro);
    }
    
    
    @PostMapping
    public ResponseEntity<LivroResponse> createLivro(@Valid @RequestBody LivroRequest request) {
        LivroResponse livro = livroService.createLivro(request);
        URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(livro.id())
            .toUri();
        return ResponseEntity.created(location).body(livro);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLivro(@PathVariable Long id) {
        livroService.deleteLivro(id);
        return ResponseEntity.noContent().build();
    }
}
