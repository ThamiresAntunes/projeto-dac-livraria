package com.biblioteca.livraria.application.service;

import com.biblioteca.livraria.application.dto.AtualizarLivroDTO;
import com.biblioteca.livraria.application.dto.CriarLivroDTO;
import com.biblioteca.livraria.application.dto.LivroDTO;
import com.biblioteca.livraria.domain.exception.IsbnDuplicadoException;
import com.biblioteca.livraria.domain.exception.LivroNotFoundException;
import com.biblioteca.livraria.domain.model.Livro;
import com.biblioteca.livraria.domain.repository.LivroRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes do LivroService")
class LivroServiceTest {

    @Mock
    private LivroRepository livroRepository;

    @InjectMocks
    private LivroService livroService;

    private Livro livro;
    private CriarLivroDTO criarLivroDTO;
    private AtualizarLivroDTO atualizarLivroDTO;

    @BeforeEach
    void setUp() {
        livro = new Livro("Clean Code", "Robert C. Martin", "978-0132350884", 2008, 10);
        livro.setId(1L);

        criarLivroDTO = new CriarLivroDTO("Clean Code", "Robert C. Martin", "978-0132350884", 2008, 10);
        atualizarLivroDTO = new AtualizarLivroDTO("Clean Code - Updated", "Robert C. Martin", "978-0132350884", 2008, 15);
    }

    @Test
    @DisplayName("Deve cadastrar um livro com sucesso")
    void deveCadastrarLivroComSucesso() {
        // Arrange
        when(livroRepository.existsByIsbn(criarLivroDTO.getIsbn())).thenReturn(false);
        when(livroRepository.save(any(Livro.class))).thenReturn(livro);

        // Act
        LivroDTO resultado = livroService.cadastrarLivro(criarLivroDTO);

        // Assert
        assertNotNull(resultado);
        assertEquals(livro.getTitulo(), resultado.getTitulo());
        assertEquals(livro.getAutor(), resultado.getAutor());
        assertEquals(livro.getIsbn(), resultado.getIsbn());
        verify(livroRepository, times(1)).existsByIsbn(criarLivroDTO.getIsbn());
        verify(livroRepository, times(1)).save(any(Livro.class));
    }

    @Test
    @DisplayName("Não deve cadastrar livro com ISBN duplicado")
    void naoDeveCadastrarLivroComIsbnDuplicado() {
        // Arrange
        when(livroRepository.existsByIsbn(criarLivroDTO.getIsbn())).thenReturn(true);

        // Act & Assert
        assertThrows(IsbnDuplicadoException.class, () -> livroService.cadastrarLivro(criarLivroDTO));
        verify(livroRepository, times(1)).existsByIsbn(criarLivroDTO.getIsbn());
        verify(livroRepository, never()).save(any(Livro.class));
    }

