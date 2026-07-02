package com.biblioteca.livros.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.biblioteca.livros.entity.Livro;

import java.util.List;

public interface LivrosRepository extends JpaRepository<Livro, Long> {
    List<Livro> findByDisponivel(Boolean disponivel);
}
