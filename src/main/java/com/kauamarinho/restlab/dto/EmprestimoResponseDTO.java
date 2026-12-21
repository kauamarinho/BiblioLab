package com.kauamarinho.restlab.dto;

import com.kauamarinho.restlab.model.Emprestimo;
import com.kauamarinho.restlab.model.StatusEmprestimo;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record EmprestimoResponseDTO(
        Long id,
        Long idLivro,
        String tituloLivro,
        Long idLeitor,
        String nomeLeitor,
        LocalDateTime dataEmprestimo,
        LocalDate dataDevolucaoPrevista,
        LocalDateTime dataDevolucao,
        StatusEmprestimo status,
        int renovacoes) {

    public EmprestimoResponseDTO(Emprestimo emprestimo) {
        this(emprestimo.getId(),
             emprestimo.getLivro().getId(), emprestimo.getLivro().getTitulo(),
             emprestimo.getLeitor().getId(), emprestimo.getLeitor().getNome(),
             emprestimo.getDataEmprestimo(), emprestimo.getDataDevolucaoPrevista(),
             emprestimo.getDataDevolucao(), emprestimo.getStatus(),
             emprestimo.getRenovacoes());
    }
}
