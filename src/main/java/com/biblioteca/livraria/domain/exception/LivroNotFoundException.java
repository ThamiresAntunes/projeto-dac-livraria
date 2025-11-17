package com.biblioteca.livraria.domain.exception;

public class LivroNotFoundException extends RuntimeException {

    public LivroNotFoundException(String message) {
        super(message);
    }

    public LivroNotFoundException(Long id) {
        super("Livro não encontrado com ID: " + id);
    }
}

