package com.example.biblioteca.mappers;

import com.example.biblioteca.dtos.AutorRequest;
import com.example.biblioteca.dtos.AutorResponse;
import com.example.biblioteca.entities.Autor;

public class AutorMapper {

    // Converte Request -> Entity
    public static Autor toEntity(AutorRequest request) {
        Autor autor = new Autor();
        autor.setNome(request.nome());
        autor.setNacionalidade(request.nacionalidade());
        autor.setEmail(request.email());
        return autor;
    }


    public static AutorResponse toResponse(Autor autor) {
        return new AutorResponse(
            autor.getId(),
            autor.getNome(),
            autor.getNacionalidade(),
            autor.getEmail()
        );
    }
}