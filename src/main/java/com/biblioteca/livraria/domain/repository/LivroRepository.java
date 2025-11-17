package com.biblioteca.livraria.domain.repository;

import com.biblioteca.livraria.domain.model.Livro;

import java.util.List;
import java.util.Optional;

/**
 * Interface de repositório do domínio
 * Define as operações de acesso a dados necessárias
 */
public interface LivroRepository {

    Livro save(Livro livro);

    Optional<Livro> findById(Long id);

    Optional<Livro> findByIsbn(String isbn);

    List<Livro> findAll();

    void deleteById(Long id);

    boolean existsById(Long id);

    boolean existsByIsbn(String isbn);

    boolean existsByIsbnAndIdNot(String isbn, Long id);
}

