package com.api.livros.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.api.livros.dto.LivroRequest;
import com.api.livros.dto.LivroResponse;
import com.api.livros.service.LivroService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/livro") //localhost:8080/livro
public class LivroController {

    private final LivroService livroService;

    public LivroController(LivroService livroService) {
        this.livroService = livroService;
    }

    @GetMapping
    public List<LivroResponse> buscarTodos(){
        return livroService.buscarTodos();
    }

    @GetMapping("{id}") //localhost:8080/livro/{id}
    public LivroResponse buscarPorId(@PathVariable Long id){
        return livroService.buscarPorId(id);
    }

    @DeleteMapping("{id}") //localhost:8080/livro/{id}
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarLivro(@PathVariable Long id) {
        livroService.deletarLivro(id);
    }

    @PostMapping
    public ResponseEntity<LivroResponse> adicionarLivro(@Valid @RequestBody LivroRequest request) {
        LivroResponse livro = livroService.adicionarLivro(request);
        return ResponseEntity.created(URI.create("/livro/" + livro.id())).body(livro);
    }

    @PutMapping("{id}")
    public LivroResponse atualizarLivro(@PathVariable Long id, @Valid @RequestBody LivroRequest request) {
        return livroService.atualizarLivro(id, request);
    }

}