    @Test
    @DisplayName("Deve listar todos os livros")
    void deveListarTodosOsLivros() {
        // Arrange
        Livro livro2 = new Livro("Domain-Driven Design", "Eric Evans", "978-0321125217", 2003, 5);
        livro2.setId(2L);
        when(livroRepository.findAll()).thenReturn(Arrays.asList(livro, livro2));

        // Act
        List<LivroDTO> resultado = livroService.listarTodos();

        // Assert
        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        verify(livroRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Deve buscar livro por ID com sucesso")
    void deveBuscarLivroPorIdComSucesso() {
        // Arrange
        when(livroRepository.findById(1L)).thenReturn(Optional.of(livro));

        // Act
        LivroDTO resultado = livroService.buscarPorId(1L);

        // Assert
        assertNotNull(resultado);
        assertEquals(livro.getId(), resultado.getId());
        assertEquals(livro.getTitulo(), resultado.getTitulo());
        verify(livroRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Deve lançar exceção ao buscar livro por ID inexistente")
    void deveLancarExcecaoAoBuscarLivroPorIdInexistente() {
        // Arrange
        when(livroRepository.findById(anyLong())).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(LivroNotFoundException.class, () -> livroService.buscarPorId(999L));
        verify(livroRepository, times(1)).findById(999L);
    }

    @Test
    @DisplayName("Deve buscar livro por ISBN com sucesso")
    void deveBuscarLivroPorIsbnComSucesso() {
        // Arrange
        when(livroRepository.findByIsbn("978-0132350884")).thenReturn(Optional.of(livro));

        // Act
        LivroDTO resultado = livroService.buscarPorIsbn("978-0132350884");

        // Assert
        assertNotNull(resultado);
        assertEquals(livro.getIsbn(), resultado.getIsbn());
        verify(livroRepository, times(1)).findByIsbn("978-0132350884");
    }

    @Test
    @DisplayName("Deve lançar exceção ao buscar livro por ISBN inexistente")
    void deveLancarExcecaoAoBuscarLivroPorIsbnInexistente() {
        // Arrange
        when(livroRepository.findByIsbn(anyString())).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(LivroNotFoundException.class, () -> livroService.buscarPorIsbn("999-9999999999"));
        verify(livroRepository, times(1)).findByIsbn("999-9999999999");
    }

    @Test
    @DisplayName("Deve atualizar livro com sucesso")
    void deveAtualizarLivroComSucesso() {
        // Arrange
        when(livroRepository.findById(1L)).thenReturn(Optional.of(livro));
        when(livroRepository.existsByIsbnAndIdNot(atualizarLivroDTO.getIsbn(), 1L)).thenReturn(false);
        when(livroRepository.save(any(Livro.class))).thenReturn(livro);

        // Act
        LivroDTO resultado = livroService.atualizarLivro(1L, atualizarLivroDTO);

        // Assert
        assertNotNull(resultado);
        verify(livroRepository, times(1)).findById(1L);
        verify(livroRepository, times(1)).existsByIsbnAndIdNot(atualizarLivroDTO.getIsbn(), 1L);
        verify(livroRepository, times(1)).save(any(Livro.class));
    }

    @Test
    @DisplayName("Não deve atualizar livro com ID inexistente")
    void naoDeveAtualizarLivroComIdInexistente() {
        // Arrange
        when(livroRepository.findById(anyLong())).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(LivroNotFoundException.class, () -> livroService.atualizarLivro(999L, atualizarLivroDTO));
        verify(livroRepository, times(1)).findById(999L);
        verify(livroRepository, never()).save(any(Livro.class));
    }

    @Test
    @DisplayName("Não deve atualizar livro com ISBN duplicado")
    void naoDeveAtualizarLivroComIsbnDuplicado() {
        // Arrange
        when(livroRepository.findById(1L)).thenReturn(Optional.of(livro));
        when(livroRepository.existsByIsbnAndIdNot(atualizarLivroDTO.getIsbn(), 1L)).thenReturn(true);

        // Act & Assert
        assertThrows(IsbnDuplicadoException.class, () -> livroService.atualizarLivro(1L, atualizarLivroDTO));
        verify(livroRepository, times(1)).findById(1L);
        verify(livroRepository, times(1)).existsByIsbnAndIdNot(atualizarLivroDTO.getIsbn(), 1L);
        verify(livroRepository, never()).save(any(Livro.class));
    }

    @Test
    @DisplayName("Deve remover livro com sucesso")
    void deveRemoverLivroComSucesso() {
        // Arrange
        when(livroRepository.existsById(1L)).thenReturn(true);
        doNothing().when(livroRepository).deleteById(1L);

        // Act
        livroService.removerLivro(1L);

        // Assert
        verify(livroRepository, times(1)).existsById(1L);
        verify(livroRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Não deve remover livro inexistente")
    void naoDeveRemoverLivroInexistente() {
        // Arrange
        when(livroRepository.existsById(anyLong())).thenReturn(false);

        // Act & Assert
        assertThrows(LivroNotFoundException.class, () -> livroService.removerLivro(999L));
        verify(livroRepository, times(1)).existsById(999L);
        verify(livroRepository, never()).deleteById(anyLong());
    }
}

