package com.kauamarinho.restlab.dto;

import com.kauamarinho.restlab.model.Genero;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

// o que chegua na api
//DTO é o formato dos dados que entram e saem da API.
// Não expor a entidade evita vazar campos internos e permite mudar o banco sem quebrar a API.

public record LivroRequestDTO(
        @NotBlank(message = "O título é obrigatório")
        @Size(max = 255, message = "O título deve ter no máximo 255 caracteres")
        String titulo,

        @NotBlank(message = "O título é obrigatório")
        @Size(max = 255, message = "O título deve ter no máximo 255 caracteres")
        String autor,

        String isbn,
        Integer anoPublicacao,

        @NotNull(message = "O gênero é obrigatório")
        Genero genero) {
}
