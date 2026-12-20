package com.kauamarinho.restlab.repository;

import com.kauamarinho.restlab.model.Emprestimo;
import com.kauamarinho.restlab.model.StatusEmprestimo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {

    @EntityGraph(attributePaths = {"livro", "leitor"})
    @Query("SELECT e FROM Emprestimo e WHERE :status IS NULL OR e.status = :status")
    Page<Emprestimo> listarPorStatus(StatusEmprestimo status, Pageable paginacao);

    @EntityGraph(attributePaths = {"livro", "leitor"})
    Page<Emprestimo> findAllByLeitorId(Long idLeitor, Pageable paginacao);

    boolean existsByLivroIdAndStatus(Long idLivro, StatusEmprestimo status);

    long countByLeitorIdAndStatus(Long idLeitor, StatusEmprestimo status);

    boolean existsByLeitorIdAndStatusAndDataDevolucaoPrevistaBefore(Long idLeitor, StatusEmprestimo status, LocalDate data);
}
