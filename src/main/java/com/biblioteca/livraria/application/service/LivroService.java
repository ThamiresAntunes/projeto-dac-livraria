package com.biblioteca.livraria.application.service;

import com.biblioteca.livraria.application.dto.AtualizarLivroDTO;
import com.biblioteca.livraria.application.dto.CriarLivroDTO;
import com.biblioteca.livraria.application.dto.LivroDTO;
import com.biblioteca.livraria.domain.exception.IsbnDuplicadoException;
import com.biblioteca.livraria.domain.exception.LivroNotFoundException;
import com.biblioteca.livraria.domain.model.Livro;
import com.biblioteca.livraria.domain.repository.LivroRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Serviço da camada de aplicação
 * Contém as regras de negócio e controle de transações
 */
@Service
public class LivroService {

    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    /**
     * RF01 - Cadastrar Livro
     * Valida se o ISBN já existe antes de cadastrar
     */
    @Transactional
    public LivroDTO cadastrarLivro(CriarLivroDTO dto) {
        // Validar se ISBN já existe
        if (livroRepository.existsByIsbn(dto.getIsbn())) {
            throw new IsbnDuplicadoException(dto.getIsbn());
        }

        Livro livro = new Livro(
            dto.getTitulo(),
            dto.getAutor(),
            dto.getIsbn(),
            dto.getAnoPublicacao(),
            dto.getQuantidadeEstoque()
        );

        Livro livroSalvo = livroRepository.save(livro);
        return LivroDTO.fromEntity(livroSalvo);
    }

    /**
     * RF02 - Listar todos os livros
     */
    public List<LivroDTO> listarTodos() {
        return livroRepository.findAll()
            .stream()
            .map(LivroDTO::fromEntity)
            .collect(Collectors.toList());
    }

    /**
     * RF02 - Buscar livro por ID
     */
    public LivroDTO buscarPorId(Long id) {
        Livro livro = livroRepository.findById(id)
            .orElseThrow(() -> new LivroNotFoundException(id));
        return LivroDTO.fromEntity(livro);
    }

    /**
     * RF02 - Buscar livro por ISBN
     */
    public LivroDTO buscarPorIsbn(String isbn) {
        Livro livro = livroRepository.findByIsbn(isbn)
            .orElseThrow(() -> new LivroNotFoundException("Livro não encontrado com ISBN: " + isbn));
        return LivroDTO.fromEntity(livro);
    }

    /**
     * RF03 - Atualizar Livro
     * Valida se o livro existe e se o ISBN não está duplicado
     */
    @Transactional
    public LivroDTO atualizarLivro(Long id, AtualizarLivroDTO dto) {
        // Validar se o livro existe
        Livro livro = livroRepository.findById(id)
            .orElseThrow(() -> new LivroNotFoundException(id));

        // Validar se o ISBN já existe em outro livro
        if (livroRepository.existsByIsbnAndIdNot(dto.getIsbn(), id)) {
            throw new IsbnDuplicadoException(dto.getIsbn());
        }

        // Atualizar dados
        livro.setTitulo(dto.getTitulo());
        livro.setAutor(dto.getAutor());
        livro.setIsbn(dto.getIsbn());
        livro.setAnoPublicacao(dto.getAnoPublicacao());
        livro.setQuantidadeEstoque(dto.getQuantidadeEstoque());

        Livro livroAtualizado = livroRepository.save(livro);
        return LivroDTO.fromEntity(livroAtualizado);
    }

    /**
     * RF04 - Remover Livro
     * Valida se o livro existe antes de remover
     */
    @Transactional
    public void removerLivro(Long id) {
        // Validar se o livro existe
        if (!livroRepository.existsById(id)) {
            throw new LivroNotFoundException(id);
        }

        livroRepository.deleteById(id);
    }
}

