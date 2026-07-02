package com.biblioteca.livros.service;

import com.biblioteca.livros.dto.LivrosRequest;
import com.biblioteca.livros.dto.LivrosResponse;
import com.biblioteca.livros.entity.Livro;
import com.biblioteca.livros.exception.ResourceNotFoundException;
import com.biblioteca.livros.repository.LivrosRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LivroService {

    private final LivrosRepository livrosRepository;

    public LivroService(LivrosRepository livrosRepository) {
        this.livrosRepository = livrosRepository;
    }

    public List<LivrosResponse> listar(Boolean disponivel){
        List<Livro> livros = (disponivel != null)
                ? livrosRepository.findByDisponivel(disponivel)
                : livrosRepository.findAll();

        return livros.stream()
                .map(this::toResponse)
                .toList();
    }

    public LivrosResponse buscarPorId(Long id){
        return toResponse(obterEntidade(id));
    }

    @Transactional
    public LivrosResponse criar(LivrosRequest request){
        Livro livro = new Livro();
        preencher(livro, request);
        return toResponse(livrosRepository.save(livro));
    }

    @Transactional
    public LivrosResponse atualizar(Long id, LivrosRequest request){
        Livro livro = obterEntidade(id);
        preencher(livro, request);
        return toResponse(livrosRepository.save(livro));
    }

    @Transactional
    public void excluir(Long id) {
        Livro livro = obterEntidade(id);
        livrosRepository.delete(livro);
    }

    private Livro obterEntidade(Long id) {
        return livrosRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Livro não encontrado: " + id));
    }

    private void preencher(Livro livro, LivrosRequest request) {
        livro.setTitulo(request.titulo());
        livro.setAutorId(request.autorId());
        livro.setAnoPublicacao(request.anoPublicacao());
        livro.setGenero(request.genero());
        livro.setDisponivel(request.disponivel());
    }

    private LivrosResponse toResponse(Livro livro) {
        return new LivrosResponse(
                livro.getId(),
                livro.getTitulo(),
                livro.getGenero(),
                livro.isDisponivel(),
                livro.getAnoPublicacao(),
                livro.getAutorId()
        );
    }
}