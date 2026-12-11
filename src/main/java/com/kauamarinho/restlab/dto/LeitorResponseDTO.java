package com.kauamarinho.restlab.dto;

// o que sai da api quando devolvemos um leitor completo

public record LeitorResponseDTO(
        Long id,              // gerado pelo banco
        String nome,
        String email,
        String cpf,
        String telefone,
        EnderecoDTO endereco, // reaproveita o mesmo DTO da entrada
        Boolean ativo) {}     // útil para quem consome a API saber o status
