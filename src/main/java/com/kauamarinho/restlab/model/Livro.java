package com.kauamarinho.restlab.model;

import com.kauamarinho.restlab.dto.LivroAtualizacaoDTO;
import com.kauamarinho.restlab.dto.LivroRequestDTO;
import jakarta.persistence.*;

@Entity
@Table(name = "livros")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String autor;
    private String isbn;
    private Integer anoPublicacao;

    @Enumerated(EnumType.STRING)
    private Genero genero;

    private boolean ativo = true;

    protected Livro() {}

    public Livro(LivroRequestDTO dados) {
        this.titulo = dados.titulo();
        this.autor = dados.autor();
        this.isbn = dados.isbn();
        this.anoPublicacao = dados.anoPublicacao();
        this.genero = dados.genero();
    }

    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getIsbn() { return isbn; }
    public Integer getAnoPublicacao() { return anoPublicacao; }
    public Genero getGenero() { return genero; }
    public boolean isAtivo() { return ativo; }

    public void atualizar(LivroAtualizacaoDTO dados) {
        if (dados.titulo() != null) {
            this.titulo = dados.titulo();
        }
        if (dados.autor() != null) {
            this.autor = dados.autor();
        }
        if (dados.genero() != null) {
            this.genero = dados.genero();
        }
    }

    public void excluir() {
        this.ativo = false;
    }
}
