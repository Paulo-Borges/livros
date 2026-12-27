package com.api.livros.dto;

import java.math.BigDecimal;

import com.api.livros.entity.Livro;

public record LivroResponse(Long id, String nome, String autor, Integer ano, BigDecimal preco) {

    public static LivroResponse fromEntity(Livro livro) {
        return new LivroResponse(
                livro.getId(),
                livro.getNome(),
                livro.getAutor(),
                livro.getAno(),
                livro.getPreco());
    }
}
