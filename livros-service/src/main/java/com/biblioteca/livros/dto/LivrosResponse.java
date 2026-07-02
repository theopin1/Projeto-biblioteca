package com.biblioteca.livros.dto;

import java.math.BigInteger;

public record LivrosResponse(
        Long id,
        String titulo,
        String genero,
        boolean disponivel,
        int anoPublicacao,
        BigInteger autorId
) {
}
