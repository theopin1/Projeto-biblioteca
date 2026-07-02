package com.biblioteca.livros.controller;

import com.biblioteca.livros.dto.LivrosRequest;
import com.biblioteca.livros.dto.LivrosResponse;
import com.biblioteca.livros.service.LivroService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/livros")
public class LivroController {

    private final LivroService livroService;

    public LivroController(LivroService livroService)
    {
        this.livroService = livroService;
    }

    @GetMapping
    public List<LivrosResponse> listar(
            @RequestParam(required = false) Boolean disponivel)
    {
        return livroService.listar(disponivel);
    }

    @GetMapping("/{id}")
    public LivrosResponse buscarPorId(@PathVariable Long id){
        return livroService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LivrosResponse criar(@Valid @RequestBody LivrosRequest request){
        return livroService.criar(request);
    }

    @PutMapping("/{id}")
    public LivrosResponse atualizar(@PathVariable Long id, @Valid @RequestBody LivrosRequest request){
        return livroService.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id){
        livroService.excluir(id);
    }

}
