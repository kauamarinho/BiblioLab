package com.kauamarinho.restlab.model;

import com.kauamarinho.restlab.dto.LeitorAtualizacaoDTO;
import com.kauamarinho.restlab.dto.LeitorRequestDTO;
import jakarta.persistence.*;

@Entity
@Table(name = "leitores")
public class Leitor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String email;
    private String cpf;
    private String telefone;

    @Embedded
    private Endereco endereco;

    private boolean ativo = true;

    protected Leitor() {}

    public Leitor(LeitorRequestDTO dados) {
        this.nome = dados.nome();
        this.email = dados.email();
        this.cpf = dados.cpf();
        this.telefone = dados.telefone();
        this.endereco = new Endereco(dados.endereco());
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getCpf() { return cpf; }
    public String getTelefone() { return telefone; }
    public Endereco getEndereco() { return endereco; }
    public boolean isAtivo() { return ativo; }

    public void atualizar(LeitorAtualizacaoDTO dados) {
        if (dados.nome() != null && !dados.nome().isBlank()) {
            this.nome = dados.nome();
        }
        if (dados.telefone() != null && !dados.telefone().isBlank()) {
            this.telefone = dados.telefone();
        }
        if (dados.endereco() != null) {
            this.endereco = new Endereco(dados.endereco());
        }
    }

    public void excluir() {
        this.ativo = false;
    }
}
