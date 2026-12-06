package com.kauamarinho.restlab.dto;

import com.kauamarinho.restlab.model.Genero;

// o que sai da api

public record LivroResponseDTO(
        Long id,
        String titulo,
        String autor,
        String isbn,
        Integer anoPublicacao,
        Genero genero) {}