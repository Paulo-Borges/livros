package com.api.livros.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.api.livros.dto.LivroRequest;
import com.api.livros.dto.LivroResponse;
import com.api.livros.entity.Livro;
import com.api.livros.exception.LivroNaoEncontradoException;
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

    public LivroResponse buscarPorId(Long id) {
        return LivroResponse.fromEntity(buscarEntidade(id));
    }

    public void deletarLivro(Long id) {
        livroRepository.delete(buscarEntidade(id));
    }

    public LivroResponse atualizarLivro(Long id, LivroRequest request) {
        Livro livro = buscarEntidade(id);
        copiarDados(request, livro);

        Livro livroSalvo = livroRepository.save(livro);
        return LivroResponse.fromEntity(livroSalvo);
    }

    private Livro buscarEntidade(Long id) {
        return livroRepository.findById(id)
                .orElseThrow(() -> new LivroNaoEncontradoException(id));
    }

    private void copiarDados(LivroRequest request, Livro livro) {
        livro.setNome(request.nome());
        livro.setAutor(request.autor());
        livro.setAno(request.ano());
        livro.setPreco(request.preco());
    }

}
