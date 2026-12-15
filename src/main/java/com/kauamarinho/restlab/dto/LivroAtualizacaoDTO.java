package com.kauamarinho.restlab.dto;

import com.kauamarinho.restlab.model.Genero;
import jakarta.validation.constraints.Size;

public record LivroAtualizacaoDTO(
        @Size(max = 255, message = "O título deve ter no máximo 255 caracteres")
        String titulo,

        @Size(max = 255, message = "O autor deve ter no máximo 255 caracteres")
        String autor,

        Genero genero) {
}
