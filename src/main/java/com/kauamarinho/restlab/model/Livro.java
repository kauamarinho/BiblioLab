package com.kauamarinho.restlab.model;

import com.kauamarinho.restlab.dto.LivroAtualizacaoDTO;
import jakarta.persistence.*;

@Entity
@Table(name = "livros") // marca a classe livro como tabela, o jpa cria a tabela sozinho a partir dela
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // definem a chave primária
    private Long id;
    private Integer anoPublicacao;
    private String isbn;
    private String titulo;

    @Enumerated(EnumType.STRING)
    private Genero genero;

    private Boolean ativo = true; // mapeia a coluna "ativo"; todo livro novo já nasce ativo (new Livro() no mapper)

    public Livro() {}

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    private String autor;

    public Integer getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(Integer anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Boolean getAtivo() { // só getter: ninguém de fora muda "ativo" direto, isso vai ser feito por um método de negócio (commit 22)
        return ativo;
    }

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

}
