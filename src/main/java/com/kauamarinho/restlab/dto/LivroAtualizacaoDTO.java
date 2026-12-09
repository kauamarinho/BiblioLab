package com.kauamarinho.restlab.dto;

import com.kauamarinho.restlab.model.Genero;
import jakarta.validation.constraints.Size;

public record LivroAtualizacaoDTO(
        @Size(max = 150) String titulo,
        @Size(max = 100) String autor,
        Genero genero) {}