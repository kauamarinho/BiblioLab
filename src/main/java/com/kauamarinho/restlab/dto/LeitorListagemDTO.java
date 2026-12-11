package com.kauamarinho.restlab.dto;

import com.kauamarinho.restlab.model.Leitor;

public record LeitorListagemDTO(Long id, String nome, String email, String cpf) { // só o essencial

    public LeitorListagemDTO(Leitor leitor) { // construtor extra: monta a partir da entidade
        this(leitor.getId(), leitor.getNome(), leitor.getEmail(), leitor.getCpf());
    }
}
