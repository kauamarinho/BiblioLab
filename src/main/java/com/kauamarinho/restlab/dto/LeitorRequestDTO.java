package com.kauamarinho.restlab.dto;

import jakarta.validation.Valid;                     // valida o objeto aninhado (endereco)
import jakarta.validation.constraints.Email;         // confere formato de e-mail
import jakarta.validation.constraints.NotBlank;      // não pode ser nulo nem só espaços
import jakarta.validation.constraints.NotNull;       // não pode ser nulo (para objetos)
import jakarta.validation.constraints.Pattern;       // confere com uma expressão regular
import jakarta.validation.constraints.Size;          // limita o tamanho do texto

public record LeitorRequestDTO(
        @NotBlank(message = "O nome é obrigatório")
        @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres")
        String nome,

        @NotBlank(message = "O e-mail é obrigatório")
        @Email(message = "E-mail inválido")
        @Size(max = 100, message = "O e-mail deve ter no máximo 100 caracteres")
        String email,

        @NotBlank(message = "O CPF é obrigatório")
        @Pattern(regexp = "\\d{11}", message = "O CPF deve ter 11 dígitos, só números")
        String cpf,

        @NotBlank(message = "O telefone é obrigatório")
        @Size(max = 20, message = "O telefone deve ter no máximo 20 caracteres")
        String telefone,

        @NotNull(message = "O endereço é obrigatório")
        @Valid
        EnderecoDTO endereco) {
}
