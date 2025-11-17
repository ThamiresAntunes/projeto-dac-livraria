package com.biblioteca.livraria.infrastructure.persistence;

import com.biblioteca.livraria.domain.model.Livro;
import com.biblioteca.livraria.domain.repository.LivroRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Implementação do repositório do domínio usando Spring Data JPA
 * Esta classe adapta a interface Spring Data para a interface do domínio
 */
@Component
public class LivroRepositoryImpl implements LivroRepository {

    private final SpringDataLivroRepository springDataRepository;

    public LivroRepositoryImpl(SpringDataLivroRepository springDataRepository) {
        this.springDataRepository = springDataRepository;
    }

    @Override
    public Livro save(Livro livro) {
        return springDataRepository.save(livro);
    }

    @Override
    public Optional<Livro> findById(Long id) {
        return springDataRepository.findById(id);
    }

    @Override
    public Optional<Livro> findByIsbn(String isbn) {
        return springDataRepository.findByIsbn(isbn);
    }

    @Override
    public List<Livro> findAll() {
        return springDataRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        springDataRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return springDataRepository.existsById(id);
    }

    @Override
    public boolean existsByIsbn(String isbn) {
        return springDataRepository.existsByIsbn(isbn);
    }

    @Override
    public boolean existsByIsbnAndIdNot(String isbn, Long id) {
        return springDataRepository.existsByIsbnAndIdNot(isbn, id);
    }
}

