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

import com.example.biblioteca.dtos.AutorRequest;
import com.example.biblioteca.dtos.AutorResponse;
import com.example.biblioteca.services.AutorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/autor")
@CrossOrigin
public class AutorController {
    
    @Autowired
    private AutorService autorService;


    
    @GetMapping
    public ResponseEntity<List<AutorResponse>> getAllAutor() {
        List<AutorResponse> autor = autorService.getAllAutor();
        return ResponseEntity.ok(autor);
    }
    
    
    @PostMapping
    public ResponseEntity<AutorResponse> createAutor(@Valid @RequestBody AutorRequest request) {
        AutorResponse autor = autorService.createAutor(request);
        URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(autor.id())
            .toUri();
        return ResponseEntity.created(location).body(autor);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAutor(@PathVariable Long id) {
        autorService.deleteAutor(id);
        return ResponseEntity.noContent().build();
    }
}
