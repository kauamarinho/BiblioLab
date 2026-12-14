package com.kauamarinho.restlab.dto;

import com.kauamarinho.restlab.model.Leitor;

public record LeitorResponseDTO(
        Long id,
        String nome,
        String email,
        String cpf,
        String telefone,
        EnderecoDTO endereco,
        Boolean ativo) {

    public LeitorResponseDTO(Leitor leitor) {
        this(leitor.getId(), leitor.getNome(), leitor.getEmail(), leitor.getCpf(),
             leitor.getTelefone(), new EnderecoDTO(leitor.getEndereco()),
             leitor.getAtivo());
    }
}
