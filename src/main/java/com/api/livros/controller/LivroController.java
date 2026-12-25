package com.api.livros.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.livros.entity.Livro;
import com.api.livros.service.LivroService;

@RestController
@RequestMapping("/livro") //localhost:8080/livro
public class LivroController {

    private final LivroService livroService;

    public LivroController(LivroService livroService) {
        this.livroService = livroService;
    }

    @GetMapping
    public List<Livro> buscarTodos(){
        return livroService.buscarTodos();
    }

     @GetMapping("{id}") //localhost:8080/livro/{id}
    public Livro buscarPorId(@PathVariable Long id){
        return livroService.buscarPorId(id).orElse(null);
    }

    @DeleteMapping("{id}") //localhost:8080/livro/{id}
    public void deletarLivro(@PathVariable Long id) {
        livroService.deletarLivro(id);
    }

    @PostMapping
    public Livro adicionarLivro(@RequestBody Livro livro) {
        return livroService.adicionarLivro(livro);
    }

    @PutMapping("{id}")
    public Livro atualizarLivro(@PathVariable Long id, @RequestBody Livro livroAtualizado) {
        return livroService.atualizarLivro(id, livroAtualizado);
    }

}
