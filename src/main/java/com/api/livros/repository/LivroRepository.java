package com.api.livros.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.api.livros.entity.Livro;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {

}
