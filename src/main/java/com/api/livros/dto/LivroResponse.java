package com.api.livros.dto;

import com.api.livros.entity.Livro;

public record LivroResponse(Long id, String nome, String autor, int ano, double preco) {

    public static LivroResponse fromEntity(Livro livro) {
        return new LivroResponse(
                livro.getId(),
                livro.getNome(),
                livro.getAutor(),
                livro.getAno(),
                livro.getPreco());
    }
}
