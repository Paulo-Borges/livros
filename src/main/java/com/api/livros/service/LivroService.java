package com.api.livros.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.api.livros.dto.LivroRequest;
import com.api.livros.dto.LivroResponse;
import com.api.livros.entity.Livro;
import com.api.livros.repository.LivroRepository;

@Service
public class LivroService {

    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public LivroResponse adicionarLivro(LivroRequest request) {
        Livro livro = new Livro();
        copiarDados(request, livro);

        Livro livroSalvo = livroRepository.save(livro);
        return LivroResponse.fromEntity(livroSalvo);
    }

    public List<LivroResponse> buscarTodos() {
        return livroRepository.findAll()
                .stream()
                .map(LivroResponse::fromEntity)
                .toList();
    }

    public Optional<LivroResponse> buscarPorId(Long id) {
        return livroRepository.findById(id)
                .map(LivroResponse::fromEntity);
    }

    public void deletarLivro(Long id) {
        livroRepository.deleteById(id);
    }

    public LivroResponse atualizarLivro(Long id, LivroRequest request) {
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livro não encontrado com id: " + id));
        copiarDados(request, livro);

        Livro livroSalvo = livroRepository.save(livro);
        return LivroResponse.fromEntity(livroSalvo);
    }

    private void copiarDados(LivroRequest request, Livro livro) {
        livro.setNome(request.nome());
        livro.setAutor(request.autor());
        livro.setAno(request.ano());
        livro.setPreco(request.preco());
    }

}
