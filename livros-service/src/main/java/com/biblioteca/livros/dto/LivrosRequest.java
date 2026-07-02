package com.biblioteca.livros.dto;

import jakarta.validation.constraints.*;

import java.math.BigInteger;

public record LivrosRequest(
        @NotBlank(message = "titulo é obrigatório")
        @Size(max = 150)
        String titulo,

        @NotBlank(message = "genero é obrigatório")
        @Size(max = 150)
        String genero,

        @NotNull(message = "ano de publicação é obrigatório")
        @Min(value = 1450, message = "Ano de publicação inválido")
        int anoPublicacao,

        @NotNull(message = "disponibilidade é obrigatório")
        boolean disponivel,

        @NotNull(message = "Id do autor é obrigatório")
        @Positive(message = "AutorId deve ser um valor positivo")
        BigInteger autorId
) { }
