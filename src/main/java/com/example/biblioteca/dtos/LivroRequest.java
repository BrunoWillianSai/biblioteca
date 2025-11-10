package com.example.biblioteca.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record LivroRequest(


    @NotBlank(message = "O título é obrigatório")
    @Size(min = 2, max = 100, message = "O título deve ter entre 2 e 100 caracteres")
    String titulo,

    @NotBlank(message = "O genero é obrigatório")
    @Size(min = 2, max = 100, message = "O genero deve ter entre 2 e 100 caracteres")
    String genero,

    @NotNull(message = "O ano é obrigatória")
    Integer ano,

    @NotBlank(message = "O nome da editora é obrigatório")
    @Size(min = 2, max = 100, message = "Deve ter entre 2 e 100 caracteres")
    String editora,

    @NotNull(message = "O ISBN é obrigatória")
    Integer isbn


    

){}