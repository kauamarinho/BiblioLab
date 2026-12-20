package com.kauamarinho.restlab.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "emprestimos")
public class Emprestimo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "livro_id")
    private Livro livro;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "leitor_id")
    private Leitor leitor;

    private LocalDateTime dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;
    private LocalDateTime dataDevolucao;

    @Enumerated(EnumType.STRING)
    private StatusEmprestimo status;

    protected Emprestimo() {}

    public Emprestimo(Livro livro, Leitor leitor, LocalDate dataDevolucaoPrevista) {
        this.livro = livro;
        this.leitor = leitor;
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
        this.dataEmprestimo = LocalDateTime.now();
        this.status = StatusEmprestimo.ATIVO;
    }

    public Long getId() { return id; }
    public Livro getLivro() { return livro; }
    public Leitor getLeitor() { return leitor; }
    public LocalDateTime getDataEmprestimo() { return dataEmprestimo; }
    public LocalDate getDataDevolucaoPrevista() { return dataDevolucaoPrevista; }
    public LocalDateTime getDataDevolucao() { return dataDevolucao; }
    public StatusEmprestimo getStatus() { return status; }

    public void devolver() {
        this.status = StatusEmprestimo.DEVOLVIDO;
        this.dataDevolucao = LocalDateTime.now();
    }
}
