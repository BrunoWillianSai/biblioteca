package com.example.biblioteca.mappers;

import com.example.biblioteca.dtos.LivroRequest;
import com.example.biblioteca.dtos.LivroResponse;
import com.example.biblioteca.entities.Livro;

public class LivroMapper {
    
    // converte CarroRequest (dados vindos do cliente) para Carro (entidade do banco)
    // usada normalmente nos métodos POST e PUT
    public static Livro toEntity(LivroRequest request) {
        Livro livro = new Livro();
        livro.setTitulo(request.titulo());
        livro.setGenero(request.genero());
        livro.setAno(request.ano());
        livro.setEditora(request.editora());
        livro.setIsbn(request.isbn());
        return livro;
    }

    // converte Carro (entidade do banco) para CarroResponse (dados enviados ao cliente)
    // usada normalmente nos métodos GET e no retorno do POST e PUT
    public static LivroResponse toResponse(Livro livro) {
        return new LivroResponse(
            livro.getId(),
            livro.getTitulo(),
            livro.getGenero(),
            livro.getAno(),
            livro.getEditora(),
            livro.getIsbn()
        );
    }
}
