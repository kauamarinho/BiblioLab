package com.kauamarinho.restlab.dto;

import com.kauamarinho.restlab.model.Genero;
import com.kauamarinho.restlab.model.Livro;

public record LivroListagemDTO(Long id, String titulo, String autor, Genero genero) {

    public LivroListagemDTO(Livro livro) {
        this(livro.getId(), livro.getTitulo(), livro.getAutor(), livro.getGenero());
    }
}