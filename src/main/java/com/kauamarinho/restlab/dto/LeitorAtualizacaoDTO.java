package com.kauamarinho.restlab.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Size;

public record LeitorAtualizacaoDTO(
        @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres")
        String nome,

        @Size(max = 20, message = "O telefone deve ter no máximo 20 caracteres")
        String telefone,

        @Valid
        EnderecoDTO endereco) {
}
