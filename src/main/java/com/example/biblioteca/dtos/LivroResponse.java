package com.example.biblioteca.dtos;

public record LivroResponse(
    Long id,
    String titulo,
    String genero,
    Integer ano,
    String editora,
    Integer isbn


) {}
