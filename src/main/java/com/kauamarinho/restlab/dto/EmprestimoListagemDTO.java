package com.kauamarinho.restlab.dto;

import com.kauamarinho.restlab.model.Emprestimo;
import com.kauamarinho.restlab.model.StatusEmprestimo;

import java.time.LocalDate;

public record EmprestimoListagemDTO(Long id, String tituloLivro, String nomeLeitor,
                                    LocalDate dataDevolucaoPrevista, StatusEmprestimo status) {

    public EmprestimoListagemDTO(Emprestimo emprestimo) {
        this(emprestimo.getId(), emprestimo.getLivro().getTitulo(), emprestimo.getLeitor().getNome(),
             emprestimo.getDataDevolucaoPrevista(), emprestimo.getStatus());
    }
}
