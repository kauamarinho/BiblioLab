package com.kauamarinho.restlab.dto;

import com.kauamarinho.restlab.model.Genero;
import com.kauamarinho.restlab.model.Livro;

public record LivroResponseDTO(
        Long id,
        String titulo,
        String autor,
        String isbn,
        Integer anoPublicacao,
        Genero genero) {

    public LivroResponseDTO(Livro livro) {
        this(livro.getId(), livro.getTitulo(), livro.getAutor(),
             livro.getIsbn(), livro.getAnoPublicacao(), livro.getGenero());
    }
}
