package com.biblioteca.livros.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;

import java.math.BigInteger;

@Entity
@Table(name = "livros")
public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false)
    private String genero;

    @Column(nullable = false)
    @Positive(message = "O ano de publicação deve ser positivo")
    private int anoPublicacao;

    @Column(nullable = false)
    private boolean disponivel;

    @Column(nullable = false)
    private BigInteger autorId;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public BigInteger getAutorId() {
        return autorId;
    }

    public void setAutorId(BigInteger autorId) {
        this.autorId = autorId;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }
}
