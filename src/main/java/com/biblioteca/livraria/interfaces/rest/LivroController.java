package com.biblioteca.livraria.interfaces.rest;

import com.biblioteca.livraria.application.dto.AtualizarLivroDTO;
import com.biblioteca.livraria.application.dto.CriarLivroDTO;
import com.biblioteca.livraria.application.dto.LivroDTO;
import com.biblioteca.livraria.application.service.LivroService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST da camada de interface
 * Expõe os endpoints da API
 */
@RestController
@RequestMapping("/api/livros")
public class LivroController {

    private final LivroService livroService;

    public LivroController(LivroService livroService) {
        this.livroService = livroService;
    }

    /**
     * POST /api/livros - Cadastrar novo livro
     */
    @PostMapping
    public ResponseEntity<LivroDTO> cadastrar(@Valid @RequestBody CriarLivroDTO dto) {
        LivroDTO livro = livroService.cadastrarLivro(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(livro);
    }

    /**
     * GET /api/livros - Listar todos os livros
     */
    @GetMapping
    public ResponseEntity<List<LivroDTO>> listarTodos() {
        List<LivroDTO> livros = livroService.listarTodos();
        return ResponseEntity.ok(livros);
    }

    /**
     * GET /api/livros/{id} - Buscar livro por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<LivroDTO> buscarPorId(@PathVariable Long id) {
        LivroDTO livro = livroService.buscarPorId(id);
        return ResponseEntity.ok(livro);
    }

    /**
     * GET /api/livros/isbn/{isbn} - Buscar livro por ISBN
     */
    @GetMapping("/isbn/{isbn}")
    public ResponseEntity<LivroDTO> buscarPorIsbn(@PathVariable String isbn) {
        LivroDTO livro = livroService.buscarPorIsbn(isbn);
        return ResponseEntity.ok(livro);
    }

    /**
     * PUT /api/livros/{id} - Atualizar livro
     */
    @PutMapping("/{id}")
    public ResponseEntity<LivroDTO> atualizar(@PathVariable Long id, @Valid @RequestBody AtualizarLivroDTO dto) {
        LivroDTO livro = livroService.atualizarLivro(id, dto);
        return ResponseEntity.ok(livro);
    }

    /**
     * DELETE /api/livros/{id} - Remover livro
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        livroService.removerLivro(id);
        return ResponseEntity.noContent().build();
    }
}

