package com.example.biblioteca.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;




public record AutorRequest(


    @NotBlank(message = "O nome é obrigatório")
    @Size(min = 2, max = 100, message = "O nome deve ter entre 2 e 100 caracteres")
    String nome,

    @NotBlank(message = "A nacionalidade é obrigatória")
    @Size(min = 2, max = 100, message = "A nacionalidade deve ter entre 2 e 100 caracteres")
    String nacionalidade,

    @NotBlank(message = "O email é obrigatório")
    @Size(min = 2, max = 100, message = "O email deve ter entre 2 e 100 caracteres")
    String email

    

    

){}